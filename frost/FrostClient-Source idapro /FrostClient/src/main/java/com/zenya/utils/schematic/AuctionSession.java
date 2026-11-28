package com.zenya.utils.schematic;

import com.zenya.mixin.DialogScreenAccessor;
import com.zenya.utils.schematic.AuctionConfirmation;
import com.zenya.utils.schematic.AuctionPrice;
import com.zenya.utils.schematic.BuilderInput;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.dialog.DialogScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryOps;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.component.type.LoreComponent;

public final class AuctionSession {
    /** GUI clicks do not hit the chat command spam limiter. */
    private static final int GUI_CLICK_DELAY=4;
    private static final int DIALOG_DELAY=4;
    private static final int DELIVERY_POLL_DELAY=8;
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final BuilderInput input = new BuilderInput();
    private final Consumer<String> report;
    private final LinkedHashMap<Item, Integer> needs = new LinkedHashMap();
    /** Full remaining schematic demand, including layers not bought yet. */
    private final Map<Item,Integer> plannedDemand=new LinkedHashMap<>();
    public void valueAgainstPlan(Map<Item,Integer> remaining){
        plannedDemand.clear();
        if(remaining!=null)remaining.forEach((item,count)->{
            if(item!=null&&count!=null&&count>0)plannedDemand.put(item,count);
        });
    }
    private State state = State.IDLE;
    private Predicate<ItemStack> listingFilter=stack->true;
    public void configureSafeRestock(Predicate<ItemStack> filter){listingFilter=java.util.Objects.requireNonNull(filter);}
    private Item current;
    private java.util.Set<Item> fullStackItems=java.util.Set.of();
    public void requireFullStacks(java.util.Set<Item> items){fullStackItems=java.util.Set.copyOf(items);}
    public static boolean acceptableStack(int count,boolean fullStack){return count>0&&(!fullStack||count==64);}
    private int quantity;
    private int delay;
    private int waited;
    private int page;
    private int maxPages;
    private int pacing;
    private int sortClicks;
    private int beforeCount;
    private boolean buying;
    private Screen priorScreen;
    private String signature = "";
    private int stable;
    private Listing pending;
    private final Map<Item,BigDecimal> itemEstimates=new LinkedHashMap<>();
    public Map<Item,BigDecimal> itemEstimates(){return Map.copyOf(itemEstimates);}
    private int totalUnits,finishedUnits;
    private final Map<Item,Integer> quotedUnits=new LinkedHashMap<>();
    public Map<Item,Integer> quotedUnits(){return Map.copyOf(quotedUnits);}
    public int totalUnits(){return totalUnits;}
    public int finishedUnits(){return finishedUnits;}
    public String activity(){return current==null?"Finishing auction scan":current.getName().getString();}
    private BigDecimal estimate = BigDecimal.ZERO;
    private BigDecimal spent = BigDecimal.ZERO;
    private BigDecimal budget = BigDecimal.ZERO;
    private String failure = "";
    private final AuctionPurchasePolicy highCost=new AuctionPurchasePolicy();
    private DialogScreen approvalDialog;
    private final java.util.Set<String> unavailable=new java.util.HashSet<>();
    private final java.util.Set<Item> unsupplied=new java.util.LinkedHashSet<>();
    /** Items this session could not find suitable listings for; the build continues without them. */
    public java.util.Set<Item> unsupplied(){return java.util.Set.copyOf(unsupplied);}
    private boolean purchaseSent,explicitlySold;
    /** The server confirmed money moved for the pending purchase. */
    private boolean acknowledged;
    private int deliveryRetries;
    private java.util.List<String> searchQueries=java.util.List.of();
    private int searchQueryIndex;
    private boolean foundExactForCurrent;
    /** A purchase the server took payment for that has not reached the inventory. */
    private static final class Owed{int amount;int baseline;}
    private final java.util.LinkedHashMap<Item,Owed> owed=new java.util.LinkedHashMap<>();
    /** Units already paid for but not in inventory yet; never re-bought until they arrive. */
    public int owed(Item item){
        Owed record=owed.get(item);
        if(record==null)return 0;
        if(record.amount>0&&this.count(item)>=record.baseline+record.amount){owed.remove(item);return 0;}
        return record.amount;
    }
    /** Debts belong to the world session; a world/server change erases them. */
    public void clearOwed(){owed.clear();}
    private BigDecimal pendingReservation=BigDecimal.ZERO;
    private int replacements;
    public boolean awaitingPriceApproval(){return state==State.WAIT_APPROVAL;}
    public boolean answerPrice(String token,boolean yes){return highCost.reply(token,yes);}
    public boolean answerPrice(boolean yes){return answerPrice(highCost.token(),yes);}
    public void serverMessage(String text){
        if(state==State.IDLE||state==State.DONE||state==State.FAILED)return;
        if(pending==null)return;
        if(state!=State.DIALOG&&state!=State.DELIVERY&&state!=State.WAIT_APPROVAL)return;
        if(AuctionPurchasePolicy.isPurchaseConfirmation(text))acknowledged=true;
        else if(AuctionPurchasePolicy.isSoldResponse(text))explicitlySold=true;
    }
    public void beginAutomatic(Map<Item,Integer> requirements,int spacing,int pageLimit){begin(requirements,true,null,spacing,pageLimit);}
    private BigDecimal remainingBudget(){return budget==null?null:budget.subtract(spent);}


