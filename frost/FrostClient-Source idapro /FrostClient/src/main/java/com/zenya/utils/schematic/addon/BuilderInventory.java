package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.BlockState;
import net.minecraft.screen.slot.SlotActionType;

/** Stable, validated hotbar assignments. Slot changes happen only for a locked placement plan. */
public final class BuilderInventory {
    public enum Result { READY, WAITING, MISSING, TRANSFER_FAILED }
    public record Location(int inventorySlot,int hotbarSlot,int count){public boolean needsTransfer(){return hotbarSlot<0;}}
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final Map<Item,Integer> preferred=new HashMap<>();
    private Item pending;
    private int targetSlot=-1,ticks,stable;
    public Location find(Item item){
        var inv=mc.player.getInventory();int selected=inv.getSelectedSlot();
        if(!inv.getStack(selected).isEmpty()&&inv.getStack(selected).isOf(item))return new Location(selected,selected,inv.getStack(selected).getCount());
        Integer cached=preferred.get(item);
        if(cached!=null){if(!inv.getStack(cached).isEmpty()&&inv.getStack(cached).isOf(item))return new Location(cached,cached,inv.getStack(cached).getCount());preferred.remove(item);}
        for(int i=0;i<36;i++)if(!inv.getStack(i).isEmpty()&&inv.getStack(i).isOf(item)){
            if(i<9)preferred.put(item,i);
            return new Location(i,i<9?i:-1,inv.getStack(i).getCount());
        }
        return null;
    }
    public static int chooseSlot(int selected,List<Boolean> empty,List<Integer> usefulness){
        for(int i=0;i<9;i++)if(empty.get(i))return i;
        int best=-1;
        for(int i=0;i<9;i++)if(i!=selected&&(best<0||usefulness.get(i)<usefulness.get(best)))best=i;
        return best;
    }
    public boolean pending(){return pending!=null;}
    public String detail(){
        if(mc.player==null)return "inventory=no-player";
        var inv=mc.player.getInventory();
        var slots=new StringBuilder();
        for(int i=0;i<9;i++){
            if(i>0)slots.append(',');
            var stack=inv.getStack(i);
            slots.append(i).append(':').append(stack.isEmpty()?"air":stack.getItem().toString()).append('x').append(stack.getCount());
        }
        return "inventory={selected="+inv.getSelectedSlot()+" hand="+mc.player.getMainHandStack()
                +" pending="+pending+" targetSlot="+targetSlot+" ticks="+ticks+" stable="+stable
                +" hotbar=["+slots+"]}";
    }
    public Result prepare(Item item,Map<Item,Integer> readyItems){
        if(pending!=null){
            if(item!=pending)return Result.WAITING;
            ticks++;
            var stack=mc.player.getInventory().getStack(targetSlot);
            stable=!stack.isEmpty()&&stack.isOf(item)?stable+1:0;
            if(stable>=2){preferred.put(item,targetSlot);pending=null;return Result.READY;}
            if(ticks>=40){pending=null;return Result.TRANSFER_FAILED;}
            return Result.WAITING;
        }
        var found=find(item);
        // In a creative test world the inventory is the material source.  Use
        // the normal creative inventory action so the rest of the placer still
        // selects a real hotbar stack and performs an ordinary use-key click.
        // This also keeps creative builds completely out of the auction state
        // machine.
        if(found==null&&mc.player.isCreative()&&mc.interactionManager!=null){
            var empty=new ArrayList<Boolean>();var useful=new ArrayList<Integer>();
            for(int i=0;i<9;i++){var stack=mc.player.getInventory().getStack(i);empty.add(stack.isEmpty());useful.add(readyItems.getOrDefault(stack.getItem(),0));}
            targetSlot=chooseSlot(mc.player.getInventory().getSelectedSlot(),empty,useful);
            if(targetSlot<0)return Result.TRANSFER_FAILED;
            ItemStack supplied=item.getDefaultStack();
            supplied.setCount(supplied.getMaxCount());
            mc.interactionManager.clickCreativeStack(supplied,36+targetSlot);
            // CreativeInventoryScreen mirrors this change locally before the
            // packet round-trip. Our headless test path has no screen doing
            // that bookkeeping, so keep the ordinary player inventory mirror
            // in sync as well. This branch is creative-only and is never used
            // by the auction-backed survival builder.
            mc.player.getInventory().setStack(targetSlot,supplied.copy());
            pending=item;ticks=stable=0;
            return Result.WAITING;
        }
        if(found==null)return Result.MISSING;
        if(!found.needsTransfer())return Result.READY;
        if(mc.currentScreen!=null||mc.player.currentScreenHandler!=mc.player.playerScreenHandler||!mc.player.playerScreenHandler.getCursorStack().isEmpty())return Result.TRANSFER_FAILED;
        var empty=new ArrayList<Boolean>();var useful=new ArrayList<Integer>();
        for(int i=0;i<9;i++){var stack=mc.player.getInventory().getStack(i);empty.add(stack.isEmpty());useful.add(readyItems.getOrDefault(stack.getItem(),0));}
        targetSlot=chooseSlot(mc.player.getInventory().getSelectedSlot(),empty,useful);
        pending=item;ticks=stable=0;
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId,found.inventorySlot(),targetSlot,SlotActionType.SWAP,mc.player);
        return Result.WAITING;
    }
    public boolean select(Item item){
        var found=find(item);
        if(pending!=null||found==null||found.needsTransfer())return false;
        var inv=mc.player.getInventory();
        if(inv.getSelectedSlot()!=found.hotbarSlot())com.zenya.utils.PvpInputManager.tapHotbarSlot("frost-builder-hotbar",found.hotbarSlot());
        return !mc.player.getMainHandStack().isEmpty()&&mc.player.getMainHandStack().isOf(item);
    }
    /** Best real mining tool across the complete 36-slot inventory. Durability
     * and native mining speed are considered; a nearly broken tool is skipped. */
    public Item bestTool(BlockState state){
        if(state==null||mc.player==null)return null;
        Item best=null;double bestScore=1.0;
        for(int slot=0;slot<36;slot++){
            ItemStack stack=mc.player.getInventory().getStack(slot);
            if(stack.isEmpty()||!com.zenya.module.modules.misc.AutoTool.isToolItemStack(stack))continue;
            if(stack.isDamageable()&&stack.getMaxDamage()-stack.getDamage()<=8)continue;
            double speed=stack.getMiningSpeedMultiplier(state);
            if(stack.isSuitableFor(state))speed+=1000.0;
            if(speed>bestScore){bestScore=speed;best=stack.getItem();}
        }
        return best;
    }
    public void cancel(){pending=null;targetSlot=-1;ticks=stable=0;}
}
