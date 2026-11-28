package dev.nova.client.loader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.MappingResolver;

/** Resolves readable Yarn reflection names in both development and packaged Fabric. */
public final class MappedReflection {
    private static final class Member {
      private final String name;
      private final String descriptor;

      private Member(String name, String descriptor) {
         this.name = name;
         this.descriptor = descriptor;
      }

      public String name() { return this.name; }

      public String descriptor() { return this.descriptor; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Member.class) return false;
         Member other = (Member) candidate;
         return java.util.Objects.equals(this.name, other.name)
            && java.util.Objects.equals(this.descriptor, other.descriptor);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.name);
         hash = 31 * hash + java.util.Objects.hashCode(this.descriptor);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Member[");
         text.append("name=").append((Object) this.name);
         text.append(", descriptor=").append((Object) this.descriptor);
         return text.append(']').toString();
      }
}
    private static final Map<String, String> CLASSES = new HashMap<>();
    private static final Map<String, List<Member>> MEMBERS = new HashMap<>();
    private MappedReflection() {}

    static {
        try (var stream = MappedReflection.class.getResourceAsStream("/META-INF/nova/reflection-mappings.tsv.gz")) {
            if (stream == null) throw new IOException("Missing reflection mappings");
            try (var reader = new BufferedReader(new InputStreamReader(new GZIPInputStream(stream), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] columns = line.split("\t");
                    if (columns[0].equals("c")) CLASSES.put(columns[1], columns[2]);
                    else MEMBERS.computeIfAbsent(columns[1] + "\t" + columns[0] + "\t" + columns[2], key -> new ArrayList<>())
                        .add(new Member(columns[3], columns[4]));
                }
            }
        } catch (IOException failure) {
            throw new ExceptionInInitializerError(failure);
        }
    }

    private static MappingResolver resolver() {
        return FabricLoader.getInstance().getMappingResolver();
    }

    public static Class<?> forName(String name) throws ClassNotFoundException {
        return forName(name, true, MappedReflection.class.getClassLoader());
    }

    public static Class<?> forName(String name, boolean initialize, ClassLoader loader) throws ClassNotFoundException {
        String intermediary = CLASSES.get(name);
        String runtime = intermediary == null ? name : resolver().mapClassName("intermediary", intermediary);
        return Class.forName(runtime, initialize, loader);
    }

    private static Set<String> names(Class<?> owner, String name, boolean method) {
        Set<String> result = new LinkedHashSet<>();
        result.add(name);
        if (!owner.getName().startsWith("net.minecraft.")) return result;
        MappingResolver mapping = resolver();
        // Minecraft frequently overrides interface methods in subclasses. The generated
        // mapping table records each member against the type that first declares it, so
        // resolve across the whole hierarchy instead of only the runtime owner.
        Deque<Class<?>> pending = new ArrayDeque<>();
        Set<Class<?>> visited = new HashSet<>();
        pending.add(owner);
        while (!pending.isEmpty()) {
            Class<?> type = pending.removeFirst();
            if (!visited.add(type)) continue;
            if (type.getName().startsWith("net.minecraft.")) {
                String intermediaryOwner = mapping.unmapClassName("intermediary", type.getName());
                List<Member> members = MEMBERS.get(intermediaryOwner + "\t" + (method ? "m" : "f") + "\t" + name);
                if (members != null) {
                    for (Member member : members) {
                        result.add(method
                            ? mapping.mapMethodName("intermediary", intermediaryOwner, member.name(), member.descriptor())
                            : mapping.mapFieldName("intermediary", intermediaryOwner, member.name(), member.descriptor()));
                    }
                }
            }
            Class<?> superclass = type.getSuperclass();
            if (superclass != null) pending.addLast(superclass);
            for (Class<?> implemented : type.getInterfaces()) pending.addLast(implemented);
        }
        return result;
    }

    public static Field getDeclaredField(Class<?> owner, String name) throws NoSuchFieldException {
        for (String candidate : names(owner, name, false)) {
            try { return owner.getDeclaredField(candidate); }
            catch (NoSuchFieldException ignored) {}
        }
        throw new NoSuchFieldException(owner.getName() + "." + name);
    }

    public static Field getField(Class<?> owner, String name) throws NoSuchFieldException {
        for (Class<?> type = owner; type != null; type = type.getSuperclass()) {
            for (String candidate : names(type, name, false)) {
                try { return owner.getField(candidate); }
                catch (NoSuchFieldException ignored) {}
            }
        }
        throw new NoSuchFieldException(owner.getName() + "." + name);
    }

    public static Method getDeclaredMethod(Class<?> owner, String name, Class<?>... parameters) throws NoSuchMethodException {
        for (String candidate : names(owner, name, true)) {
            try { return owner.getDeclaredMethod(candidate, parameters); }
            catch (NoSuchMethodException ignored) {}
        }
        throw new NoSuchMethodException(owner.getName() + "." + name);
    }

    public static Method getMethod(Class<?> owner, String name, Class<?>... parameters) throws NoSuchMethodException {
        for (Method method : owner.getMethods()) {
            if (matchesName(method, name) && java.util.Arrays.equals(method.getParameterTypes(), parameters)) return method;
        }
        throw new NoSuchMethodException(owner.getName() + "." + name);
    }

    public static boolean matchesName(Method method, String readableName) {
        return names(method.getDeclaringClass(), readableName, true).contains(method.getName());
    }
}
