package com.zenya.utils.market;

import com.zenya.utils.schematic.AuctionPrice;
import com.zenya.utils.schematic.BuilderInput;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Reads the public recently-listed auction page without making a purchase. */
public final class RecentAuctionScanner {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final BuilderInput input = new BuilderInput();
    private final Consumer<String> status;
    private int delay, stable, filterClicks, scans, refreshWait;
    private int refreshRevision;
    private String signature = "";
    private String beforeRefresh = "";
    private String searchQuery = "";
    private State state = State.OPEN;
    public enum State { OPEN, WAIT, READY }
    public record Listing(int slot, String key, ItemStack stack, int count, BigDecimal total, String fingerprint) {}

    public RecentAuctionScanner(Consumer<String> status) { this.status = status; }
    public int scans() { return scans; }
    public String searchQuery(){return searchQuery;}
    public void setSearchQuery(String value){
        String next=value==null?"":value.trim();if(next.equalsIgnoreCase(searchQuery))return;
        searchQuery=next;state=State.OPEN;delay=0;stable=filterClicks=refreshWait=0;signature=beforeRefresh="";
    }
    public void reset() { state=State.OPEN;delay=0;stable=filterClicks=scans=refreshWait=0;signature=beforeRefresh=""; }

    public List<Listing> tick() {
        if (mc.player == null || mc.world == null || mc.getNetworkHandler() == null) return List.of();
        if (delay-- > 0) return List.of();
        if (state == State.READY) {
            HandledScreen<?> screen=screen();
            if(screen!=null){
                int refresh=refreshSlot(screen);
                if(refresh>=0){
                    beforeRefresh=fingerprint(screen);
                    refreshRevision=screen.getScreenHandler().getRevision();
                    input.slot(screen,refresh);state=State.WAIT;delay=2;signature="";stable=refreshWait=0;
                    status.accept("Refreshing recent listings");return List.of();
                }
            }
            // Fallback for a server GUI revision where the anvil is absent.
            state=State.OPEN;delay=40;return List.of();
        }
        if (state == State.OPEN) {
            if (mc.currentScreen != null && !(mc.currentScreen instanceof HandledScreen<?> h && auction(h))) return List.of();
            if (mc.currentScreen instanceof HandledScreen<?> h && auction(h)) mc.setScreen(null);
            mc.getNetworkHandler().sendChatCommand(searchQuery.isBlank()?"ah":"ah "+searchQuery); state=State.WAIT; delay=20; signature="";stable=0;
            status.accept(searchQuery.isBlank()?"Opening recently listed auctions":"Studying "+searchQuery); return List.of();
        }
        Screen current=mc.currentScreen;
        if (!(current instanceof HandledScreen<?> screen) || !auction(screen)) return List.of();
        if (!screen.getScreenHandler().getCursorStack().isEmpty()) return List.of();
        if (!recent(screen)) {
            if (++filterClicks > 8) { status.accept("Could not select Recently Listed"); reset(); delay=80; return List.of(); }
            input.slot(screen,47);delay=5;signature="";stable=0;return List.of();
        }
        String next=fingerprint(screen);
        // Wait for the server to replace the listings after the anvil click.
        // If no new listings exist, retry the anvil after a short bounded wait
        // rather than logging the same page or sending extra /ah commands.
        if(!beforeRefresh.isEmpty()&&next.equals(beforeRefresh)&&screen.getScreenHandler().getRevision()==refreshRevision){
            if(++refreshWait<10)return List.of();
            beforeRefresh="";state=State.READY;delay=1;return List.of();
        }
        beforeRefresh="";
        if (!next.equals(signature)) { signature=next;stable=0;return List.of(); }
        if (++stable<2)return List.of();
        ArrayList<Listing> found=new ArrayList<>();
        for(int slot=0;slot<45;slot++){
            ItemStack stack=screen.getScreenHandler().getSlot(slot).getStack();
            if(stack.isEmpty())continue;
            LoreComponent lore=stack.get(DataComponentTypes.LORE);if(lore==null)continue;
            List<String> prices=lore.lines().stream().map(t->t.getString().trim()).filter(s->s.startsWith("$")).toList();
            if(prices.size()!=1)continue;
            try{
                BigDecimal price=AuctionPrice.parse(prices.getFirst()).displayed();
                String key=Registries.ITEM.getId(stack.getItem()).toString();
                String fp=key+'|'+stack.getCount()+'|'+price+'|'+stack.getComponents();
                found.add(new Listing(slot,key,stack.copy(),stack.getCount(),price,fp));
            }catch(IllegalArgumentException ignored){}
        }
        scans++;state=State.READY;filterClicks=stable=0;signature="";
        status.accept("Read "+found.size()+" listings · scan "+scans);
        return List.copyOf(found);
    }

    public HandledScreen<?> screen() { return mc.currentScreen instanceof HandledScreen<?> h && auction(h) ? h : null; }
    private static boolean auction(HandledScreen<?> h){return h.getTitle().getString().matches("Auction \\(Page [1-9][0-9]*\\)")&&h.getScreenHandler().slots.size()==90;}
    private static boolean recent(HandledScreen<?> h){
        ItemStack filter=h.getScreenHandler().getSlot(47).getStack();
        LoreComponent lore=filter.get(DataComponentTypes.LORE);
        return lore!=null&&lore.lines().stream().anyMatch(line->line.getString().equals("▪ Recently Listed")
                &&line.getStyle().getColor()!=null&&line.getStyle().getColor().getRgb()==0xFFFFFF);
    }
    private static int refreshSlot(HandledScreen<?> h){
        for(int i=45;i<Math.min(54,h.getScreenHandler().slots.size());i++){
            ItemStack stack=h.getScreenHandler().getSlot(i).getStack();
            String path=Registries.ITEM.getId(stack.getItem()).getPath();
            String name=stack.getName().getString().toLowerCase(java.util.Locale.ROOT);
            LoreComponent lore=stack.get(DataComponentTypes.LORE);
            boolean refreshText=name.contains("refresh") || lore!=null&&lore.lines().stream()
                    .anyMatch(line->line.getString().toLowerCase(java.util.Locale.ROOT).contains("refresh"));
            if(path.endsWith("anvil")&&refreshText)return i;
        }
        return -1;
    }
    private static String fingerprint(HandledScreen<?> h){
        StringBuilder out=new StringBuilder();
        for(int i=0;i<45;i++){ItemStack s=h.getScreenHandler().getSlot(i).getStack();out.append(s.getItem()).append(':').append(s.getCount()).append(s.getComponents());}
        return out.toString();
    }
}
