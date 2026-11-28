package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

/** Self-contained vanilla-input PvP controller. */
public final class AutoSwordBot extends Module {
    private static final String OWNER = "auto-pvp-bot";
    private final ModeSetting profile = new ModeSetting("Mode", "Sword", "Sword", "UHC", "Axe", "Classic");
    private final ModeSetting style = new ModeSetting("Style", "Middle", "Legit", "Middle", "Blatant");
    private final Setting<Double> detectionRange = new Setting<>("Detection Range", 112.0, 8.0, 192.0);
    private final Setting<Double> fightDistance = new Setting<>("Fight Distance", 2.65, 2.1, 3.5);
    private final Setting<Float> turnSpeed = new Setting<>("Turn Speed", 360.0f, 45.0f, 900.0f);
    private final Setting<Boolean> visibleOnly = new Setting<>("Visible Only", true);
    private final Setting<Boolean> smartCrits = new Setting<>("Smart Crits", true);
    private final Setting<Boolean> defensiveShield = new Setting<>("Defensive Shield", true);
    private PlayerEntity target;
    private Vec3d lastTargetPos, targetVelocity = Vec3d.ZERO, targetAcceleration = Vec3d.ZERO;
    private long lastFrameNanos;
    private float yawVelocity, pitchVelocity;
    private int orbitSide = 1, nextOrbitFlipAge, lastAttackAge = -20, pendingAttackAge = -20;
    private int previousWeaponSlot = -1, temporaryAxeSlot = -1, restoreSlotAge = -1;
    private int lastSelfHurtTime, lastTargetHurtTime, retreatTicks, nextSpinAge;
    private int dodgeTicks, knockbackRecoveryTicks, critOpportunityAge = -100;
    private boolean targetWasSwinging;
    private float spinDegreesRemaining;

    public AutoSwordBot() {
        super("Auto PvP Bot", Category.COMBAT);
        setDescription("Self-contained predictive PvP using Minecraft keyboard and mouse input.");
        addSetting(profile); addSetting(style); addSetting(detectionRange); addSetting(fightDistance); addSetting(turnSpeed);
        addSetting(visibleOnly); addSetting(smartCrits); addSetting(defensiveShield);
    }

    @Override public void onEnable() { reset(); }
    @Override public void onDisable() { release(); reset(); }
    @Override public void onWorldChange() { release(); reset(); }

    @Override public void onTick() {
        if (!active()) { release(); target = null; return; }
        PlayerEntity next = findTarget();
        if (next != target) {
            target = next; lastTargetPos = null; targetVelocity = targetAcceleration = Vec3d.ZERO;
            yawVelocity = pitchVelocity = 0; orbitSide = chooseOrbitSide(next);
            targetWasSwinging = false; dodgeTicks = knockbackRecoveryTicks = 0;
            critOpportunityAge = mc.player.age + 8;
        }
        if (target == null) { release(); return; }
        updatePrediction(); updateDamageResponse(); handleRestoreSlot(); driveMovement(); driveCombat();
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (!active() || target == null || !validTarget(target)) return;
        long now = System.nanoTime();
        double dt = lastFrameNanos == 0 ? 1.0 / 120.0 : MathHelper.clamp((now-lastFrameNanos)/1_000_000_000.0,.0001,.05);
        lastFrameNanos = now; faceTarget(dt, tickDelta, now);
    }

    private boolean active() {
        return mc.player != null && mc.world != null && mc.interactionManager != null && mc.currentScreen == null
                && !mc.isPaused() && mc.player.isAlive() && !mc.player.isSpectator() && !mc.interactionManager.isBreakingBlock();
    }

    private PlayerEntity findTarget() {
        double range = detectionRange.getValue(); Box box = mc.player.getBoundingBox().expand(range);
        return mc.world.getEntitiesByClass(PlayerEntity.class, box, this::validTarget).stream()
                .min((a,b)->Double.compare(targetScore(a),targetScore(b))).orElse(null);
    }