    public AuctionSession(Consumer<String> report) {
        this.report = report;
    }

    public State state() {
        return this.state;
    }

    public BigDecimal estimate() {
        return this.estimate;
    }

    public BigDecimal spent() {
        return this.spent;
    }

    public String failure() {
        return this.failure;
    }

    public void begin(Map<Item, Integer> requirements, boolean purchase, BigDecimal available, int spacingTicks, int pageLimit) {
        fullStackItems=java.util.Set.of();
        this.needs.clear();
        this.plannedDemand.clear();
        highCost.clear();approvalDialog=null;unavailable.clear();purchaseSent=false;explicitlySold=false;pendingReservation=BigDecimal.ZERO;replacements=0;
        acknowledged=false;deliveryRetries=0;searchQueries=java.util.List.of();searchQueryIndex=0;foundExactForCurrent=false;
        itemEstimates.clear();unsupplied.clear();
        requirements.forEach((item, count) -> {
            if (count > 0) {
                this.needs.put((Item)item, (Integer)count);
            }
        });
        totalUnits=needs.values().stream().mapToInt(Integer::intValue).sum();finishedUnits=0;quotedUnits.clear();
        this.buying = purchase;
        this.budget = available;
        this.pacing = Math.max(40, spacingTicks);
        this.maxPages = pageLimit;
        this.estimate = this.spent = BigDecimal.ZERO;
        this.current = null;
        this.pending = null;
        this.signature = "";
        this.failure = "";
        this.state = State.OPEN;
        this.delay = 0;
        this.waited = 0;
    }

    public void cancel() {
        highCost.clear();approvalDialog=null;
        this.state = State.IDLE;
        this.pending = null;
        this.needs.clear();
    }

    public void fail(String reason) {
        highCost.clear();approvalDialog=null;
        this.failure = reason;
        this.state = State.FAILED;
        this.report.accept(reason);
    }

