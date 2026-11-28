package com.zenya.module.modules.donut;

import com.zenya.gui.ForgeTraderScreen;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ActionSetting;
import com.zenya.setting.InfoSetting;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.OptionEntry;
import com.zenya.setting.OptionMultiSelectSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.schematic.AuctionSession;
import com.zenya.utils.PvpInputManager;
import net.minecraft.block.AnvilBlock;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Profit-aware equipment sourcing and enchantment preparation for DonutSMP. */
public final class ForgeTrader extends Module {
    public record EnchantChoice(String id, String label, int maxLevel) {}
    public record EnchantNeed(String itemId, EnchantChoice enchantment, int level) {}

    private enum Phase { IDLE, BASE_ITEMS, BOOKS, PREPARE_ANVIL, FORGING, XP, QUOTING, SELLING, READY, FAILED }

    private static final List<String> SUFFIXES = List.of(
            "helmet", "chestplate", "leggings", "boots", "sword", "pickaxe", "axe", "shovel", "hoe");
    private static final Map<String, EnchantChoice> ENCHANTMENTS = enchantments();

    private final ModeSetting mode = new ModeSetting("Mode", "Auction",
            "Auction", "Order · In development");
    private final ModeSetting equipment = new ModeSetting("Equipment", "Diamond", "Diamond", "Netherite");
    private final OptionMultiSelectSetting items = new OptionMultiSelectSetting("Items", itemOptions());
    private final Setting<Integer> maxSpend = new Setting<>("Maximum Spend", 25_000_000, 100_000, 500_000_000);
    private final Setting<Integer> minimumMargin = new Setting<>("Minimum Profit %", 12, 0, 100);
    private final Setting<Boolean> keepExcess = new Setting<>("Keep Useful Excess", true);
    private final Setting<String> presetData = new Setting<>("Preset Data", defaultPresetData()).visibleWhen(() -> false);
    private final InfoSetting status = new InfoSetting("Status", "Choose equipment");
    private final AuctionSession auction = new AuctionSession(this::setStatus);
    private final ArrayDeque<EnchantNeed> bookQueue = new ArrayDeque<>();
    private Phase phase = Phase.IDLE;
    private EnchantNeed currentBook;
    private BigDecimal spentTotal=BigDecimal.ZERO;
    private List<Item> runItems=List.of();
    private final ArrayDeque<Item> quoteQueue=new ArrayDeque<>(),sellQueue=new ArrayDeque<>();
    private final Map<Item,BigDecimal> resaleQuotes=new LinkedHashMap<>();
    private Item forgeItem,quotedItem,sellItem;
    private String forgeEnchantId;
    private int forgeEnchantLevel,forgeStep,delay,wait,xpTarget,sellBaseline,sellAttempts;
    private BlockPos anvilPos,placementPos;
    private BigDecimal sellPrice=BigDecimal.ZERO;

    public ForgeTrader() {
        super("Auto Forge Profitter", Category.DONUT);
        setDescription("Sources good-value gear and enchantments, checks the full cost, then prepares the selected loadout for forging and resale.");
        addSetting(mode);
        addSetting(equipment);
        addSetting(items);
        addSetting(new ActionSetting("Equipment Library", "Choose items and enchantments",
                () -> mc.setScreen(new ForgeTraderScreen(mc.currentScreen, this))));
        addSetting(maxSpend);
        addSetting(minimumMargin);
        addSetting(keepExcess);
        addSetting(status);
        addSetting(presetData);
    }

    public ModeSetting modeSetting() { return mode; }
    public ModeSetting equipmentSetting() { return equipment; }
    public OptionMultiSelectSetting itemsSetting() { return items; }
    public String status() { return status.getValue(); }
    public int minimumMargin() { return minimumMargin.getValue(); }

    public List<Item> availableItems() {
        if (mode.getValue().startsWith("Order")) return List.of();
        ArrayList<Item> result = new ArrayList<>();
        String prefix=equipment.is("Netherite")?"netherite_":"diamond_";
        for (String suffix : SUFFIXES) {
            Item item = Registries.ITEM.get(Identifier.of("minecraft", prefix + suffix));
            if (item != Items.AIR) result.add(item);
        }
        return List.copyOf(result);
    }

    public boolean selected(Item item) {
        Identifier id = Registries.ITEM.getId(item);
        return id != null && items.contains(id.toString());
    }