    private boolean validTarget(PlayerEntity p) {
        if (p==null||p==mc.player||!p.isAlive()||p.isRemoved()||p.isSpectator()) return false;
        if (mc.player.squaredDistanceTo(p)>detectionRange.getValue()*detectionRange.getValue()) return false;
        return !visibleOnly.getValue()||mc.player.canSee(p);
    }

    private double targetScore(PlayerEntity p) {
        Vec3d d=p.getEyePos().subtract(mc.player.getEyePos());
        float yaw=(float)Math.toDegrees(Math.atan2(d.z,d.x))-90f;
        double distance=mc.player.squaredDistanceTo(p), angle=Math.abs(MathHelper.wrapDegrees(yaw-mc.player.getYaw()));
        return distance+angle*angle*.02+(p==target?-Math.min(36,distance*.18+8):0)+(mc.player.canSee(p)?0:80);
    }

    private void updatePrediction() {
        Vec3d now=target.getEntityPos();
        if(lastTargetPos!=null){Vec3d measured=now.subtract(lastTargetPos);if(measured.lengthSquared()<16){
            Vec3d previous=targetVelocity;
            targetVelocity=targetVelocity.multiply(.45).add(measured.multiply(.55));
            targetAcceleration=targetAcceleration.multiply(.58).add(targetVelocity.subtract(previous).multiply(.42));
        }}
        lastTargetPos=now;
    }

    private void faceTarget(double dt,float tickDelta,long now) {
        double lead=style.is("Legit")?.35:style.is("Middle")?.65:.78;
        Vec3d base=target.getLerpedPos(tickDelta).add(targetVelocity.multiply(lead))
                .add(targetAcceleration.multiply(lead*lead*.55));
        Box moved=target.getBoundingBox().offset(base.subtract(target.getEntityPos()));
        Vec3d aim=new Vec3d((moved.minX+moved.maxX)*.5,moved.minY+target.getHeight()*(mc.player.distanceTo(target)<3.3?.64:.72),(moved.minZ+moved.maxZ)*.5);
        double noise=style.is("Legit")?.009:style.is("Middle")?.0025:0;
        aim=aim.add(Math.sin(now/1e9*2.1)*noise,Math.sin(now/1e9*1.7)*noise,0);
        Vec3d delta=aim.subtract(mc.player.getEyePos());
        float desiredYaw=(float)Math.toDegrees(Math.atan2(delta.z,delta.x))-90f;
        float desiredPitch=(float)-Math.toDegrees(Math.atan2(delta.y,Math.hypot(delta.x,delta.z)));
        if (spinDegreesRemaining > 0 && style.is("Blatant")) {
            float step = Math.min(spinDegreesRemaining, (float) (dt * 1320.0));
            spinDegreesRemaining -= step;
            // Spin through vanilla's mouse-look path while gently retaining the
            // target's height. World-space movement remains aimed at the flank.
            float pitchCorrection = MathHelper.clamp(desiredPitch - mc.player.getPitch(), -5.5f, 5.5f);
            mc.player.changeLookDirection((step * orbitSide) / .15, pitchCorrection / .15);
            yawVelocity = 0;
            return;
        }
        float yd=MathHelper.wrapDegrees(desiredYaw-mc.player.getYaw()),pd=desiredPitch-mc.player.getPitch();
        float response=style.is("Legit")?7:style.is("Middle")?13:18;
        float cap=turnSpeed.getValue()*(style.is("Legit")?.65f:style.is("Middle")?1.15f:1.45f);
        float blend=(float)(1-Math.exp(-dt*response));
        yawVelocity+=(MathHelper.clamp(yd*response,-cap,cap)-yawVelocity)*blend;
        pitchVelocity+=(MathHelper.clamp(pd*response,-cap*.8f,cap*.8f)-pitchVelocity)*blend;
        float ys=Math.copySign(Math.min(Math.abs(yd),Math.abs(yawVelocity*(float)dt)),yd);
        float ps=Math.copySign(Math.min(Math.abs(pd),Math.abs(pitchVelocity*(float)dt)),pd);
        mc.player.changeLookDirection(ys/.15,ps/.15);
    }

