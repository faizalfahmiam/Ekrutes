package n0.a.a.a.u0.b.d1.b;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import m0.b.a.a.a;
import n0.a.a.a.u0.d.a.d0.k;
import n0.a.a.a.u0.d.a.d0.y;
import n0.v.f;
import n0.v.l;
import n0.z.c.i;

public final class t extends y implements k {
    public final Constructor<?> a;

    public t(Constructor<?> constructor) {
        this.a = constructor;
    }

    @Override // n0.a.a.a.u0.d.a.d0.x
    public List<e0> A() {
        TypeVariable<Constructor<?>>[] typeParameters = this.a.getTypeParameters();
        i.b(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new e0(typeVariable));
        }
        return arrayList;
    }

    @Override // n0.a.a.a.u0.d.a.d0.k
    public List<y> j() {
        Type[] genericParameterTypes = this.a.getGenericParameterTypes();
        i.b(genericParameterTypes, "types");
        if (genericParameterTypes.length == 0) {
            return l.f;
        }
        Class<?> declaringClass = this.a.getDeclaringClass();
        i.b(declaringClass, "klass");
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) f.i(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = this.a.getParameterAnnotations();
        if (parameterAnnotations.length >= genericParameterTypes.length) {
            if (parameterAnnotations.length > genericParameterTypes.length) {
                i.b(parameterAnnotations, "annotations");
                parameterAnnotations = (Annotation[][]) f.i(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
            }
            i.b(genericParameterTypes, "realTypes");
            i.b(parameterAnnotations, "realAnnotations");
            return t(genericParameterTypes, parameterAnnotations, this.a.isVarArgs());
        }
        StringBuilder s = a.s("Illegal generic signature: ");
        s.append(this.a);
        throw new IllegalStateException(s.toString());
    }

    @Override // n0.a.a.a.u0.b.d1.b.y
    public Member q() {
        return this.a;
    }
}