    public void toggleItem(Item item) {
        Identifier id = Registries.ITEM.getId(item);
        if (id != null) items.toggle(id.toString());
    }

    public List<EnchantChoice> compatibleEnchantments(Item item) {
        String path = Registries.ITEM.getId(item).getPath();
        LinkedHashSet<String> ids = new LinkedHashSet<>();
        if (path.endsWith("helmet") || path.endsWith("chestplate") || path.endsWith("leggings") || path.endsWith("boots")) {
            ids.add("minecraft:protection"); ids.add("minecraft:blast_protection");
            ids.add("minecraft:projectile_protection"); ids.add("minecraft:fire_protection");
            ids.add("minecraft:unbreaking"); ids.add("minecraft:mending");
            if (path.endsWith("helmet")) { ids.add("minecraft:respiration"); ids.add("minecraft:aqua_affinity"); }
            if (path.endsWith("boots")) { ids.add("minecraft:feather_falling"); ids.add("minecraft:depth_strider"); ids.add("minecraft:soul_speed"); }
        } else if (path.endsWith("sword")) {
            ids.add("minecraft:sharpness"); ids.add("minecraft:smite"); ids.add("minecraft:bane_of_arthropods");
            ids.add("minecraft:looting"); ids.add("minecraft:fire_aspect"); ids.add("minecraft:sweeping_edge");
            ids.add("minecraft:unbreaking"); ids.add("minecraft:mending");
        } else {
            ids.add("minecraft:efficiency"); ids.add("minecraft:fortune"); ids.add("minecraft:silk_touch");
            ids.add("minecraft:unbreaking"); ids.add("minecraft:mending");
            if (path.endsWith("axe")) ids.add("minecraft:sharpness");
        }
        return ids.stream().map(ENCHANTMENTS::get).filter(java.util.Objects::nonNull).toList();
    }

    public Map<String, Integer> preset(Item item) {
        Map<String,Integer> value=parsePresets().get(Registries.ITEM.getId(item).toString());
        return value==null?Map.of():Map.copyOf(value);
    }

    public void setEnchant(Item item, String enchantmentId, int level) {
        Map<String, LinkedHashMap<String, Integer>> all = parsePresets();
        String itemId = Registries.ITEM.getId(item).toString();
        LinkedHashMap<String, Integer> preset = all.computeIfAbsent(itemId, ignored -> new LinkedHashMap<>());
        if (level <= 0) preset.remove(enchantmentId); else {
            EnchantChoice choice = ENCHANTMENTS.get(enchantmentId);
            preset.put(enchantmentId, Math.min(choice == null ? level : choice.maxLevel(), level));
            removeExclusiveProtection(preset, enchantmentId);
            if (enchantmentId.endsWith("silk_touch")) preset.remove("minecraft:fortune");
            if (enchantmentId.endsWith("fortune")) preset.remove("minecraft:silk_touch");
        }
        presetData.setValue(serializePresets(all));
    }

    private static void removeExclusiveProtection(Map<String,Integer> preset,String chosen) {
        if (!chosen.endsWith("protection") || chosen.endsWith("feather_falling")) return;
        for (String id : List.of("minecraft:protection", "minecraft:blast_protection",
                "minecraft:projectile_protection", "minecraft:fire_protection")) if (!id.equals(chosen)) preset.remove(id);
    }

    @Override public void onEnable() {
        resetRun();
        if (mode.getValue().startsWith("Order")) {
            phase = Phase.IDLE;
            setStatus("Order mode is locked · In development");
            return;
        }
        runItems = availableItems().stream().filter(this::selected).toList();
        if (runItems.isEmpty()) {
            phase = Phase.IDLE;
            setStatus("Choose at least one item");
            mc.setScreen(new ForgeTraderScreen(mc.currentScreen, this));
            return;
        }
        prepareBookQueue(runItems);
        LinkedHashMap<Item,Integer> needs = new LinkedHashMap<>();
        // Buy one fresh, undamaged base item for every selected product. Never
        // forge or resell a matching piece that happened to be in the user's
        // inventory before this run.
        for (Item item : runItems) needs.put(item, 1);
        int anvilNeed=Math.max(1,(bookQueue.size()+7)/8);
        int bottleNeed=Math.max(64,bookQueue.size()*32+runItems.size()*12);
        needs.put(Items.ANVIL, anvilNeed);
        needs.put(Items.EXPERIENCE_BOTTLE, bottleNeed);
        auction.configureSafeRestock(stack -> !runItems.contains(stack.getItem())
                || stack.getEnchantments().isEmpty()&&stack.getDamage()==0);
        // AuctionSession performs the same guarded page scan, cheapest-unit
        // comparison, vanished-listing refresh and delivery retry loop used by
        // the schematic builder. Search farther before declaring unavailable.
        auction.begin(needs, true, BigDecimal.valueOf(maxSpend.getValue()), 40, 32);
        phase = Phase.BASE_ITEMS;
        setStatus("Checking best-value equipment listings");
    }