    private void driveMovement() {
        PvpInputManager.release(OWNER);
        double distance=mc.player.distanceTo(target);
        double prediction=style.is("Blatant")?1.15:.7;
        Vec3d predicted=target.getEntityPos().add(targetVelocity.multiply(prediction))
                .add(targetAcceleration.multiply(prediction*prediction*.6));
        Vec3d radial=mc.player.getEntityPos().subtract(predicted).multiply(1,0,1);
        radial=radial.lengthSquared()<1e-5?horizontalForward(target.getYaw()).multiply(-1):radial.normalize();
        if(mc.player.age>=nextOrbitFlipAge){orbitSide=bestOrbitSide(radial);nextOrbitFlipAge=mc.player.age+(style.is("Blatant")?8:style.is("Middle")?24:40);}
        Vec3d tangent=new Vec3d(-radial.z,0,radial.x).multiply(orbitSide);
        double seen=horizontalForward(target.getYaw()).dotProduct(radial);
        if(target.handSwinging&&distance<4&&target.hurtTime==0){orbitSide=bestOrbitSide(radial);tangent=new Vec3d(-radial.z,0,radial.x).multiply(orbitSide);}
        double preferred=switch(profile.getValue()){
            case "UHC" -> Math.max(2.95,fightDistance.getValue());
            case "Axe" -> Math.max(2.72,fightDistance.getValue());
            case "Classic" -> Math.min(2.52,fightDistance.getValue());
            default -> style.is("Blatant")?Math.min(2.38,fightDistance.getValue()):fightDistance.getValue();
        };
        float healthEdge=(mc.player.getHealth()+mc.player.getAbsorptionAmount())
                -(target.getHealth()+target.getAbsorptionAmount());
        if(healthEdge < -4) preferred+=.18;
        double correction=MathHelper.clamp(distance-preferred,-1.1,1.6);
        double orbit=distance<5?(style.is("Blatant")?1.7:style.is("Middle")?1.15:.65):.25;
        if(profile.is("UHC"))orbit*=.72;else if(profile.is("Axe"))orbit*=.84;else if(profile.is("Classic"))orbit*=1.12;
        if(seen>.25)orbit*=1.35;if(seen<-.35)orbit*=.55;
        Vec3d wanted=radial.multiply(-correction).add(tangent.multiply(orbit));
        if (style.is("Blatant") && distance < 5.2) {
            // Commit to the opponent's rear rather than endlessly circling at
            // their side. Prediction keeps this destination moving with them.
            Vec3d blindSpot=predicted.subtract(horizontalForward(target.getYaw()).multiply(preferred));
            Vec3d rearCourse=blindSpot.subtract(mc.player.getEntityPos()).multiply(1,0,1);
            double rearWeight=seen>.15?1.55:seen>-.35?1.05:.55;
            wanted=rearCourse.multiply(rearWeight).add(tangent.multiply(seen>-.2?.75:.28));
        }
        if(retreatTicks>0){wanted=radial.multiply(1.4).add(tangent.multiply(1.9));retreatTicks--;}
        if(dodgeTicks>0){
            // Cross the attack ray immediately after the remote swing begins.
            // A small outward component prevents body-blocking at point blank.
            wanted=tangent.multiply(2.65).add(radial.multiply(distance<2.15?1.15:.15));
            dodgeTicks--;
        }
        if(knockbackRecoveryTicks>0){
            // Vanilla-input knockback recovery: sprint back into range while
            // keeping a sideways component so the next swing is not lined up.
            Vec3d chase=predicted.subtract(mc.player.getEntityPos()).multiply(1,0,1);
            wanted=chase.multiply(2.25).add(tangent.multiply(.65));
            knockbackRecoveryTicks--;
        }
        if(distance>4.2)wanted=predicted.subtract(mc.player.getEntityPos()).multiply(1,0,1);
        moveDirection(wanted);
        boolean crit=isCritWindow()||approachingCritWindow();
        if((distance>2.25||knockbackRecoveryTicks>0)&&!crit)PvpInputManager.holdKey(OWNER,mc.options.sprintKey);
        if(smartCrits.getValue()&&shouldStartCrit(distance))PvpInputManager.tapKey(OWNER,mc.options.jumpKey,1);
        if(crit)PvpInputManager.suppressKey(OWNER,mc.options.sprintKey,2);
    }

