package com.zenya.utils.schematic.addon;

import net.minecraft.block.*;
import net.minecraft.util.math.*;

/** Test real Minecraft class relationships and direction rules without booting a world. */
public final class MachineryPlacementCheck {
    public static void main(String[] args){
        var splitInventory=new java.util.HashMap<String,Integer>();
        for(int count:new int[]{32,20,12})splitInventory.merge("stone",count,Integer::sum);
        require(MaterialRequirementService.missingCounts(java.util.Map.of("stone",64),splitInventory).isEmpty(),"Split stacks sum to a complete requirement");
        require(MaterialRequirementService.missingCounts(java.util.Map.of("comparator",4),java.util.Map.of("comparator",3)).equals(java.util.Map.of("comparator",1)),"Exact missing comparator count");
        require(MaterialRequirementService.missingCounts(java.util.Map.of("stone",2),java.util.Map.of("stone",64)).isEmpty(),"Bundle surplus never creates a shortage");
        require(MaterialRequirementService.missingCounts(java.util.Map.of("stone",4),java.util.Map.of("granite",4)).get("stone")==4,"Distinct item identity is preserved");
        var window=new InventoryVerificationWindow();
        for(int i=0;i<20;i++)require(window.observe(java.util.Map.of("stone",2),false)==InventoryVerificationWindow.Result.WAIT,"Stable shortage cannot verify");
        require(window.observe(java.util.Map.of("stone",4),true)==InventoryVerificationWindow.Result.WAIT,"Fresh delivery must settle");
        for(int i=0;i<3;i++)require(window.observe(java.util.Map.of("stone",4),true)==InventoryVerificationWindow.Result.WAIT,"Wait through settling ticks");
        require(window.observe(java.util.Map.of("stone",4),true)==InventoryVerificationWindow.Result.VERIFIED,"Settled full inventory verifies");
        window.reset();
        for(int i=0;i<99;i++)require(window.observe(java.util.Map.of("stone",3),false)==InventoryVerificationWindow.Result.WAIT,"No premature timeout");
        require(window.observe(java.util.Map.of("stone",3),false)==InventoryVerificationWindow.Result.TIMED_OUT,"Missing delivery is bounded with no purchase loop");

        // Walking input lives in BuilderMovement; placement owns crouch. Check both owners.
        for(Class<?> owner:new Class<?>[]{VanillaSchematicPlacer.class,BuilderMovement.class}) {
            try(var input=owner.getResourceAsStream(owner.getSimpleName()+".class")) {
                var node=new org.objectweb.asm.tree.ClassNode();
                new org.objectweb.asm.ClassReader(input).accept(node,0);
                int holds=0,releases=0,drives=0;
                for(var method:node.methods)for(var insn:method.instructions) {
                    if(insn instanceof org.objectweb.asm.tree.MethodInsnNode call) {
                        require(!(call.owner.equals("net/minecraft/client/option/KeyBinding")&&call.name.equals("setPressed")),"Builder must not bypass input leases");
                        if(call.owner.equals("com/zenya/utils/PvpInputManager")) {
                            if(call.name.equals("holdKey"))holds++;
                            if(call.name.equals("release"))releases++;
                        }
                        if(call.owner.endsWith("/BuilderMovement")&&call.name.equals("drive"))drives++;
                    }
                }
                require(holds>=1&&releases>=1,"Each input owner acquires and releases leases: "+owner.getSimpleName());
                if(owner==BuilderMovement.class)require(drives>=6,"Walking, swimming, jump and edge-sneak all use the leased drive path");
            }catch(java.io.IOException ex){throw new AssertionError(ex);}
        }

        var passes=new DependencyPasses<String>();
        var retry=new BuildRetryController();retry.reset(0);
        for(int cycle=0;cycle<12;cycle++){
            require(passes.pass()==cycle&&passes.eligible("wall sign"),"Deferred task is reconsidered next cycle");
            passes.defer("wall sign");require(!passes.eligible("wall sign")&&passes.eligible("stone"),"One bad task cannot freeze another");
            passes.advance();
            require(retry.scanned(cycle+1,34)==BuildRetryController.Decision.RETRY,"Progress continues beyond four cycles");
        }
        require(retry.scanned(12,34)==BuildRetryController.Decision.RETRY,"First no-progress scan refreshes dependencies");
        require(retry.scanned(12,34)==BuildRetryController.Decision.WAIT_FOR_CHANGE,"Unchanged work waits without falsely finishing");
        retry.reset(12);
        require(retry.scanned(22,34)==BuildRetryController.Decision.RETRY,"Changed support can resume and make more progress");
        require(retry.scanned(34,34)==BuildRetryController.Decision.COMPLETE,"Only all physical positions verified completes");
        retry.reset(5);
        require(retry.scanned(5,34)==BuildRetryController.Decision.RETRY,"User example 5/34 must recheck");
        require(retry.scanned(5,34)==BuildRetryController.Decision.WAIT_FOR_CHANGE,"29 retries remain waiting, never finished");
        passes.reset();require(passes.pass()==0&&passes.eligible("wall sign"),"Explicit restart clears deferrals");
        try {
            var method=net.minecraft.item.BlockItem.class.getDeclaredMethod("getPlacementState",net.minecraft.item.ItemPlacementContext.class);
            require(method.getReturnType()==net.minecraft.block.BlockState.class,"Native item placement invoker matches installed mappings");
        }catch(ReflectiveOperationException ex){throw new AssertionError(ex);}

        require(SchematicPlan.openForPlacement(true,true,false),"Air accepts placement");
        require(SchematicPlan.openForPlacement(false,true,false),"Dry grass is replaceable");
        require(!SchematicPlan.openForPlacement(false,false,false),"Solid terrain must be cleared");
        require(!SchematicPlan.openForPlacement(false,true,true),"Fluids are not silently replaced");
        require(MachineryPlacement.supportsBlockEntity(DropperBlock.class),"Empty dropper is supported through the dispenser hierarchy");
        require(MachineryPlacement.supportsBlockEntity(DispenserBlock.class),"Empty dispenser is supported");
        require(MachineryPlacement.supportsBlockEntity(HopperBlock.class),"Empty hopper is supported");
        require(MachineryPlacement.supportsBlockEntity(ChestBlock.class),"Empty chest is supported");
        require(MachineryPlacement.supportsBlockEntity(TrappedChestBlock.class),"Trapped chest inherits normal joining rules");
        require(MachineryPlacement.supportsBlockEntity(CrafterBlock.class),"Empty crafter is supported");
        for(var facing:Direction.Type.HORIZONTAL){
            var left=ChestJoinRules.partnerDirection(facing,net.minecraft.block.enums.ChestType.LEFT);
            var right=ChestJoinRules.partnerDirection(facing,net.minecraft.block.enums.ChestType.RIGHT);
            require(left==right.getOpposite(),"Double chest halves point back to one another");
            require(left.getAxis()!=facing.getAxis(),"Partner lies beside chest, not behind it");
            var eye=new Vec3d(facing.getOffsetX()*3,8,facing.getOffsetZ()*3);
            require(MachineryPlacement.horizontalFacing(eye,Vec3d.ZERO)==facing,"Chest facing ignores vertical look angle");
        }
        require(ChestJoinRules.pendingType(net.minecraft.block.enums.ChestType.LEFT,net.minecraft.block.enums.ChestType.SINGLE),"First left half may temporarily be single");
        require(ChestJoinRules.pendingType(net.minecraft.block.enums.ChestType.RIGHT,net.minecraft.block.enums.ChestType.SINGLE),"First right half may temporarily be single");
        require(!ChestJoinRules.pendingType(net.minecraft.block.enums.ChestType.LEFT,net.minecraft.block.enums.ChestType.RIGHT),"Wrong joined half must not pass as temporary");
        require(!ChestJoinRules.pendingType(net.minecraft.block.enums.ChestType.SINGLE,net.minecraft.block.enums.ChestType.LEFT),"Unwanted chest joining remains a mismatch");
        for(var orientation:net.minecraft.block.enums.Orientation.values()){
            var front=orientation.getFacing();
            var player=front==Direction.DOWN?orientation.getRotation().getOpposite():front==Direction.UP?orientation.getRotation():Direction.NORTH;
            require(MachineryPlacement.crafterOrientation(front,player)==orientation,"All twelve crafter orientations match native placement");
        }
        require(!MachineryPlacement.supportsBlockEntity(SignBlock.class),"Signs still need text handling");
        require(!MachineryPlacement.supportsBlockEntity(CommandBlock.class),"Command block payloads remain unsupported");
        for(var facing:Direction.values()){
            var eye=new Vec3d(facing.getOffsetX()*3,facing.getOffsetY()*3,facing.getOffsetZ()*3);
            require(MachineryPlacement.dispenserFacing(eye,Vec3d.ZERO)==facing,"Dropper faces toward player: "+facing);
            require(MachineryPlacement.dispenserFacing(eye.negate(),Vec3d.ZERO)!=facing,"Wrong approach is rejected: "+facing);
        }
        require(MachineryPlacement.dispenserFacing(Vec3d.ZERO,Vec3d.ZERO)==null,"Zero-length aim cannot place");
        require(MachineryPlacement.hopperFacing(Direction.UP)==Direction.DOWN,"Floor attachment drains down");
        require(MachineryPlacement.hopperFacing(Direction.DOWN)==Direction.DOWN,"Ceiling attachment drains down");
        require(MachineryPlacement.hopperFacing(Direction.SOUTH)==Direction.NORTH,"Side attachment points toward support");
        require(MachineryPlacement.hopperFacing(Direction.NORTH)==Direction.SOUTH,"Opposite side is distinguished");
        require(PlacementLook.at(Vec3d.ZERO,Vec3d.ZERO)==null,"Zero-length prediction is invalid");
        // Minecraft fromPolar uses its quantized sine table (about 0.0055 degrees per entry).
        for(int yaw=-179;yaw<=179;yaw+=17)for(int pitch=-85;pitch<=85;pitch+=13){
            var ray=Vec3d.fromPolar(pitch,yaw);
            var look=PlacementLook.at(Vec3d.ZERO,ray);
            require(Math.abs(SmoothRotation.wrap(look.yaw()-yaw))<.02,"Predicted yaw matches actual aim");
            require(Math.abs(look.pitch()-pitch)<.02,"Predicted pitch matches actual aim");
            require(look.horizontal()==Direction.fromHorizontalDegrees(yaw),"Horizontal-facing blocks preserve yaw when looking up/down");
            var seen=new java.util.HashSet<Direction>(java.util.List.of(look.directions()));
            require(seen.size()==6,"Placement direction priority includes every face exactly once");
            require(look.directions()[0]==Direction.getFacing(ray),"Dominant look direction agrees with Minecraft");
            for(int i=0;i<3;i++)require(look.directions()[i].getOpposite()==look.directions()[5-i],"Opposite directions have reverse priority");
        }
        require(SchematicSupport.classify("minecraft:bubble_column",false,true,false,false,false).contains("source water"),"Bubble columns are a fluid setup task, never an auction item");
        require(SchematicSupport.classify("minecraft:water",false,true,false,false,false).contains("source water"),"Water is reported explicitly");
        require(SchematicSupport.classify("minecraft:lava",false,true,false,false,false).contains("lava"),"Lava has separate setup instructions");
        require(SchematicSupport.classify("minecraft:stone",true,false,false,false,false).isEmpty(),"Ordinary supported structure blocks remain automatic");
        require(!SchematicSupport.classify("minecraft:oak_stairs",true,true,false,false,false).isEmpty(),"Waterlogged blocks are not silently treated as dry");
        require(SchematicSupport.classify("minecraft:oak_door",true,false,false,true,false).isEmpty(),"Linked blocks stay in the automatic queues");
        require(SchematicSupport.classify("minecraft:smooth_stone_slab",true,false,false,false,true).isEmpty(),"Multi-use placement is retried automatically");
        require(!SchematicSupport.classify("minecraft:wall_torch",false,false,false,false,false).isEmpty(),"Non-BlockItem states never become invalid purchases");
        require(SchematicSupport.classify("minecraft:oak_sign",true,false,true,false,false).isEmpty(),"Stored data never blocks physical placement");
        var sign=SchematicSupport.assess("minecraft:oak_wall_sign",false,true,false,true,true);
        require(sign.type()==SchematicSupport.TaskType.RETRY_REQUIRED && sign.automatic() && !sign.optionalData().isEmpty(),"Sign support and optional text are independent");
        for(String id:new String[]{"barrel","chest","crafter","ender_chest"}){
            var data=SchematicSupport.assess("minecraft:"+id,false,true,false,true,false);
            require(data.type()==SchematicSupport.TaskType.PLACEABLE_WITH_MISSING_OPTIONAL_DATA && data.automatic(),"Empty container physical placement is supported: "+id);
        }
        var manual=SchematicSupport.assess("minecraft:bubble_column",false,false,true,false,false);
        require(manual.type()==SchematicSupport.TaskType.MANUAL_ONLY && !manual.automatic(),"Manual fluid never enters materials");
        var air=SchematicSupport.assess("minecraft:air",true,false,false,false,false);
        require(air.type()==SchematicSupport.TaskType.SKIPPED && !air.automatic(),"Air skipped explicitly");
        for(String id:new String[]{"oak_door","cyan_candle","oak_hanging_sign"})
            require(SchematicSupport.assess("minecraft:"+id,false,true,false,false,true).type()==SchematicSupport.TaskType.RETRY_REQUIRED,"Dependencies are retries, not manual-only: "+id);
        require(java.util.List.of(sign,manual,air).stream().filter(SchematicSupport.Assessment::automatic).count()==1,"Mixed manual and skipped tasks cannot erase an automatic queue");
        System.out.println("Machinery policy: chest joining geometry/transient types, crafter orientations, hundreds of yaw/pitch predictions, dispenser/hopper facings and manual fluid/complex-block classification passed.");
    }
    private static void require(boolean ok,String message){if(!ok)throw new AssertionError(message);}
}
