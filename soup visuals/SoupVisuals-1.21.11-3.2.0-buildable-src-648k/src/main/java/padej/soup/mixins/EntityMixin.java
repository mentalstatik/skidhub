package padej.soup.mixins;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import padej.protect.ProtIgnore;
import padej.soup.api.accessor.IEntity;
import padej.soup.implement.features.modules.visuals.Trails;
// Sourced by 648k.exe

@ProtIgnore
@Mixin(Entity.class)
public class EntityMixin implements IEntity {
    @Unique
    private final List<Trails.Trail> trails = new ArrayList<>();

    @Override
    public List<Trails.Trail> getTrails() {
        return this.trails;
    }
}