    private void moveDirection(Vec3d wanted) {
        wanted=wanted.multiply(1,0,1);if(wanted.lengthSquared()<.015)return;wanted=wanted.normalize();
        if(!safeDirection(wanted)&&mc.player.isOnGround())wanted=wanted.multiply(-1);
        Vec3d forward=horizontalForward(mc.player.getYaw()),right=new Vec3d(-forward.z,0,forward.x);
        double f=wanted.dotProduct(forward),r=wanted.dotProduct(right),threshold=style.is("Legit")?.30:.12;
        if(f>threshold)PvpInputManager.holdKey(OWNER,mc.options.forwardKey);else if(f<-threshold)PvpInputManager.holdKey(OWNER,mc.options.backKey);
        if(r>threshold)PvpInputManager.holdKey(OWNER,mc.options.rightKey);else if(r<-threshold)PvpInputManager.holdKey(OWNER,mc.options.leftKey);
    }

    private boolean safeDirection(Vec3d direction) {
        Vec3d next=mc.player.getEntityPos().add(direction.multiply(.8));int y=MathHelper.floor(mc.player.getY()-.15);
        for(int down=0;down<=2;down++){BlockPos p=BlockPos.ofFloored(next.x,y-down,next.z);if(!mc.world.getBlockState(p).getCollisionShape(mc.world,p).isEmpty())return true;}
        return false;
    }

    private void driveCombat() {
        double distance=mc.player.distanceTo(target);
        if(spinDegreesRemaining>0)return;
        boolean aimed=mc.crosshairTarget instanceof EntityHitResult hit&&hit.getEntity()==target||mc.targetedEntity==target;
        if(defensiveShield.getValue()&&shouldBlock(distance)){if(hasShield())PvpInputManager.holdMouse(OWNER,PvpInputManager.MouseButton.USE);return;}
        if(!aimed||distance>mc.player.getEntityInteractionRange()+.15)return;
        if(profile.is("Axe")||target.isBlocking()){
            if(!prepareAxe())return;
            float axeCharge=target.isBlocking()?.91f:.96f;
            if(target.timeUntilRegen<=10&&mc.player.getAttackCooldownProgress(.5f)>=axeCharge
                    &&mc.player.age-lastAttackAge>=5)sendAttack();
            return;
        }
        restoreWeapon();
        if(!ensureSword())return;
        float required=profile.is("Classic")?.84f:profile.is("UHC")?.94f
                :style.is("Blatant")?.89f:style.is("Middle")?.91f:.94f;
        if(target.timeUntilRegen>10||mc.player.getAttackCooldownProgress(.5f)<required)return;
        if(pendingAttackAge>=0&&mc.player.age-pendingAttackAge<4)return;
        if(smartCrits.getValue()&&!profile.is("UHC")&&!movementRestrictsCrit()&&!mc.player.isOnGround()&&!isCritWindow())return;
        sendAttack();
    }