    @Override public void onDisable() {
        auction.cancel();PvpInputManager.releasePrefix("frost-forge-");bookQueue.clear();currentBook=null;phase=Phase.IDLE;
    }

    @Override public boolean disableAfterFailure() { return false; }

    @Override public void onTick() {
        if (phase == Phase.IDLE || phase == Phase.READY || phase == Phase.FAILED) return;
        if(mc.player==null||mc.world==null||mc.interactionManager==null){failRun("Join DonutSMP before starting");return;}
        if(delay>0){delay--;return;}
        if(phase==Phase.PREPARE_ANVIL){tickPrepareAnvil();return;}
        if(phase==Phase.FORGING){tickForge();return;}
        if(phase==Phase.XP){tickXp();return;}
        if(phase==Phase.SELLING){tickSelling();return;}
        auction.tick();
        if (auction.state() == AuctionSession.State.FAILED) {
            failRun(auction.failure());
            return;
        }
        if (auction.state() != AuctionSession.State.DONE) {
            String stage=phase==Phase.BASE_ITEMS?"Equipment":phase==Phase.BOOKS?"Enchantments":"Value check";
            setStatus(stage + " · " + auction.activity());
            return;
        }
        if(phase==Phase.BASE_ITEMS){
            spentTotal=spentTotal.add(auction.spent());phase=Phase.BOOKS;
            if(startNextBook())return;
            beginForging();return;
        }
        if(phase==Phase.BOOKS){
            spentTotal=spentTotal.add(auction.spent());
            if(startNextBook())return;
            beginForging();return;
        }
        if(phase==Phase.QUOTING){finishQuote();}
    }

