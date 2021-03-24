package p0.a.a.a.u0.j.s;

import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.m.d0;
import p0.z.c.i;

public abstract class g<T> {
    public final T a;

    public g(T t) {
        this.a = t;
    }

    public abstract d0 a(w wVar);

    public T b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            T b = b();
            Object obj2 = null;
            if (!(obj instanceof g)) {
                obj = null;
            }
            g gVar = (g) obj;
            if (gVar != null) {
                obj2 = gVar.b();
            }
            return i.a(b, obj2);
        }
    }

    public int hashCode() {
        T b = b();
        if (b != null) {
            return b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