    private void sendAttack(){PvpInputManager.tapMouse(OWNER,PvpInputManager.MouseButton.ATTACK,1);PvpInputManager.suppressKey(OWNER,mc.options.sprintKey,1);lastAttackAge=pendingAttackAge=mc.player.age;}
    private boolean shouldBlock(double d){
        float edge=(mc.player.getHealth()+mc.player.getAbsorptionAmount())-(target.getHealth()+target.getAbsorptionAmount());
        float ready=edge < -4?.88f:.72f;
        return d<=3.45&&target.handSwinging&&target.hurtTime==0
                &&mc.player.getAttackCooldownProgress(.5f)<ready&&mc.player.age-lastAttackAge>1;
    }
    private boolean hasShield(){return mc.player.getMainHandStack().getItem() instanceof ShieldItem||mc.player.getOffHandStack().getItem() instanceof ShieldItem;}

    private boolean prepareAxe(){
        if(mc.player.getMainHandStack().getItem() instanceof AxeItem)return true;int axe=findAxe();if(axe<0)return false;
        if(temporaryAxeSlot<0)previousWeaponSlot=mc.player.getInventory().getSelectedSlot();temporaryAxeSlot=axe;
        PvpInputManager.tapHotbarSlot(OWNER,axe);restoreSlotAge=mc.player.age+2;return mc.player.getInventory().getSelectedSlot()==axe;
    }
    private void handleRestoreSlot(){if(temporaryAxeSlot>=0&&mc.player.age>=restoreSlotAge&&!target.isBlocking()&&!profile.is("Axe"))restoreWeapon();}
    private void restoreWeapon(){if(temporaryAxeSlot<0)return;int slot=previousWeaponSlot>=0?previousWeaponSlot:findSword();if(slot>=0)PvpInputManager.tapHotbarSlot(OWNER,slot);temporaryAxeSlot=previousWeaponSlot=restoreSlotAge=-1;}
    private int findAxe(){for(int i=0;i<9;i++)if(mc.player.getInventory().getStack(i).getItem() instanceof AxeItem)return i;return-1;}
    private int findSword(){for(int i=0;i<9;i++)if(mc.player.getInventory().getStack(i).isIn(ItemTags.SWORDS))return i;return-1;}
    private boolean ensureSword(){
        if(mc.player.getMainHandStack().isIn(ItemTags.SWORDS))return true;
        int sword=findSword();if(sword<0)return false;PvpInputManager.tapHotbarSlot(OWNER,sword);
        return mc.player.getInventory().getSelectedSlot()==sword;
    }

    private boolean shouldStartCrit(double d){
        if(profile.is("UHC")||profile.is("Classic")||!mc.player.isOnGround()||d>3.15||d<1.75||movementRestrictsCrit())return false;
        if(profile.is("Axe")&&target.isBlocking())return false;
        if(mc.player.getHealth()+mc.player.getAbsorptionAmount()+4<target.getHealth()+target.getAbsorptionAmount())return false;
        // Jump only inside the short recovery window following the opponent's
        // swing. This denies them an easy airborne target during their ready hit.
        if(mc.player.age<critOpportunityAge||mc.player.age>critOpportunityAge+4)return false;
        if(target.handSwinging||dodgeTicks>0||knockbackRecoveryTicks>2)return false;
        return mc.player.getAttackCooldownProgress(2.5f)>=.98f&&mc.player.age-lastAttackAge>=7;
    }
    private boolean isCritWindow(){return!mc.player.isOnGround()&&mc.player.getVelocity().y<0&&mc.player.fallDistance>0&&!movementRestrictsCrit();}
    private boolean approachingCritWindow(){return!mc.player.isOnGround()&&mc.player.getVelocity().y>=0&&!movementRestrictsCrit();}
    private boolean movementRestrictsCrit(){return mc.player.isClimbing()||mc.player.isTouchingWater()||mc.player.isInLava()||mc.player.hasVehicle()||mc.player.isGliding()||mc.player.getAbilities().flying||mc.player.hasStatusEffect(StatusEffects.BLINDNESS)||mc.player.hasStatusEffect(StatusEffects.LEVITATION)||mc.world.getBlockState(mc.player.getBlockPos()).isOf(Blocks.COBWEB);}

