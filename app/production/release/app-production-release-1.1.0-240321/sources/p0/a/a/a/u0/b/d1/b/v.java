package p0.a.a.a.u0.b.d1.b;

import p0.a.a.a.u0.d.a.d0.m;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.f.d;
import p0.z.c.i;

public final class v extends d implements m {
    public final Enum<?> b;

    public v(d dVar, Enum<?> r2) {
        super(dVar);
        this.b = r2;
    }

    @Override // p0.a.a.a.u0.d.a.d0.m
    public d a() {
        return d.n(this.b.name());
    }

    @Override // p0.a.a.a.u0.d.a.d0.m
    public a e() {
        Class<?> cls = this.b.getClass();
        if (!cls.isEnum()) {
            cls = cls.getEnclosingClass();
        }
        i.b(cls, "enumClass");
        return b.b(cls);
    }
}
