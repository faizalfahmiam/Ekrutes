package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Type;
import p0.a.a.a.u0.d.a.d0.v;
import p0.z.c.i;

public abstract class d0 implements v {
    public abstract Type S();

    public boolean equals(Object obj) {
        return (obj instanceof d0) && i.a(S(), ((d0) obj).S());
    }

    public int hashCode() {
        return S().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + S();
    }
}
