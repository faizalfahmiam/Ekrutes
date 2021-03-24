package p0.a.a.a;

import java.lang.ref.WeakReference;

public final class s0 {
    public final WeakReference<ClassLoader> a;
    public final int b;

    public s0(ClassLoader classLoader) {
        this.a = new WeakReference<>(classLoader);
        this.b = System.identityHashCode(classLoader);
    }

    public boolean equals(Object obj) {
        return (obj instanceof s0) && this.a.get() == ((s0) obj).a.get();
    }

    public int hashCode() {
        return this.b;
    }

    public String toString() {
        String classLoader;
        ClassLoader classLoader2 = this.a.get();
        return (classLoader2 == null || (classLoader = classLoader2.toString()) == null) ? "<null>" : classLoader;
    }
}
