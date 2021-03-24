package n0.z.c;

public final class n implements c {
    public final Class<?> a;

    public n(Class<?> cls, String str) {
        if (cls == null) {
            i.f("jClass");
            throw null;
        } else if (str != null) {
            this.a = cls;
        } else {
            i.f("moduleName");
            throw null;
        }
    }

    @Override // n0.z.c.c
    public Class<?> c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof n) && i.a(this.a, ((n) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
