package p0.a.a.a.u0.b.d1.b;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import p0.a.a.a.u0.d.a.d0.b;
import p0.a.a.a.u0.d.a.d0.q;
import p0.a.a.a.u0.d.a.d0.v;
import p0.a.a.a.u0.d.a.d0.y;
import p0.a.c;
import p0.z.c.i;

public final class z extends y implements q {
    public final Method a;

    public z(Method method) {
        this.a = method;
    }

    @Override // p0.a.a.a.u0.d.a.d0.x
    public List<e0> A() {
        TypeVariable<Method>[] typeParameters = this.a.getTypeParameters();
        i.b(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new e0(typeVariable));
        }
        return arrayList;
    }

    public b H() {
        Object defaultValue = this.a.getDefaultValue();
        if (defaultValue == null) {
            return null;
        }
        Class<?> cls = defaultValue.getClass();
        List<c<? extends Object>> list = b.a;
        if (cls != null) {
            return Enum.class.isAssignableFrom(cls) ? new v(null, (Enum) defaultValue) : defaultValue instanceof Annotation ? new e(null, (Annotation) defaultValue) : defaultValue instanceof Object[] ? new g(null, (Object[]) defaultValue) : defaultValue instanceof Class ? new r(null, (Class) defaultValue) : new x(null, defaultValue);
        }
        i.f("$this$isEnumClassOrSpecializedEnumEntryClass");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.d0.q
    public boolean J() {
        return H() != null;
    }

    @Override // p0.a.a.a.u0.d.a.d0.q
    public v i() {
        Type genericReturnType = this.a.getGenericReturnType();
        i.b(genericReturnType, "member.genericReturnType");
        boolean z = genericReturnType instanceof Class;
        if (z) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new c0(cls);
            }
        }
        return ((genericReturnType instanceof GenericArrayType) || (z && ((Class) genericReturnType).isArray())) ? new h(genericReturnType) : genericReturnType instanceof WildcardType ? new g0((WildcardType) genericReturnType) : new s(genericReturnType);
    }

    @Override // p0.a.a.a.u0.d.a.d0.q
    public List<y> j() {
        Type[] genericParameterTypes = this.a.getGenericParameterTypes();
        i.b(genericParameterTypes, "member.genericParameterTypes");
        Annotation[][] parameterAnnotations = this.a.getParameterAnnotations();
        i.b(parameterAnnotations, "member.parameterAnnotations");
        return t(genericParameterTypes, parameterAnnotations, this.a.isVarArgs());
    }

    @Override // p0.a.a.a.u0.b.d1.b.y
    public Member q() {
        return this.a;
    }
}
