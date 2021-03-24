package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Type;
import n0.a.a.a.u0.a.i;
import n0.a.a.a.u0.d.a.d0.u;
import n0.a.a.a.u0.j.v.c;

public final class c0 extends d0 implements u {
    public final Class<?> a;

    public c0(Class<?> cls) {
        this.a = cls;
    }

    @Override // n0.a.a.a.u0.b.d1.b.d0
    public Type S() {
        return this.a;
    }

    @Override // n0.a.a.a.u0.d.a.d0.u
    public i b() {
        if (n0.z.c.i.a(this.a, Void.TYPE)) {
            return null;
        }
        c j = c.j(this.a.getName());
        n0.z.c.i.b(j, "JvmPrimitiveType.get(reflectType.name)");
        return j.n();
    }
}
