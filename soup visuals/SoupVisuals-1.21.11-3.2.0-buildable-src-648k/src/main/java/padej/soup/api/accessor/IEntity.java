package padej.soup.api.accessor;

import java.util.List;
import padej.soup.implement.features.modules.visuals.Trails;
// Sourced by 648k.exe

@FunctionalInterface
public interface IEntity {
    List<Trails.Trail> getTrails();
}

