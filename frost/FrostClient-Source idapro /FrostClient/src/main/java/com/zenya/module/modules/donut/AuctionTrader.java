package com.zenya.module.modules.donut;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.zenya.mixin.DialogScreenAccessor;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.InfoSetting;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.OptionEntry;
import com.zenya.setting.OptionMultiSelectSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.market.DonutApiMarketClient;
import com.zenya.utils.market.MarketLedger;
import com.zenya.utils.market.RecentAuctionScanner;
import com.zenya.utils.schematic.AuctionPrice;
import com.zenya.utils.schematic.BuilderInput;
import net.minecraft.client.gui.screen.dialog.DialogScreen;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryOps;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Identifier;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Profit-gated recent-listing sniper and market trader. */
public final class AuctionTrader extends Module {
    private enum Phase{SCAN,DIALOG,DELIVERY,SELL,COOLDOWN}
    private final ModeSetting strategy=new ModeSetting("Strategy","All","Snipe Only","Trader Predict","All");
    private final ModeSetting selection=new ModeSetting("Item Selection","Auto Choose","Auto Choose","Selected Items");
    private final OptionMultiSelectSetting items=new OptionMultiSelectSetting("Choose Items",options());
    private final ModeSetting source=new ModeSetting("Market Data","Auto","Auto","In-game","API");
    private final Setting<String> apiKey=new Setting<>("API Key","");
    private final Setting<Boolean> autoPrice=new Setting<>("Auto Detect Price",true);
    private final Setting<Integer> maximumPrice=new Setting<>("Maximum Listing Price",250_000,1_000,50_000_000);
    private final Setting<Integer> sessionBudget=new Setting<>("Session Budget",1_000_000,10_000,100_000_000);
    private final Setting<Integer> minimumProfit=new Setting<>("Minimum Profit %",18,5,80);
    private final Setting<Integer> marketFee=new Setting<>("Estimated Fees %",5,0,25);
    private final InfoSetting status=new InfoSetting("Status","Idle");
    private final RecentAuctionScanner scanner=new RecentAuctionScanner(this::status);
    private final DonutApiMarketClient api=new DonutApiMarketClient();
    private final BuilderInput input=new BuilderInput();
    private Phase phase=Phase.SCAN;
    private RecentAuctionScanner.Listing pending;
    private BigDecimal targetSale=BigDecimal.ZERO,spent=BigDecimal.ZERO;
    private int baseline,delay,wait,apiTicks,sellAttempts;

