package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import o0.k.a.a;
import p0.a.a.a.u0.d.a.d0.v;
import p0.a.a.a.u0.d.a.d0.z;
import p0.z.c.i;

public final class g0 extends d0 implements z {
    public final WildcardType a;

    public g0(WildcardType wildcardType) {
        this.a = wildcardType;
    }

    @Override // p0.a.a.a.u0.d.a.d0.z
    public boolean H() {
        Type[] upperBounds = this.a.getUpperBounds();
        i.b(upperBounds, "reflectType.upperBounds");
        return !i.a((Type) a.m0(upperBounds), Object.class);
    }

    @Override // p0.a.a.a.u0.b.d1.b.d0
    public Type S() {
        return this.a;
    }

    @Override // p0.a.a.a.u0.d.a.d0.z
    public v q() {
        v hVar;
        c0 c0Var;
        Type[] upperBounds = this.a.getUpperBounds();
        Type[] lowerBounds = this.a.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            StringBuilder s = o0.b.a.a.a.s("Wildcard types with many bounds are not yet supported: ");
            s.append(this.a);
            throw new UnsupportedOperationException(s.toString());
        }
        if (lowerBounds.length == 1) {
            i.b(lowerBounds, "lowerBounds");
            Object L2 = a.L2(lowerBounds);
            i.b(L2, "lowerBounds.single()");
            Type type = (Type) L2;
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    c0Var = new c0(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                hVar = new h(type);
                return hVar;
            }
            hVar = type instanceof WildcardType ? new g0((WildcardType) type) : new s(type);
            return hVar;
        } else if (upperBounds.length != 1) {
            return null;
        } else {
            i.b(upperBounds, "upperBounds");
            Type type2 = (Type) a.L2(upperBounds);
            if (!(!i.a(type2, Object.class))) {
                return null;
            }
            i.b(type2, "ub");
            boolean z2 = type2 instanceof Class;
            if (z2) {
                Class cls2 = (Class) type2;
                if (cls2.isPrimitive()) {
                    c0Var = new c0(cls2);
                }
            }
            if ((type2 instanceof GenericArrayType) || (z2 && ((Class) type2).isArray())) {
                hVar = new h(type2);
                return hVar;
            }
            hVar = type2 instanceof WildcardType ? new g0((WildcardType) type2) : new s(type2);
            return hVar;
        }
        return c0Var;
    }
}