    public void tick() {
        if (this.state == State.IDLE || this.state == State.DONE || this.state == State.FAILED) {
            return;
        }
        if (this.mc.player == null || this.mc.world == null || this.mc.getNetworkHandler() == null) {
            this.fail("Disconnected during auction operation.");
            return;
        }
        if(state==State.WAIT_APPROVAL){
            try{
                if(explicitlySold){refreshUnavailable();return;}
                if(highCost.decision()==AuctionPurchasePolicy.Decision.NO){fail("Expensive listing declined; purchase cancelled.");return;}
                if(highCost.decision()==AuctionPurchasePolicy.Decision.YES&&mc.isWindowFocused()
                        &&(mc.currentScreen==null||mc.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen)){
                    mc.setScreen(approvalDialog);transition(State.DIALOG,0);
                }
            }catch(RuntimeException ex){fail(ex.getMessage());}
            return;
        }
        if (!this.mc.isWindowFocused()) {
            return; // Wait for focus instead of stopping; the run resumes on its own.
        }
        if(explicitlySold&&pending!=null){
            try{refreshUnavailable();}catch(RuntimeException ex){fail(ex.getMessage());}return;
        }
        if (this.delay > 0) {
            --this.delay;
            return;
        }
        if (++this.waited > (state == State.DELIVERY ? 600 : 300)) {
            if (state == State.DELIVERY && purchaseSent) {
                // Handled inside delivery(): the distinction between an order
                // that never landed and stock that is already paid for decides
                // between refund-and-reorder and owed-bookkeeping.
                this.waited = 600;
                delivery();
                return;
            }
            report.accept("Auction step timed out; re-issuing the search.");
            this.pending = null;
            purchaseSent = false;
            transition(State.OPEN, Math.max(this.pacing, 100));
            return;
        }
        try {
            switch (state) {
                case OPEN -> open();
                case WAIT_PAGE -> readPage();
                case DIALOG -> confirm();
                case DELIVERY -> delivery();
                default -> { }
            }
        }
        catch (RuntimeException ex) {
            this.fail("Auction stopped: " + ex.getMessage());
        }
    }

    private void open() {
        HandledScreen s;
        Screen screen;
        if (this.current == null) {
            if (this.needs.isEmpty()) {
                this.state = State.DONE;
                this.closeAuction();
                return;
            }
            this.current = this.needs.keySet().iterator().next();
            this.quantity = (Integer)this.needs.remove(this.current);
            // A stack or more of something is worth asking the auction for as a
            // stack first; anything smaller goes straight to the plain search.
            this.searchQueries = searchNames(this.current);
            this.searchQueryIndex = 0;
            this.foundExactForCurrent = false;
        }
        if (!(this.mc.currentScreen == null || (screen = this.mc.currentScreen) instanceof HandledScreen && this.auction(s = (HandledScreen)screen))) {
            return; // An unrelated screen is open: wait for it to close instead of stopping.
        }
        this.closeAuction();
        String query = this.searchQueryIndex < this.searchQueries.size()
                ? this.searchQueries.get(this.searchQueryIndex)
                : Registries.ITEM.getId(this.current).getPath().replace('_', ' ');
        this.mc.getNetworkHandler().sendChatCommand("ah " + query);
        this.page = 1;
        this.sortClicks = 0;
        this.priorScreen = null;
        this.signature = "";
        this.stable = 0;
        this.transition(State.WAIT_PAGE, this.pacing);
    }

    /** Auction search terms for an item: stack search first when a stack or more is needed. */
    private java.util.List<String> searchNames(Item item){
        java.util.ArrayList<String> names=new java.util.ArrayList<>();
        String display=item.getName().getString().trim().toLowerCase(java.util.Locale.ROOT);
        String registry=Registries.ITEM.getId(item).getPath().replace('_',' ');
        // Any multi-unit requirement can be cheaper as a stack. Try the stack
        // market first, then fall back to ordinary item-name results. This is
        // what prevents buying ten 40k singles while a 70k stack exists.
        if(this.quantity>1)addSearchName(names,"stack "+display);
        addSearchName(names,display);
        addSearchName(names,registry);
        if(registry.endsWith(" block"))addSearchName(names,"block of "+registry.substring(0,registry.length()-" block".length()));
        return java.util.List.copyOf(names);
    }
    private static void addSearchName(java.util.List<String> names,String candidate){
        if(candidate!=null&&!candidate.isBlank()&&!names.contains(candidate))names.add(candidate);
    }