    private boolean startNextBook() {
        currentBook = bookQueue.pollFirst();
        if (currentBook == null) return false;
        RegistryKey<Enchantment> key = RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(currentBook.enchantment().id()));
        auction.configureSafeRestock(stack -> {
            if (!stack.isOf(Items.ENCHANTED_BOOK)) return false;
            var stored = stack.get(DataComponentTypes.STORED_ENCHANTMENTS);
            if (stored == null) return false;
            return stored.getEnchantments().stream().anyMatch(entry -> entry.matchesKey(key)
                    && stored.getLevel(entry) >= currentBook.level());
        });
        auction.begin(Map.of(Items.ENCHANTED_BOOK, 1), true,
                BigDecimal.valueOf(maxSpend.getValue()).subtract(spentTotal).max(BigDecimal.ONE), 40, 32);
        setStatus("Buying " + currentBook.enchantment().label() + " " + roman(currentBook.level()));
        return true;
    }

    private void resetRun(){
        auction.cancel();PvpInputManager.releasePrefix("frost-forge-");
        spentTotal=BigDecimal.ZERO;bookQueue.clear();quoteQueue.clear();sellQueue.clear();resaleQuotes.clear();
        currentBook=null;forgeItem=null;quotedItem=null;sellItem=null;forgeEnchantId=null;
        forgeEnchantLevel=forgeStep=delay=wait=xpTarget=sellBaseline=sellAttempts=0;
        anvilPos=placementPos=null;sellPrice=BigDecimal.ZERO;runItems=List.of();phase=Phase.IDLE;
    }

    private void failRun(String message){
        auction.cancel();PvpInputManager.releasePrefix("frost-forge-");phase=Phase.FAILED;
        setStatus("Stopped · "+(message==null?"unknown problem":message));
    }

    private void beginForging(){
        auction.cancel();mc.setScreen(null);phase=Phase.PREPARE_ANVIL;forgeStep=wait=delay=0;
        setStatus("Preparing anvil and experience");
    }

    private void tickPrepareAnvil(){
        if(mc.currentScreen instanceof AnvilScreen){phase=Phase.FORGING;forgeStep=wait=0;return;}
        if(mc.currentScreen!=null){mc.setScreen(null);delay=2;return;}
        if(anvilPos==null||!(mc.world.getBlockState(anvilPos).getBlock() instanceof AnvilBlock))anvilPos=findAnvil();
        if(anvilPos==null){
            if(placementPos==null)placementPos=findAnvilPlacement();
            if(placementPos==null){failRun("Stand near a solid two-block-wide floor so the anvil can be placed safely");return;}
            if(!ensureHotbar(Items.ANVIL)){failRun("No purchased anvil reached the inventory");return;}
            BlockPos support=placementPos.down();
            lookAt(Vec3d.ofCenter(support).add(0,.5,0));
            if(rayMatches(support,Direction.UP)){
                PvpInputManager.tapMouse("frost-forge-use",PvpInputManager.MouseButton.USE);
                delay=5;
                if(mc.world.getBlockState(placementPos).getBlock() instanceof AnvilBlock){anvilPos=placementPos;placementPos=null;}
            }
            if(++wait>120){placementPos=null;wait=0;}
            setStatus("Placing the forging anvil");return;
        }
        lookAt(Vec3d.ofCenter(anvilPos));
        if(mc.crosshairTarget instanceof BlockHitResult hit&&hit.getType()==HitResult.Type.BLOCK&&hit.getBlockPos().equals(anvilPos)){
            PvpInputManager.tapMouse("frost-forge-use",PvpInputManager.MouseButton.USE);delay=5;
        }
        if(++wait>120){anvilPos=null;wait=0;}
        setStatus("Opening the forging anvil");
    }

    private void tickForge(){
        if(!(mc.currentScreen instanceof AnvilScreen screen)){phase=Phase.PREPARE_ANVIL;wait=0;return;}
        AnvilScreenHandler handler=screen.getScreenHandler();
        if(forgeStep==0){
            ForgeWork work=nextForgeWork();
            if(work==null){mc.setScreen(null);beginQuotes();return;}
            forgeItem=work.item;forgeEnchantId=work.enchantId;forgeEnchantLevel=work.level;
            int slot=findBestGearSlot(forgeItem);
            if(slot<0){failRun("The purchased "+forgeItem.getName().getString()+" is missing");return;}
            click(handler,playerHandlerSlot(slot),SlotActionType.QUICK_MOVE);forgeStep=1;wait=0;delay=4;
            setStatus("Forging "+forgeItem.getName().getString()+" · "+ENCHANTMENTS.get(forgeEnchantId).label()+" "+roman(forgeEnchantLevel));return;
        }
        if(forgeStep==1){
            if(!handler.getSlot(0).getStack().isOf(forgeItem)){if(++wait>50){forgeStep=0;wait=0;}return;}
            int book=findBookSlot(forgeEnchantId,forgeEnchantLevel);
            if(book<0){failRun("Required book missing: "+ENCHANTMENTS.get(forgeEnchantId).label()+" "+roman(forgeEnchantLevel));return;}
            click(handler,playerHandlerSlot(book),SlotActionType.QUICK_MOVE);forgeStep=2;wait=0;delay=4;return;
        }
        if(forgeStep==2){
            ItemStack output=handler.getSlot(2).getStack();
            int cost=handler.getLevelCost();
            if(output.isEmpty()||cost<=0){if(++wait>80){failRun("Anvil rejected "+ENCHANTMENTS.get(forgeEnchantId).label()+" for "+forgeItem.getName().getString());}return;}
            if(mc.player.experienceLevel<cost){xpTarget=cost+2;mc.setScreen(null);phase=Phase.XP;forgeStep=0;wait=0;return;}
            click(handler,2,SlotActionType.QUICK_MOVE);forgeStep=3;wait=0;delay=4;return;
        }
        if(handler.getSlot(0).getStack().isEmpty()&&handler.getSlot(1).getStack().isEmpty()){
            forgeStep=0;forgeItem=null;forgeEnchantId=null;wait=0;delay=2;return;
        }
        if(++wait>60){forgeStep=0;wait=0;}
    }

    private void tickXp(){
        if(mc.currentScreen!=null){mc.setScreen(null);delay=2;return;}
        if(mc.player.experienceLevel>=xpTarget){phase=Phase.PREPARE_ANVIL;wait=0;return;}
        if(!ensureHotbar(Items.EXPERIENCE_BOTTLE)){failRun("More experience bottles are required");return;}
        mc.player.setPitch(89f);PvpInputManager.tapMouse("frost-forge-use",PvpInputManager.MouseButton.USE);
        delay=2;setStatus("Using experience bottles · level "+mc.player.experienceLevel+" / "+xpTarget);
    }

    private record ForgeWork(Item item,String enchantId,int level){}
    private ForgeWork nextForgeWork(){
        for(Item item:runItems){
            int slot=findBestGearSlot(item);if(slot<0)continue;
            ItemStack stack=mc.player.getInventory().getStack(slot);
            for(var need:preset(item).entrySet())if(enchantLevel(stack,need.getKey())<need.getValue())
                return new ForgeWork(item,need.getKey(),need.getValue());
        }
        return null;
    }

    private void beginQuotes(){
        quoteQueue.clear();quoteQueue.addAll(runItems);resaleQuotes.clear();phase=Phase.QUOTING;startNextQuote();
    }
    private void startNextQuote(){
        quotedItem=quoteQueue.pollFirst();
        if(quotedItem==null){prepareSales();return;}
        auction.configureSafeRestock(stack->stack.isOf(quotedItem)&&hasPreset(stack,quotedItem));
        auction.begin(Map.of(quotedItem,1),false,null,40,32);
        setStatus("Checking resale value · "+quotedItem.getName().getString());
    }
    private void finishQuote(){
        resaleQuotes.put(quotedItem,auction.estimate());auction.cancel();startNextQuote();
    }
    private void prepareSales(){
        sellQueue.clear();
        BigDecimal share=runItems.isEmpty()?spentTotal:spentTotal.divide(BigDecimal.valueOf(runItems.size()),2,java.math.RoundingMode.UP);
        BigDecimal threshold=share.multiply(BigDecimal.valueOf(100L+minimumMargin.getValue())).divide(BigDecimal.valueOf(100),2,java.math.RoundingMode.UP);
        for(Item item:runItems)if(resaleQuotes.getOrDefault(item,BigDecimal.ZERO).compareTo(threshold)>=0)sellQueue.addLast(item);
        phase=Phase.SELLING;sellItem=null;delay=0;tickSelling();
    }
    private void tickSelling(){
        if(mc.currentScreen!=null){mc.setScreen(null);delay=2;return;}
        if(sellItem==null){
            sellItem=sellQueue.pollFirst();sellAttempts=0;wait=0;
            if(sellItem==null){phase=Phase.READY;setStatus("Finished · profitable gear listed; low-margin gear retained");return;}
            int slot=findCompletedSlot(sellItem);
            if(slot<0){sellItem=null;return;}
            moveToHotbar(slot);sellBaseline=auction.count(sellItem);
            BigDecimal quote=resaleQuotes.getOrDefault(sellItem,BigDecimal.ZERO);
            sellPrice=quote.multiply(BigDecimal.valueOf(.98)).setScale(0,java.math.RoundingMode.DOWN).max(BigDecimal.ONE);
            mc.player.networkHandler.sendChatCommand("ah sell "+sellPrice.toPlainString());sellAttempts=1;delay=20;
            setStatus("Listing "+sellItem.getName().getString()+" · $"+sellPrice.toPlainString());return;
        }
        if(auction.count(sellItem)<sellBaseline){sellItem=null;delay=8;return;}
        if(++wait>100){
            if(sellAttempts<2){int slot=findCompletedSlot(sellItem);if(slot>=0)moveToHotbar(slot);mc.player.networkHandler.sendChatCommand("ah sell "+sellPrice.toPlainString());sellAttempts++;wait=0;delay=20;}
            else{setStatus("Listing was not accepted; retained "+sellItem.getName().getString());sellItem=null;delay=8;}
        }
    }

    private BlockPos findAnvil(){
        BlockPos p=mc.player.getBlockPos();
        for(int r=0;r<=4;r++)for(int dx=-r;dx<=r;dx++)for(int dz=-r;dz<=r;dz++)for(int dy=-1;dy<=1;dy++){
            BlockPos q=p.add(dx,dy,dz);if(mc.world.getBlockState(q).getBlock() instanceof AnvilBlock)return q;
        }return null;
    }
    private BlockPos findAnvilPlacement(){
        BlockPos feet=mc.player.getBlockPos();
        for(Direction d:Direction.Type.HORIZONTAL){BlockPos q=feet.offset(d),below=q.down();
            if(mc.world.getBlockState(q).isAir()&&mc.world.getBlockState(q.up()).isAir()
                    &&!mc.world.getBlockState(below).getCollisionShape(mc.world,below).isEmpty())return q;}
        return null;
    }
    private boolean ensureHotbar(Item item){
        for(int i=0;i<9;i++)if(mc.player.getInventory().getStack(i).isOf(item)){mc.player.getInventory().setSelectedSlot(i);return true;}
        for(int i=9;i<36;i++)if(mc.player.getInventory().getStack(i).isOf(item)){
            int hotbar=mc.player.getInventory().getSelectedSlot();
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId,i,hotbar,SlotActionType.SWAP,mc.player);return true;}
        return false;
    }
    private void lookAt(Vec3d point){
        Vec3d delta=point.subtract(mc.player.getEyePos());double horizontal=Math.hypot(delta.x,delta.z);
        float yaw=(float)Math.toDegrees(Math.atan2(-delta.x,delta.z));float pitch=(float)-Math.toDegrees(Math.atan2(delta.y,horizontal));
        mc.player.setYaw(mc.player.getYaw()+MathHelper.clamp(MathHelper.wrapDegrees(yaw-mc.player.getYaw()),-24f,24f));
        mc.player.setPitch(mc.player.getPitch()+MathHelper.clamp(pitch-mc.player.getPitch(),-18f,18f));
    }
    private boolean rayMatches(BlockPos pos,Direction side){return mc.crosshairTarget instanceof BlockHitResult hit
            &&hit.getType()==HitResult.Type.BLOCK&&hit.getBlockPos().equals(pos)&&hit.getSide()==side;}
    private void click(AnvilScreenHandler handler,int slot,SlotActionType action){
        mc.interactionManager.clickSlot(handler.syncId,slot,0,action,mc.player);
    }
    private static int playerHandlerSlot(int inventorySlot){return inventorySlot<9?30+inventorySlot:inventorySlot-6;}
    private int findBestGearSlot(Item item){
        int best=-1,bestScore=-1;
        for(int i=0;i<36;i++){ItemStack s=mc.player.getInventory().getStack(i);if(!s.isOf(item))continue;
            int score=0;for(var e:preset(item).entrySet())score+=Math.min(e.getValue(),enchantLevel(s,e.getKey()));
            if(score>=bestScore){best=i;bestScore=score;}}
        return best;
    }
    private int findCompletedSlot(Item item){
        for(int i=35;i>=0;i--){ItemStack s=mc.player.getInventory().getStack(i);if(s.isOf(item)&&hasPreset(s,item))return i;}return -1;
    }
    private int findBookSlot(String id,int level){
        RegistryKey<Enchantment> key=RegistryKey.of(RegistryKeys.ENCHANTMENT,Identifier.of(id));
        for(int i=0;i<36;i++){ItemStack s=mc.player.getInventory().getStack(i);if(!s.isOf(Items.ENCHANTED_BOOK))continue;
            var stored=s.get(DataComponentTypes.STORED_ENCHANTMENTS);if(stored!=null&&stored.getEnchantments().stream().anyMatch(e->e.matchesKey(key)&&stored.getLevel(e)>=level))return i;}
        return -1;
    }
    private int enchantLevel(ItemStack stack,String id){
        RegistryKey<Enchantment> key=RegistryKey.of(RegistryKeys.ENCHANTMENT,Identifier.of(id));
        return stack.getEnchantments().getEnchantments().stream().filter(e->e.matchesKey(key)).mapToInt(e->stack.getEnchantments().getLevel(e)).max().orElse(0);
    }
    private boolean hasPreset(ItemStack stack,Item item){return preset(item).entrySet().stream().allMatch(e->enchantLevel(stack,e.getKey())>=e.getValue());}
    private void moveToHotbar(int inventorySlot){
        if(inventorySlot<9){mc.player.getInventory().setSelectedSlot(inventorySlot);return;}
        int hotbar=mc.player.getInventory().getSelectedSlot();
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId,inventorySlot,hotbar,SlotActionType.SWAP,mc.player);
    }

    private void prepareBookQueue(List<Item> chosen) {
        bookQueue.clear();
        Map<String, LinkedHashMap<String,Integer>> presets = parsePresets();
        for (Item item : chosen) {
            String itemId = Registries.ITEM.getId(item).toString();
            for (var entry : presets.getOrDefault(itemId, new LinkedHashMap<>()).entrySet()) {
                EnchantChoice choice = ENCHANTMENTS.get(entry.getKey());
                if (choice != null) bookQueue.addLast(new EnchantNeed(itemId, choice, entry.getValue()));
            }
        }
    }

    private void setStatus(String value) { status.setValue(value == null ? "" : value); }

    private Map<String, LinkedHashMap<String,Integer>> parsePresets() {
        LinkedHashMap<String, LinkedHashMap<String,Integer>> result = new LinkedHashMap<>();
        String raw = presetData.getValue();
        if (raw == null || raw.isBlank()) return result;
        for (String itemPart : raw.split(";")) {
            String[] pair = itemPart.split("=", 2);
            if (pair.length != 2) continue;
            LinkedHashMap<String,Integer> values = new LinkedHashMap<>();
            for (String enchant : pair[1].split("\\+")) {
                String[] level = enchant.split("@", 2);
                if (level.length != 2 || !ENCHANTMENTS.containsKey(level[0])) continue;
                try { values.put(level[0], Integer.parseInt(level[1])); } catch (NumberFormatException ignored) {}
            }
            result.put(pair[0], values);
        }
        return result;
    }

    private static String serializePresets(Map<String, ? extends Map<String,Integer>> values) {
        ArrayList<String> items = new ArrayList<>();
        values.forEach((item, enchants) -> {
            String body = enchants.entrySet().stream().map(e -> e.getKey() + "@" + e.getValue())
                    .reduce((a,b) -> a + "+" + b).orElse("");
            if (!body.isBlank()) items.add(item + "=" + body);
        });
        return String.join(";", items);
    }

    private static String defaultPresetData() {
        LinkedHashMap<String,Map<String,Integer>> all = new LinkedHashMap<>();
        for (String material : List.of("diamond", "netherite")) {
            for (String armor : List.of("helmet", "chestplate", "boots"))
                all.put("minecraft:" + material + "_" + armor, preset("minecraft:protection",4));
            all.put("minecraft:" + material + "_leggings", preset("minecraft:blast_protection",4));
            all.put("minecraft:" + material + "_pickaxe", preset("minecraft:efficiency",5));
        }
        return serializePresets(all);
    }

    private static Map<String,Integer> preset(String main,int level) {
        LinkedHashMap<String,Integer> result = new LinkedHashMap<>();
        result.put(main,level); result.put("minecraft:unbreaking",3); result.put("minecraft:mending",1);
        return result;
    }

    private static OptionEntry[] itemOptions() {
        ArrayList<OptionEntry> options = new ArrayList<>();
        for (String material : List.of("diamond", "netherite")) for (String suffix : SUFFIXES) {
            String id = "minecraft:" + material + "_" + suffix;
            Item item = Registries.ITEM.get(Identifier.of(id));
            if (item == Items.AIR) continue;
            options.add(new OptionEntry(id, item.getName().getString(), new ItemStack(item)));
        }
        return options.toArray(OptionEntry[]::new);
    }

    private static Map<String,EnchantChoice> enchantments() {
        LinkedHashMap<String,EnchantChoice> map = new LinkedHashMap<>();
        add(map,"protection","Protection",4); add(map,"blast_protection","Blast Protection",4);
        add(map,"projectile_protection","Projectile Protection",4); add(map,"fire_protection","Fire Protection",4);
        add(map,"unbreaking","Unbreaking",3); add(map,"mending","Mending",1);
        add(map,"respiration","Respiration",3); add(map,"aqua_affinity","Aqua Affinity",1);
        add(map,"feather_falling","Feather Falling",4); add(map,"depth_strider","Depth Strider",3);
        add(map,"soul_speed","Soul Speed",3); add(map,"sharpness","Sharpness",5);
        add(map,"smite","Smite",5); add(map,"bane_of_arthropods","Bane of Arthropods",5);
        add(map,"looting","Looting",3); add(map,"fire_aspect","Fire Aspect",2);
        add(map,"sweeping_edge","Sweeping Edge",3); add(map,"efficiency","Efficiency",5);
        add(map,"fortune","Fortune",3); add(map,"silk_touch","Silk Touch",1);
        return Map.copyOf(map);
    }

    private static void add(Map<String,EnchantChoice> map,String path,String label,int max) {
        String id="minecraft:"+path; map.put(id,new EnchantChoice(id,label,max));
    }

    public static String roman(int level) {
        return switch (level) { case 1 -> "I"; case 2 -> "II"; case 3 -> "III"; case 4 -> "IV"; case 5 -> "V"; default -> Integer.toString(level); };
    }
}
