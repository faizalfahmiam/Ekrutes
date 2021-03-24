package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import n0.a.a.a.u0.d.a.d0.h;
import n0.a.a.a.u0.d.a.d0.v;
import n0.a.a.a.u0.f.d;
import n0.z.c.i;

public final class r extends d implements h {
    public final Class<?> b;

    public r(d dVar, Class<?> cls) {
        super(dVar);
        this.b = cls;
    }

    @Override // n0.a.a.a.u0.d.a.d0.h
    public v f() {
        Class<?> cls = this.b;
        if (cls == null) {
            i.f("type");
            throw null;
        } else if (cls.isPrimitive()) {
            return new c0(cls);
        } else {
            if ((cls instanceof GenericArrayType) || cls.isArray()) {
                return new h(cls);
            }
            return cls instanceof WildcardType ? new g0((WildcardType) cls) : new s(cls);
        }
    }
}