    private boolean auction(HandledScreen<?> screen) {
        return screen.getTitle().getString().matches("Auction \\(Page [1-9][0-9]*\\)") && screen.getScreenHandler().slots.size() == 90;
    }

    private boolean control(HandledScreen<?> screen, int index, String id, String label) {
        ItemStack stack = screen.getScreenHandler().getSlot(index).getStack();
        return Registries.ITEM.getId(stack.getItem()).toString().equals(id) && stack.getName().getString().equals(label);
    }

    private boolean lowest(HandledScreen<?> screen) {
        LoreComponent lore = (LoreComponent)screen.getScreenHandler().getSlot(47).getStack().get(DataComponentTypes.LORE);
        if (lore == null) {
            return false;
        }
        return lore.lines().stream().anyMatch(line -> line.getString().equals("\u25aa Lowest Price") && line.getStyle().getColor() != null && line.getStyle().getColor().getRgb() == 0xFFFFFF);
    }

    private void readPage() {
        Screen screen = this.mc.currentScreen;
        if (!(screen instanceof HandledScreen)) {
            return;
        }
        HandledScreen<?> screen2 = (HandledScreen<?>)screen;
        if (!this.auction(screen2)) {
            return; // Unexpected screen: wait for it to close instead of stopping.
        }
        if (!screen2.getScreenHandler().getCursorStack().isEmpty()) {
            return;
        }
        if (!this.control(screen2, 47, "minecraft:hopper", "Filter")) {
            return;
        }
        if (!this.lowest(screen2)) {
            if (++this.sortClicks > 3) {
                report.accept("Cannot establish Lowest Price sorting; restarting the item search.");
                this.sortClicks = 0;
                transition(State.OPEN, Math.max(this.pacing, 100));
                return;
            }
            this.input.slot(screen2, 47);
            this.signature = "";
            this.stable = 0;
            this.priorScreen = screen2;
            this.transition(State.WAIT_PAGE, GUI_CLICK_DELAY);
            return;
        }
        if (!screen2.getTitle().getString().equals("Auction (Page " + this.page + ")")) {
            return;
        }
        StringBuilder contents = new StringBuilder();
        for (int i = 0; i < 45; ++i) {
            ItemStack stack = screen2.getScreenHandler().getSlot(i).getStack();
            contents.append(Registries.ITEM.getId(stack.getItem())).append(':').append(stack.getCount());
            LoreComponent lore = (LoreComponent)stack.get(DataComponentTypes.LORE);
            if (lore == null) continue;
            lore.lines().forEach(line -> contents.append(line.getString()));
        }
        String fingerprint = contents.toString();
        if (!fingerprint.equals(this.signature) || screen2 != this.priorScreen) {
            this.signature = fingerprint;
            this.priorScreen = screen2;
            this.stable = 0;
            return;
        }
        // Three identical inventory snapshots are enough to prove that the
        // server finished populating this page. Ten added visible latency to
        // every pricing page without improving listing validation.
        if (++this.stable < 3) {
            return;
        }
        // Validate the server's search term against the returned listings: if
        // page one holds none of the wanted item, the next search name is tried
        // ("stack tuff" -> "tuff" -> registry name) before giving up.
        boolean hasExactItem = false;
        for (int i = 0; i < 45; ++i) {
            if (screen2.getScreenHandler().getSlot(i).getStack().isOf(this.current)) {hasExactItem = true;break;}
        }
        if (hasExactItem) this.foundExactForCurrent = true;
        if (!hasExactItem && !this.foundExactForCurrent && this.page == 1 && this.searchQueryIndex + 1 < this.searchQueries.size()) {
            ++this.searchQueryIndex;
            this.signature = "";
            this.stable = 0;
            this.priorScreen = null;
            transition(State.OPEN, 1);
            return;
        }
        var offers=new java.util.ArrayList<Listing>();
        for (int i = 0; i < 45; ++i) {
            List<String> prices;
            LoreComponent lore;
            ItemStack stack = screen2.getScreenHandler().getSlot(i).getStack();
            if (!stack.isOf(this.current) || stack.isEmpty() || !listingFilter.test(stack) || (lore = (LoreComponent)stack.get(DataComponentTypes.LORE)) == null || (prices = lore.lines().stream().map(line -> line.getString()).filter(line -> line.trim().startsWith("$")).toList()).size() != 1) continue;
            if(!acceptableStack(stack.getCount(),fullStackItems.contains(current)))continue;
            String key=stack.getItem()+"|"+stack.getCount()+"|"+stack.getComponents();
            if(buying&&unavailable.contains(key))continue;
            offers.add(new Listing(i,this.current,stack.getCount(),AuctionPrice.parse(prices.getFirst()),key));
        }
        // Compare what each offer costs for the units the build still needs.
        // Total-listing-price sorting incorrectly preferred a 40k single over
        // a 70k stack. Surplus is deliberately retained in inventory and will
        // satisfy later layers/restock rounds, so it is never bought twice.
        int futureMissing=Math.max(0,plannedDemand.getOrDefault(current,quantity)-count(current)-owed(current));
        int valueNeed=Math.max(this.quantity,futureMissing);
        offers.sort(bestValueOrder(valueNeed));
        for(Listing offer:offers){
            if (this.buying) {
                if (budget!=null && offer.price.upperBound().compareTo(remainingBudget()) > 0) {
                    report.accept("Listing exceeds the remaining spend limit; skipping to the next offer.");
                    unavailable.add(offer.fingerprint);
                    continue;
                }
                if (this.capacity(this.current) < offer.count) {
                    // Space, not the market, is the blocker: keep the listing
                    // eligible so it can be bought as soon as space frees up.
                    report.accept("Not enough free inventory space for this listing; freeing space and retrying.");
                    continue;
                }
                this.pending = offer;purchaseSent=false;explicitlySold=false;pendingReservation=BigDecimal.ZERO;highCost.clear();approvalDialog=null;
                this.beforeCount = this.count(this.current);
                this.input.slot(screen2, offer.slot);
                this.transition(State.DIALOG, DIALOG_DELAY);
                return;
            }
            this.estimate = this.estimate.add(offer.price.upperBound());
            itemEstimates.merge(current,offer.price.upperBound(),BigDecimal::add);
            quotedUnits.merge(current,offer.count,Integer::sum);
            finishedUnits+=Math.min(quantity,offer.count);
            this.quantity -= offer.count;
            if (this.quantity > 0) continue;
            this.nextItem();
            return;
        }
        if (this.page >= this.maxPages || !this.control(screen2, 53, "minecraft:arrow", "Next page")) {
            report.accept("The auction has no more suitable " + String.valueOf(Registries.ITEM.getId(this.current)) + " listings right now; continuing and re-checking on the next restock.");
            this.unsupplied.add(this.current);
            this.nextItem();
            return;
        }
        this.input.slot(screen2, 53);
        ++this.page;
        this.stable = 0;
        this.signature = "";
        this.transition(State.WAIT_PAGE, GUI_CLICK_DELAY);
    }