    private void updateDamageResponse(){
        boolean swingStarted=target.handSwinging&&!targetWasSwinging;
        if(swingStarted){
            Vec3d radial=mc.player.getEntityPos().subtract(target.getEntityPos()).multiply(1,0,1);
            if(radial.lengthSquared()>.001)orbitSide=bestOrbitSide(radial.normalize());
            dodgeTicks=style.is("Blatant")?4:3;
            nextOrbitFlipAge=mc.player.age+9;
            // By this time the opponent's attack is spent while our sword is
            // close to charged, making it the safest useful crit window.
            critOpportunityAge=mc.player.age+(style.is("Blatant")?3:4);
        }
        if(mc.player.hurtTime>lastSelfHurtTime){
            knockbackRecoveryTicks=style.is("Blatant")?7:5;retreatTicks=0;
            Vec3d radial=mc.player.getEntityPos().subtract(target.getEntityPos()).multiply(1,0,1);
            if(radial.lengthSquared()>.001)orbitSide=bestOrbitSide(radial.normalize());
            nextOrbitFlipAge=mc.player.age+8;
            critOpportunityAge=mc.player.age+(style.is("Blatant")?3:4);
        }
        if(target.hurtTime>lastTargetHurtTime&&style.is("Blatant")&&mc.player.age>=nextSpinAge){
            Vec3d radial=mc.player.getEntityPos().subtract(target.getEntityPos()).multiply(1,0,1);
            double distance=radial.length();
            if(distance>.001){
                radial=radial.normalize();
                double inTheirView=horizontalForward(target.getYaw()).dotProduct(radial);
                // A spin is useful only when body-blocked in front of them and
                // their hurt immunity gives enough time to finish the escape.
                if(distance<1.85&&inTheirView>.58){
                    orbitSide=bestOrbitSide(radial);spinDegreesRemaining=360f;nextSpinAge=mc.player.age+70;
                }
            }
        }
        targetWasSwinging=target.handSwinging;
        lastSelfHurtTime=mc.player.hurtTime;lastTargetHurtTime=target.hurtTime;
        if(pendingAttackAge>=0&&(target.hurtTime>0||mc.player.age-pendingAttackAge>=7))pendingAttackAge=-1;
    }
    private int bestOrbitSide(Vec3d radial){Vec3d facing=horizontalForward(target.getYaw()),tangent=new Vec3d(-radial.z,0,radial.x);int preferred=facing.dotProduct(radial.add(tangent.multiply(.7)).normalize())<facing.dotProduct(radial.subtract(tangent.multiply(.7)).normalize())?1:-1;return safeDirection(tangent.multiply(preferred))?preferred:-preferred;}
    private int chooseOrbitSide(PlayerEntity p){if(p==null)return 1;Vec3d rel=mc.player.getEntityPos().subtract(p.getEntityPos()).multiply(1,0,1),f=horizontalForward(p.getYaw()),side=new Vec3d(-f.z,0,f.x);return rel.dotProduct(side)>=0?1:-1;}
    private static Vec3d horizontalForward(float yaw){double r=Math.toRadians(yaw);return new Vec3d(-Math.sin(r),0,Math.cos(r));}
    private void release(){PvpInputManager.release(OWNER);if(mc.player!=null)restoreWeapon();}
    private void reset(){target=null;lastTargetPos=null;targetVelocity=targetAcceleration=Vec3d.ZERO;lastFrameNanos=0;yawVelocity=pitchVelocity=0;orbitSide=1;nextOrbitFlipAge=0;lastAttackAge=pendingAttackAge=-20;previousWeaponSlot=temporaryAxeSlot=restoreSlotAge=-1;lastSelfHurtTime=lastTargetHurtTime=retreatTicks=nextSpinAge=0;dodgeTicks=knockbackRecoveryTicks=0;critOpportunityAge=-100;targetWasSwinging=false;spinDegreesRemaining=0;}
}
