package com.zenya.utils.schematic.addon;

import com.zenya.utils.PvpInputManager;
import java.security.SecureRandom;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

/**
 * Session-scoped shulker storage for the schematic builder: places one box
 * outside the build, moves plain unneeded block stacks in (deposit) or needed
 * stacks out (withdraw) through vanilla container clicks, then recovers the
 * box. World interaction uses the same PvpInputManager mouse bindings and
 * smooth rotation as placement - never raw protocol calls.
 */
public final class ShulkerBoxStorage {
    private static final String USE_OWNER="frost-storage-use";
    private static final String BREAK_OWNER="frost-storage-break";
    private enum Flow { IDLE, PLACE, OPEN, MOVE, CLOSE, BREAK, WAIT_AIR }
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final SmoothRotation rotation=new SmoothRotation();
    private final SecureRandom random=new SecureRandom();
    private Flow flow=Flow.IDLE;
    private String mode="";
    private String failure;
    private BlockPos box;
    private Vec3d aim;
    private Set<Item> keep=Set.of();
    private Set<Item> wanted=Set.of();
    private SchematicPlan plan;
    private BlockPos origin;
    private int ticks,cooldown,attempts,placeRetries,openRetries;
    private long lastFrame;
    private boolean useSent;

    public boolean idle(){return flow==Flow.IDLE;}
    public boolean active(){return flow!=Flow.IDLE;}
    public String failure(){return failure;}
    public void configure(SchematicPlan plan,BlockPos origin){this.plan=plan;this.origin=origin;}