    private void confirm() {
        Screen screen = this.mc.currentScreen;
        if (!(screen instanceof DialogScreen)) {
            // No Yes was sent: a disappeared listing can be rescanned without duplicate spending.
            if(!purchaseSent&&waited>30&&(screen==null||screen instanceof HandledScreen<?> h&&auction(h)))refreshUnavailable();
            return;
        }
        DialogScreen screen2 = (DialogScreen)screen;
        Dialog dialog = ((DialogScreenAccessor)screen2).zenya$getDialog();
        JsonObject json = ((JsonElement)Dialog.CODEC.encodeStart((DynamicOps)RegistryOps.of((DynamicOps)JsonOps.INSTANCE, this.mc.world.getRegistryManager()), dialog).getOrThrow()).getAsJsonObject();
        AuctionPrice price = AuctionConfirmation.validate(json, Registries.ITEM.getId(this.pending.item).toString(), this.pending.count, this.pending.price, remainingBudget());
        if(AuctionPurchasePolicy.needsApproval(price))
            report.accept("High-value listing: buying "+pending.count+" x "+pending.item.getName().getString()
                    +" for up to $"+price.upperBound().toPlainString()+" inside the spend limit.");
        if(capacity(current)<pending.count){
            // Space is missing, not the market: keep the listing eligible and
            // retry once space is freed (the builder frees space on its own).
            report.accept("Inventory filled before the purchase; waiting for space and retrying.");
            pending=null;purchaseSent=false;explicitlySold=false;pendingReservation=BigDecimal.ZERO;highCost.clear();approvalDialog=null;
            transition(State.OPEN,Math.max(this.pacing,100));
            return;
        }
        approvalDialog=null;purchaseSent=true;pendingReservation=price.upperBound();
        this.spent = this.spent.add(price.upperBound());
        this.transition(State.DELIVERY, DELIVERY_POLL_DELAY);
        this.input.button((Screen)screen2, "Yes");
    }

