package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import n0.a.a.a.u0.d.a.d0.n;
import n0.a.a.a.u0.d.a.d0.v;
import n0.z.c.i;

public final class w extends y implements n {
    public final Field a;

    public w(Field field) {
        this.a = field;
    }

    @Override // n0.a.a.a.u0.d.a.d0.n
    public boolean M() {
        return false;
    }

    @Override // n0.a.a.a.u0.d.a.d0.n
    public v b() {
        Type genericType = this.a.getGenericType();
        i.b(genericType, "member.genericType");
        boolean z = genericType instanceof Class;
        if (z) {
            Class cls = (Class) genericType;
            if (cls.isPrimitive()) {
                return new c0(cls);
            }
        }
        return ((genericType instanceof GenericArrayType) || (z && ((Class) genericType).isArray())) ? new h(genericType) : genericType instanceof WildcardType ? new g0((WildcardType) genericType) : new s(genericType);
    }

    @Override // n0.a.a.a.u0.b.d1.b.y
    public Member q() {
        return this.a;
    }

    @Override // n0.a.a.a.u0.d.a.d0.n
    public boolean y() {
        return this.a.isEnumConstant();
    }
}