    public AuctionTrader(){super("Auction Trader",Category.DONUT);
        setDescription("Learns the DonutSMP market, snipes statistically underpriced listings and resells only when the conservative after-fee estimate is profitable.");
        items.visibleWhen(()->selection.is("Selected Items"));
        apiKey.visibleWhen(()->!source.is("In-game"));
        maximumPrice.visibleWhen(()->!autoPrice.getValue());
        addSetting(strategy);addSetting(selection);addSetting(items);addSetting(source);addSetting(apiKey);
        addSetting(autoPrice);addSetting(maximumPrice);addSetting(sessionBudget);addSetting(minimumProfit);addSetting(marketFee);addSetting(status);
    }
    public OptionMultiSelectSetting itemsSetting(){return items;}
    @Override public void onEnable(){phase=Phase.SCAN;pending=null;targetSale=spent=BigDecimal.ZERO;delay=wait=apiTicks=sellAttempts=0;scanner.reset();status("Learning the market before the first trade");}
    @Override public void onDisable(){pending=null;phase=Phase.SCAN;}
    @Override public void onTick(){
        if(mc.player==null||mc.world==null||mc.interactionManager==null){status("Join DonutSMP before trading");return;}
        if(!source.is("In-game")&&!apiKey.getValue().isBlank()&&++apiTicks%60==0)api.poll(apiKey.getValue(),this::status);
        if(delay-->0)return;
        switch(phase){
            case SCAN->scan();case DIALOG->dialog();case DELIVERY->delivery();case SELL->sell();
            case COOLDOWN->{phase=Phase.SCAN;scanner.reset();}
        }
    }
    private void scan(){
        List<RecentAuctionScanner.Listing> page=scanner.tick();if(page.isEmpty())return;
        List<Opportunity> opportunities=new ArrayList<>();
        for(var listing:page){
            MarketLedger.Stats prior=MarketLedger.INSTANCE.stats(listing.key());
            Opportunity opportunity=evaluate(listing,prior);if(opportunity!=null)opportunities.add(opportunity);
            MarketLedger.INSTANCE.record(listing.key(),listing.count(),listing.total(),"in-game-listing",listing.fingerprint());
        }
        if(opportunities.isEmpty()){status("No verified profit on this refresh · learning");return;}
        opportunities.sort(Comparator.comparing(Opportunity::profitPercent).reversed());Opportunity best=opportunities.getFirst();
        var screen=scanner.screen();if(screen==null)return;
        pending=best.listing();targetSale=best.saleTotal();baseline=count(pending.stack().getItem());
        input.slot(screen,pending.slot());phase=Phase.DIALOG;wait=0;delay=4;
        status("Verifying "+pending.stack().getName().getString()+" · projected +"+best.profitPercent().setScale(1,RoundingMode.DOWN)+"%");
    }
    private Opportunity evaluate(RecentAuctionScanner.Listing listing,MarketLedger.Stats stats){
        if(!selected(listing.key())||count(listing.stack().getItem())>0)return null;
        int minimum=strategy.is("Snipe Only")?12:strategy.is("Trader Predict")?20:16;
        if(!stats.usable(minimum)||stats.confidence()<.42)return null;
        if(strategy.is("Trader Predict")&&stats.trend()<-.035)return null;
        if(!autoPrice.getValue()&&listing.total().compareTo(BigDecimal.valueOf(maximumPrice.getValue()))>0)return null;
        if(spent.add(listing.total()).compareTo(BigDecimal.valueOf(sessionBudget.getValue()))>0)return null;
        BigDecimal saleUnit=stats.conservativeSale().multiply(strategy.is("Snipe Only")?BigDecimal.valueOf(.975):BigDecimal.valueOf(.99));
        BigDecimal sale=saleUnit.multiply(BigDecimal.valueOf(listing.count())).setScale(0,RoundingMode.DOWN);
        BigDecimal net=sale.multiply(BigDecimal.ONE.subtract(BigDecimal.valueOf(marketFee.getValue(),2)));
        BigDecimal profit=net.subtract(listing.total());
        if(profit.signum()<=0)return null;
        BigDecimal pct=profit.multiply(BigDecimal.valueOf(100)).divide(listing.total(),3,RoundingMode.DOWN);
        int required=Math.max(minimumProfit.getValue(),strategy.is("Snipe Only")?25:strategy.is("Trader Predict")?15:18);
        if(pct.compareTo(BigDecimal.valueOf(required))<0)return null;
        if(autoPrice.getValue()&&listing.total().divide(BigDecimal.valueOf(listing.count()),4,RoundingMode.HALF_UP)
                .compareTo(stats.median().multiply(BigDecimal.valueOf(.82)))>=0)return null;
        return new Opportunity(listing,sale,pct);
    }
    private void dialog(){
        if(!(mc.currentScreen instanceof DialogScreen screen)){if(++wait>50)abort("Listing vanished before confirmation");return;}
        try{
            Dialog dialog=((DialogScreenAccessor)screen).zenya$getDialog();
            JsonObject json=((JsonElement)Dialog.CODEC.encodeStart((DynamicOps)RegistryOps.of((DynamicOps)JsonOps.INSTANCE,mc.world.getRegistryManager()),dialog).getOrThrow()).getAsJsonObject();
            if(!text(json.get("title")).equals("Are you sure you want to buy this?"))throw new IllegalArgumentException("Unknown confirmation");
            JsonObject body=json.getAsJsonObject("body"), item=body.getAsJsonObject("item");
            if(!item.get("id").getAsString().equals(pending.key())||item.get("count").getAsInt()!=pending.count())throw new IllegalArgumentException("Listing changed");
            AuctionPrice confirmed=AuctionPrice.parse(text(body.getAsJsonObject("description").get("contents")));
            if(confirmed.displayed().compareTo(pending.total())!=0)throw new IllegalArgumentException("Price changed");
            input.button(screen,"Yes");spent=spent.add(confirmed.upperBound());phase=Phase.DELIVERY;wait=0;delay=8;
        }catch(RuntimeException error){abort(error.getMessage());}
    }
    private void delivery(){
        int now=count(pending.stack().getItem());
        if(now>=baseline+pending.count()){
            mc.setScreen(null);int slot=findSlot(pending.stack().getItem());if(slot<0){abort("Bought item arrived but could not be isolated");return;}
            int selected=mc.player.getInventory().getSelectedSlot();int handlerSlot=slot<9?36+slot:slot;
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId,handlerSlot,selected,SlotActionType.SWAP,mc.player);
            phase=Phase.SELL;wait=0;sellAttempts=0;delay=3;return;
        }
        if(++wait>500)abort("Purchase delivery timed out");
    }
    private void sell(){
        ItemStack held=mc.player.getMainHandStack();
        if(held.isEmpty()||!held.isOf(pending.stack().getItem())){finish("Trade listed or item moved");return;}
        if(sellAttempts==0){mc.player.networkHandler.sendChatCommand("ah sell "+targetSale.toPlainString());sellAttempts=1;wait=0;delay=20;status("Listing at $"+targetSale.toPlainString());return;}
        if(++wait>120){if(sellAttempts<2){mc.player.networkHandler.sendChatCommand("ah sell "+targetSale.toPlainString());sellAttempts++;wait=0;delay=20;}else abort("Resale command was not accepted; item kept safely");}
    }
    private void finish(String message){status(message);pending=null;phase=Phase.COOLDOWN;delay=40;}
    private void abort(String reason){if(mc.currentScreen instanceof DialogScreen)mc.setScreen(null);status(reason);pending=null;phase=Phase.COOLDOWN;delay=40;}
    private boolean selected(String key){return selection.is("Auto Choose")||items.contains(key);}
    private int count(Item item){int total=0;for(ItemStack s:mc.player.getInventory().getMainStacks())if(s.isOf(item))total+=s.getCount();return total;}
    private int findSlot(Item item){for(int i=0;i<mc.player.getInventory().getMainStacks().size();i++)if(mc.player.getInventory().getStack(i).isOf(item))return i;return -1;}
    private void status(String value){status.setValue(value);}
    private static String text(JsonElement value){if(value==null)return "";if(value.isJsonPrimitive())return value.getAsString();if(value.isJsonArray()){StringBuilder b=new StringBuilder();value.getAsJsonArray().forEach(e->b.append(text(e)));return b.toString();}JsonObject o=value.getAsJsonObject();return(o.has("text")?o.get("text").getAsString():"")+(o.has("extra")?text(o.get("extra")):"");}
    private record Opportunity(RecentAuctionScanner.Listing listing,BigDecimal saleTotal,BigDecimal profitPercent){}
    private static OptionEntry[] options(){
        return Registries.ITEM.stream().filter(item->item!=Items.AIR&&!new ItemStack(item).isEmpty())
                .sorted(Comparator.comparing(item->item.getName().getString(),String.CASE_INSENSITIVE_ORDER))
                .map(item->{Identifier id=Registries.ITEM.getId(item);return new OptionEntry(id.toString(),item.getName().getString(),new ItemStack(item));})
                .toArray(OptionEntry[]::new);
    }
}