    /** Any shulker box stack in the inventory: empty, junk-filled or full. */
    public boolean hasBox(){
        if(mc.player==null)return false;
        for(int i=0;i<36;i++)if(isBox(mc.player.getInventory().getStack(i)))return true;
        return false;
    }
    /** True when a carried box already contains one of the wanted items. */
    public boolean carriedBoxHas(Set<Item> items){
        if(mc.player==null)return false;
        for(int i=0;i<36;i++){
            var stack=mc.player.getInventory().getStack(i);
            if(!isBox(stack))continue;
            var container=stack.getComponents().get(DataComponentTypes.CONTAINER);
            if(container==null)continue;
            for(var inner:container.streamNonEmpty().toList())if(items.contains(inner.getItem()))return true;
        }
        return false;
    }
    public void stop(){
        PvpInputManager.release(USE_OWNER);PvpInputManager.release(BREAK_OWNER);
        flow=Flow.IDLE;mode="";failure=null;box=null;aim=null;
        ticks=cooldown=attempts=placeRetries=openRetries=0;useSent=false;rotation.reset();
    }
    /** Frees inventory space: stash plain unneeded blocks in a placed/carried box. */
    public void startDeposit(Set<Item> keepItems){
        stop();mode="deposit";keep=Set.copyOf(keepItems);beginPlace();
    }
    /** Recovers wanted items from a carried/placed box before buying more. */
    public void startWithdraw(Set<Item> wantedItems){
        stop();mode="withdraw";wanted=Set.copyOf(wantedItems);keep=Set.copyOf(wantedItems);
        beginPlace();
    }
    private void beginPlace(){
        box=null;flow=Flow.PLACE;ticks=0;cooldown=0;useSent=false;
    }
    /**
     * Drives the storage flow. Returns true while working; false when idle
     * (check failure()) or when nothing could be started.
     */
    public boolean tick(){
        if(mc.player==null||mc.world==null){stop();return false;}
        switch(flow){
            case IDLE->{
                if(mode.isEmpty())return false;
                if(hasBox()){beginPlace();return true;}
                return false;
            }
            case PLACE->tickPlace();
            case OPEN->tickOpen();
            case MOVE->tickMove();
            case CLOSE->{
                if(mc.player.currentScreenHandler!=mc.player.playerScreenHandler)mc.player.closeHandledScreen();
                flow=Flow.BREAK;cooldown=5;
            }
            case BREAK->tickBreak();
            case WAIT_AIR->{
                PvpInputManager.release(BREAK_OWNER);aim=null;
                if(--cooldown<=0){flow=Flow.IDLE;mode="";}
            }
        }
        return flow!=Flow.IDLE;
    }
    private void tickPlace(){
        if(cooldown>0){cooldown--;return;}
        // A box that was already placed in the world must not fail the flow:
        // it is exactly the box this flow is working with. The carried-box
        // check only applies while no box has been placed yet.
        if(box!=null&&mc.world.getBlockState(box).getBlock() instanceof ShulkerBoxBlock){
            flow=Flow.OPEN;ticks=0;cooldown=10;openRetries=0;return;
        }
        var boxStack=firstBox();
        if(boxStack==null){fail("Storage box left the inventory.");return;}
        if(box==null){
            box=findPosition();
            if(box==null){fail("No supported shulker position near the build; clear a spot beside you.");return;}
            useSent=false;ticks=0;
        }
        var inv=mc.player.getInventory();
        int slot=-1;
        for(int i=0;i<9;i++)if(isBox(inv.getStack(i))){slot=i;break;}
        if(slot<0){
            // Swap the first carried box into an empty or least-useful hotbar slot.
            int source=-1;
            for(int i=9;i<36;i++)if(isBox(inv.getStack(i))){source=i;break;}
            if(source>=0){
                int target=-1;
                for(int i=0;i<9;i++)if(inv.getStack(i).isEmpty()){target=i;break;}
                if(target<0)target=8;
                if(mc.player.currentScreenHandler==mc.player.playerScreenHandler
                    &&mc.player.playerScreenHandler.getCursorStack().isEmpty()){
                    mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId,source,target,SlotActionType.SWAP,mc.player);
                    cooldown=4;return;
                }
            }
            return; // wait for a free swap window
        }
        inv.setSelectedSlot(slot);
        aim=Vec3d.ofBottomCenter(box).add(0,1.05,0);
        if(useSent){
            ticks++;
            if(mc.world.getBlockState(box).getBlock() instanceof ShulkerBoxBlock){
                PvpInputManager.release(USE_OWNER);aim=null;useSent=false;
                flow=Flow.OPEN;ticks=0;cooldown=10;openRetries=0;return;
            }
            if(ticks>100){
                if(++placeRetries>2){fail("Placing the shulker kept failing; move to clearer ground.");return;}
                box=null;useSent=false;return;
            }
            return;
        }
        if(aimError()>8)return; // rotation settles first
        PvpInputManager.tapMouse(USE_OWNER,PvpInputManager.MouseButton.USE);
        useSent=true;ticks=0;
    }
    private void tickOpen(){
        if(cooldown>0){cooldown--;return;}
        if(mc.player.currentScreenHandler instanceof ShulkerBoxScreenHandler){flow=Flow.MOVE;ticks=0;return;}
        aim=Vec3d.ofCenter(box);
        if(useSent){
            ticks++;
            if(ticks>60){
                if(mc.player.currentScreenHandler!=mc.player.playerScreenHandler)mc.player.closeHandledScreen();
                if(++openRetries>2){fail("The placed shulker would not open.");return;}
                useSent=false;cooldown=10;return;
            }
            return;
        }
        if(aimError()>8)return;
        PvpInputManager.tapMouse(USE_OWNER,PvpInputManager.MouseButton.USE);
        useSent=true;ticks=0;
    }
    private void tickMove(){
        if(mc.player.currentScreenHandler==mc.player.playerScreenHandler){flow=Flow.CLOSE;return;}
        if(!(mc.player.currentScreenHandler instanceof ShulkerBoxScreenHandler)){fail("Unexpected screen during storage transfer.");return;}
        // A transfer that stops making progress (inventory full mid-move, a
        // slot that refuses to quick-move) must fail out to the sell/drop
        // fallback instead of clicking the same slot forever.
        ticks++;
        if(ticks>250){fail("Storage transfer stalled; freeing space another way.");return;}
        if(cooldown>0){cooldown--;return;}
        var handler=mc.player.currentScreenHandler;
        boolean deposit=mode.equals("deposit");
        // Box capacity gate for deposits: every container slot occupied.
        if(deposit){
            boolean full=true;
            for(int i=0;i<27;i++)if(handler.getSlot(i).getStack().isEmpty()){full=false;break;}
            if(full){flow=Flow.CLOSE;return;}
        }
        for(int index=deposit?27:0;index<(deposit?63:27);index++){
            var stack=handler.getSlot(index).getStack();
            if(stack.isEmpty())continue;
            boolean eligible=deposit?movable(stack):wanted.contains(stack.getItem());
            if(!eligible)continue;
            mc.interactionManager.clickSlot(handler.syncId,index,0,SlotActionType.QUICK_MOVE,mc.player);
            cooldown=3;return;
        }
        flow=Flow.CLOSE;
    }
    private void tickBreak(){
        if(cooldown>0){cooldown--;return;}
        if(!mc.world.isChunkLoaded(box)){fail("Storage box chunk unloaded before recovery.");return;}
        if(mc.world.getBlockState(box).isAir()||!(mc.world.getBlockState(box).getBlock() instanceof ShulkerBoxBlock)){
            PvpInputManager.release(BREAK_OWNER);aim=null;
            flow=Flow.WAIT_AIR;cooldown=20;return;
        }
        ticks++;
        if(ticks>240){PvpInputManager.release(BREAK_OWNER);fail("Could not recover the storage box in time.");return;}
        aim=Vec3d.ofCenter(box);
        if(aimError()>10)return;
        PvpInputManager.holdMouse(BREAK_OWNER,PvpInputManager.MouseButton.ATTACK);
    }
    /** Rotates the view toward the current storage aim; call from onRender. */
    public void tickRender(){
        if(mc.player==null||aim==null||mc.currentScreen!=null||!mc.isWindowFocused())return;
        var look=PlacementLook.at(mc.player.getEyePos(),aim);
        if(look==null)return;
        double error=aimError();
        var result=rotation.step(mc.player.getYaw(),mc.player.getPitch(),look.yaw(),look.pitch(),
            lastFrame==0?0:(System.nanoTime()-lastFrame)/1.0e9,Math.clamp(90+error*1.4,90,180),10);
        lastFrame=System.nanoTime();
        mc.player.setYaw((float)result[0]);mc.player.setPitch((float)result[1]);
    }
    private double aimError(){
        if(mc.player==null||aim==null)return 180;
        var look=PlacementLook.at(mc.player.getEyePos(),aim);
        if(look==null)return 180;
        return Math.hypot(MathHelper.wrapDegrees(look.yaw()-mc.player.getYaw()),look.pitch()-mc.player.getPitch());
    }
    private ItemStack firstBox(){
        for(int i=0;i<36;i++){var s=mc.player.getInventory().getStack(i);if(isBox(s))return s;}
        return null;
    }
    private static boolean isBox(ItemStack stack){
        return stack.getItem() instanceof BlockItem block&&block.getBlock() instanceof ShulkerBoxBlock;
    }
    /** Only plain, unmodified block stacks the build does not need get stashed. */
    private boolean movable(ItemStack stack){
        Item item=stack.getItem();
        if(!(item instanceof BlockItem block))return false;
        if(block.getBlock() instanceof ShulkerBoxBlock)return false;
        if(keep.contains(item))return false;
        return stack.getComponents().equals(item.getDefaultStack().getComponents());
    }
    /** Air with solid support just outside the build volume, near the player. */
    private BlockPos findPosition(){
        BlockPos feet=mc.player.getBlockPos();
        for(int radius=1;radius<=6;radius++){
            for(int dx=-radius;dx<=radius;dx++)for(int dz=-radius;dz<=radius;dz++){
                if(Math.max(Math.abs(dx),Math.abs(dz))!=radius)continue;
                BlockPos p=feet.add(dx,0,dz);
                if(!mc.world.isChunkLoaded(p))continue;
                if(insideBuild(p))continue;
                if(!mc.world.getBlockState(p).isAir()||!mc.world.getBlockState(p.up()).isAir())continue;
                var below=mc.world.getBlockState(p.down());
                if(!below.isSideSolidFullSquare(mc.world,p.down(),net.minecraft.util.math.Direction.UP))continue;
                if(mc.world.getBlockEntity(p.down())!=null)continue;
                if(below.getBlock()==Blocks.SHULKER_BOX)continue;
                if(new Box(p).intersects(mc.player.getBoundingBox()))continue;
                return p;
            }
        }
        return null;
    }
    private boolean insideBuild(BlockPos pos){
        if(plan==null||origin==null)return false;
        return pos.getX()>=origin.getX()&&pos.getX()<origin.getX()+plan.width
            &&pos.getY()>=origin.getY()&&pos.getY()<origin.getY()+plan.height
            &&pos.getZ()>=origin.getZ()&&pos.getZ()<origin.getZ()+plan.length;
    }
    private void fail(String reason){
        PvpInputManager.release(USE_OWNER);PvpInputManager.release(BREAK_OWNER);
        if(mc.player!=null&&mc.player.currentScreenHandler!=mc.player.playerScreenHandler)mc.player.closeHandledScreen();
        failure=reason;flow=Flow.IDLE;mode="";box=null;aim=null;
    }
}