    private void delivery() {
        if (this.mc.currentScreen instanceof DialogScreen) {
            return;
        }
        if (this.count(this.current) < this.beforeCount + this.pending.count) {
            if (this.waited <= 600) return; // Deliveries get 30s: waiting beats any risky re-buy.
            // Two opposite outcomes after a Yes, told apart by the server.
            if (this.count(this.current) <= this.beforeCount && !this.acknowledged) {
                // Not one item arrived, not even a ghost, and the server never
                // said it sold anything: the order did not land. The reserved
                // money goes back and the same item is ordered again.
                this.spent = this.spent.subtract(this.pendingReservation);
                if (this.spent.signum() < 0) this.spent = BigDecimal.ZERO;
                Item item = this.current;
                this.pending = null;purchaseSent=false;explicitlySold=false;pendingReservation=BigDecimal.ZERO;highCost.clear();approvalDialog=null;
                if (++this.deliveryRetries > 3) {
                    this.deliveryRetries = 0;
                    this.unsupplied.add(item);
                    report.accept("Ordered " + Registries.ITEM.getId(item) + " four times and nothing ever arrived; carrying on and re-checking on the next restock.");
                    this.nextItem();
                    return;
                }
                report.accept("Nothing arrived from that purchase; refreshing and ordering " + Registries.ITEM.getId(item) + " again (attempt " + (this.deliveryRetries + 1) + " of 4).");
                this.retrySearch();
                return;
            }
            // Some of it arrived, or the server confirmed the sale: this stock
            // is paid for. Book it as owed so nothing — not a later layer, not
            // a restock round — buys it a second time. The debt clears itself
            // once the units land in the inventory.
            Owed record = owed.computeIfAbsent(this.current, key -> new Owed());
            if (record.amount == 0) record.baseline = this.count(this.current);
            record.amount += this.pending.count;
            report.accept("Bought " + this.pending.count + " x " + Registries.ITEM.getId(this.current)
                    + " but it has not reached your inventory; it will not be bought again — collect it or wait for the delivery.");
            this.pending = null;purchaseSent=false;explicitlySold=false;pendingReservation=BigDecimal.ZERO;highCost.clear();approvalDialog=null;
            this.nextItem();
            return;
        }
        this.deliveryRetries = 0;
        int received=this.count(this.current)-this.beforeCount;
        org.slf4j.LoggerFactory.getLogger("Auto Builder Materials").info("{} inventoryBefore={} inventoryAfter={} received={} listingCount={} snapshot=fresh deliveryVerified=true",
            Registries.ITEM.getId(current),beforeCount,beforeCount+received,received,pending.count);
        finishedUnits+=Math.min(quantity,pending.count);
        this.quantity -= this.pending.count;
        this.pending = null;purchaseSent=false;explicitlySold=false;pendingReservation=BigDecimal.ZERO;replacements=0;
        if (this.quantity <= 0) {
            this.nextItem();
        } else {
            this.transition(State.OPEN, this.pacing);
        }
    }

