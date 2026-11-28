package dev.celeste.module;

import dev.celeste.module.impl.combat.AnchorFeature;
import dev.celeste.module.impl.combat.AutoCrystalFeature;
import dev.celeste.module.impl.combat.AutoSwordFeature;
import dev.celeste.module.impl.combat.CombatOverlayRenderer;
import dev.celeste.module.impl.combat.DamageRenderFeature;
import dev.celeste.module.impl.combat.MaceAuraFeature;
import dev.celeste.module.impl.combat.MaceSwapFeature;
import dev.celeste.module.impl.combat.ShieldBreakFeature;
import dev.celeste.module.impl.combat.SmashGuideFeature;
import dev.celeste.module.impl.combat.SurroundFeature;
import dev.celeste.module.impl.combat.SwordAuraFeature;
import dev.celeste.module.impl.combat.TriggerFeature;
import dev.celeste.module.impl.combat.WindChargeFeature;
import dev.celeste.module.impl.combat.TBOTFeature;
import dev.celeste.module.impl.movement.ElytraFeature;
import dev.celeste.module.impl.movement.SafeWalkFeature;
import dev.celeste.module.impl.movement.SprintFeature;
import dev.celeste.module.impl.visual.EntityEspFeature;
import dev.celeste.module.impl.visual.FullbrightFeature;
import dev.celeste.module.impl.visual.HoleEspFeature;
import dev.celeste.module.impl.visual.VisualWorldRenderer;
import dev.celeste.module.impl.expansion.ExpansionFeatures;
import dev.celeste.module.impl.visual.expansion.VisualExpansion;
import dev.celeste.module.expansion.inventory.InventoryExpansion;
import dev.celeste.module.expansion.sword.SwordExpansion;
import dev.celeste.module.impl.expansion.SeeRotationsFeature;

/** One explicit registry keeps GUI names and runtime implementations auditable. */
public final class BuiltInFeatures {
    private static boolean registered;

    private BuiltInFeatures() {
    }

    public static synchronized void register(ModuleManager modules) {
        if (registered) {
            return;
        }
        registered = true;

        modules.register(new SwordAuraFeature());
        modules.register(new AutoSwordFeature());
        modules.register(new ShieldBreakFeature());
        modules.register(new TriggerFeature());
        modules.register(new TBOTFeature());
        modules.register(new MaceAuraFeature());
        modules.register(new WindChargeFeature());
        modules.register(new MaceSwapFeature());
        SmashGuideFeature smashGuide = new SmashGuideFeature();
        modules.register(smashGuide);
        modules.register(new AutoCrystalFeature());
        modules.register(new SurroundFeature());
        modules.register(new AnchorFeature());
        DamageRenderFeature damageRender = new DamageRenderFeature();
        modules.register(damageRender);
        CombatOverlayRenderer.initialize(smashGuide, damageRender);
        modules.register(new SprintFeature());
        modules.register(new SafeWalkFeature());
        modules.register(new ElytraFeature());
        modules.register(new FullbrightFeature());
        
        EntityEspFeature entityEsp = new EntityEspFeature();
        HoleEspFeature holeEsp = new HoleEspFeature();
        modules.register(entityEsp);
        modules.register(holeEsp);
        VisualWorldRenderer.initialize(entityEsp, holeEsp);
        modules.register(new SeeRotationsFeature());
        
        ExpansionFeatures.register(modules);
        VisualExpansion.register(modules);
        InventoryExpansion.register(modules);
        SwordExpansion.register(modules);
    }
}
