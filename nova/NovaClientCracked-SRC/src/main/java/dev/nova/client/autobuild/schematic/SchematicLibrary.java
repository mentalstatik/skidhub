package dev.nova.client.autobuild.schematic;

import dev.nova.client.autobuild.MaterialTotals;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import dev.nova.client.autobuild.schematic.SchematicReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;

public class SchematicLibrary {
    public final Path C;
    public final List<Path> B;
    public int A;
    public MaterialPalette D;
    public String E;

    public SchematicLibrary(String string) {
        ArrayList<Path> arrayList = new ArrayList<Path>();
        this.B = arrayList;
        this.A = 0;
        this.C = FabricLoader.getInstance().getGameDir().resolve(string).normalize();
    }

    public void B() {
        int n;
        Path path2 = this.A >= 0 && this.A < this.B.size() ? this.B.get(this.A) : null;
        try {
            Path path3 = Files.createDirectories(this.C, new FileAttribute[0]);
        }
        catch (IOException iOException) {
            this.E = "Could not create schematics folder: " + iOException.getMessage();
        }
        this.B.clear();
        LinkedHashSet<Path> linkedHashSet = new LinkedHashSet<Path>();
        Path path4 = FabricLoader.getInstance().getGameDir().resolve("schematics").normalize();
        this.A(this.C, linkedHashSet);
        if (!path4.equals(this.C)) {
            this.A(path4, linkedHashSet);
        }
        boolean bl = this.B.addAll(linkedHashSet);
        this.B.sort(Comparator.comparing(path -> path.getFileName().toString().toLowerCase(Locale.ROOT)));
        if (path2 != null && (n = this.B.indexOf(path2)) >= 0) {
            this.A = n;
        }
        if (this.A >= this.B.size()) {
            this.A = Math.max(0, this.B.size() - 1);
        }
        if (this.A < 0) {
            this.A = 0;
        }
        if (this.B.isEmpty()) {
            this.D = null;
            String object = this.E == null ? "No schematics found in " + String.valueOf(this.C) : this.E;
            this.E = object;
        } else {
            this.A(this.A);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Path directory, LinkedHashSet<Path> schematics) {
        if (directory == null || !Files.isDirectory(directory)) return;
        try (Stream<Path> paths = Files.list(directory)) {
            paths.filter(Files::isRegularFile).filter(path -> {
                String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
                return name.endsWith(".schem") || name.endsWith(".schematic") || name.endsWith(".litematic");
            }).map(Path::normalize).forEach(schematics::add);
        } catch (IOException exception) {
            this.E = "Could not list " + directory + ": " + exception.getMessage();
        }
    }

    public void A(int n) {
        if (this.B.isEmpty()) {
            this.D = null;
            return;
        }
        this.A = Math.max(0, Math.min(this.B.size() - 1, n));
        this.D(this.B.get(this.A));
    }

    private void D(Path path) {
        try {
            MaterialPalette materialPalette = SchematicReader.A(path).A();
            if (materialPalette.H > 0) {
                String string = materialPalette.H == 1 ? "" : "s";
                MaterialTotals.A("Removed " + materialPalette.H + " uniform bottom layer" + string + " (floor) from " + materialPalette.B + ".");
            }
            materialPalette.L();
            this.D = materialPalette;
            this.E = null;
        }
        catch (Throwable throwable) {
            this.D = null;
            String string = throwable.getMessage();
            if (string == null || string.isBlank()) {
                string = throwable.getClass().getSimpleName();
            }
            this.E = "Failed to load " + String.valueOf(path.getFileName()) + ": " + string;
        }
    }

    public void C() {
        if (this.B.isEmpty()) {
            return;
        }
        int n = this.A <= 0 ? this.B.size() - 1 : this.A - 1;
        this.A(n);
    }

    public void D() {
        if (this.B.isEmpty()) {
            return;
        }
        int n = this.A >= this.B.size() - 1 ? 0 : this.A + 1;
        this.A(n);
    }

    public boolean E() {
        return this.D != null;
    }

    public String A() {
        if (this.D != null) {
            return this.D.B + " - " + this.D.B();
        }
        String string = this.E != null ? this.E : "No schematic selected";
        return string;
    }
}