    /** Goes straight back to the listings for the item in hand without repeating a purchase. */
    private void retrySearch() {
        this.closeAuction();
        this.signature = "";
        this.stable = 0;
        this.priorScreen = null;
        transition(State.OPEN, 0);
    }

    private void refreshUnavailable(){
        boolean delivered=pending!=null&&count(current)>=beforeCount+pending.count;
        if(delivered){explicitlySold=false;delivery();return;}
        if(purchaseSent&&!explicitlySold)
            report.accept("Purchase outcome uncertain; resuming and re-ordering only if the stock is still missing.");
        if(++replacements%8==0)report.accept("Listings keep disappearing; still retrying with the next offers.");
        if(pending!=null)unavailable.add(pending.fingerprint);
        if(purchaseSent)spent=spent.subtract(pendingReservation);
        if(mc.currentScreen instanceof DialogScreen||mc.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen)mc.setScreen(null);
        pending=null;highCost.clear();approvalDialog=null;purchaseSent=false;explicitlySold=false;pendingReservation=BigDecimal.ZERO;
        report.accept("Listing unavailable. Refreshing and selecting the next cheapest available offer.");
        transition(State.OPEN,pacing);
    }

    private void nextItem() {
        unavailable.clear();replacements=0;
        acknowledged=false;deliveryRetries=0;searchQueries=java.util.List.of();searchQueryIndex=0;foundExactForCurrent=false;
        this.current = null;
        this.transition(State.OPEN, this.pacing);
    }

    private void transition(State next, int wait) {
        this.state = next;
        this.delay = wait;
        this.waited = 0;
    }

    private void closeAuction() {
        HandledScreen screen;
        Screen screen2 = this.mc.currentScreen;
        if (screen2 instanceof HandledScreen && this.auction(screen = (HandledScreen)screen2)) {
            this.mc.player.closeHandledScreen();
        }
    }

    public int count(Item item) {
        return com.zenya.utils.schematic.addon.MaterialRequirementService.snapshot().count(item);
    }

    public int capacity(Item item) {
        int total = 0;
        for (int i = 0; i < 36; ++i) {
            ItemStack stack = this.mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) {
                total += item.getDefaultStack().getMaxCount();
                continue;
            }
            if (!stack.isOf(item) || !stack.getComponents().equals((Object)item.getDefaultStack().getComponents())) continue;
            total += Math.max(0, stack.getMaxCount() - stack.getCount());
        }
        return total;
    }

    /** Cost per unit that is useful to the current requirement. */
    public static BigDecimal usefulUnitCost(Listing listing,int required){
        int useful=Math.max(1,Math.min(Math.max(1,required),listing.count));
        return listing.price.upperBound().divide(BigDecimal.valueOf(useful),12,RoundingMode.HALF_UP);
    }

    /**
     * Best-value auction order. It accounts for both quantity and unavoidable
     * excess, then uses total price and listing size only as deterministic
     * tie-breakers. A stack wins only when it lowers the cost of the units
     * actually needed; a one-item requirement still prefers a cheaper single.
     */
    public static java.util.Comparator<Listing> bestValueOrder(int required){
        int need=Math.max(1,required);
        return java.util.Comparator
                .comparing((Listing listing)->usefulUnitCost(listing,need))
                .thenComparingInt(listing->Math.max(0,listing.count-need))
                .thenComparing(listing->listing.price.upperBound())
                .thenComparing(java.util.Comparator.comparingInt(Listing::count).reversed());
    }

    public static enum State {
        IDLE,
        OPEN,
        WAIT_PAGE,
        DIALOG,
        DELIVERY,
        DONE,
        FAILED,
        WAIT_APPROVAL;

    }

    public record Listing(int slot, Item item, int count, AuctionPrice price, String fingerprint) {
    }
}

