package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Type;
import p0.a.a.a.u0.a.i;
import p0.a.a.a.u0.d.a.d0.u;
import p0.a.a.a.u0.j.v.c;

public final class c0 extends d0 implements u {
    public final Class<?> a;

    public c0(Class<?> cls) {
        this.a = cls;
    }

    @Override // p0.a.a.a.u0.b.d1.b.d0
    public Type S() {
        return this.a;
    }

    @Override // p0.a.a.a.u0.d.a.d0.u
    public i b() {
        if (p0.z.c.i.a(this.a, Void.TYPE)) {
            return null;
        }
        c j = c.j(this.a.getName());
        p0.z.c.i.b(j, "JvmPrimitiveType.get(reflectType.name)");
        return j.n();
    }
}
