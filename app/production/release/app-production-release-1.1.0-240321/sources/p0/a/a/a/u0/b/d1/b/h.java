package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import o0.b.a.a.a;
import p0.a.a.a.u0.d.a.d0.f;
import p0.a.a.a.u0.d.a.d0.v;
import p0.z.c.i;

public final class h extends d0 implements f {
    public final d0 a;
    public final Type b;

    public h(Type type) {
        Type type2;
        String str;
        d0 d0Var;
        this.b = type;
        if (type instanceof GenericArrayType) {
            type2 = ((GenericArrayType) type).getGenericComponentType();
            str = "genericComponentType";
        } else {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    type2 = cls.getComponentType();
                    str = "getComponentType()";
                }
            }
            StringBuilder s = a.s("Not an array type (");
            s.append(type.getClass());
            s.append("): ");
            s.append(type);
            throw new IllegalArgumentException(s.toString());
        }
        i.b(type2, str);
        boolean z = type2 instanceof Class;
        if (z) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                d0Var = new c0(cls2);
                this.a = d0Var;
            }
        }
        d0Var = ((type2 instanceof GenericArrayType) || (z && ((Class) type2).isArray())) ? new h(type2) : type2 instanceof WildcardType ? new g0((WildcardType) type2) : new s(type2);
        this.a = d0Var;
    }

    @Override // p0.a.a.a.u0.b.d1.b.d0
    public Type S() {
        return this.b;
    }

    @Override // p0.a.a.a.u0.d.a.d0.f
    public v t() {
        return this.a;
    }
}
