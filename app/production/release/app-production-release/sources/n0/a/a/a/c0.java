package n0.a.a.a;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import n0.a.a.a.e0;
import n0.g;
import n0.z.b.a;
import n0.z.c.i;
import n0.z.c.j;

public final class c0 extends j implements a<Type> {
    public final /* synthetic */ int g;
    public final /* synthetic */ e0.a h;
    public final /* synthetic */ g i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0(int i2, e0.a aVar, g gVar, n0.a.j jVar) {
        super(0);
        this.g = i2;
        this.h = aVar;
        this.i = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public Type invoke() {
        String str;
        Class cls;
        j0 j0Var = this.h.g.a;
        n0.a.j jVar = e0.d[0];
        Type type = (Type) j0Var.a();
        if (type instanceof Class) {
            Class cls2 = (Class) type;
            cls = cls2.isArray() ? cls2.getComponentType() : Object.class;
            str = "if (javaType.isArray) ja…Type else Any::class.java";
        } else if (type instanceof GenericArrayType) {
            if (this.g == 0) {
                cls = ((GenericArrayType) type).getGenericComponentType();
                str = "javaType.genericComponentType";
            } else {
                StringBuilder s = m0.b.a.a.a.s("Array type has been queried for a non-0th argument: ");
                s.append(this.h.g);
                throw new h0(s.toString());
            }
        } else if (type instanceof ParameterizedType) {
            cls = (Type) ((List) this.i.getValue()).get(this.g);
            if (cls instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) cls;
                Type[] lowerBounds = wildcardType.getLowerBounds();
                i.b(lowerBounds, "argument.lowerBounds");
                Type type2 = (Type) m0.k.a.a.m0(lowerBounds);
                if (type2 != null) {
                    cls = type2;
                } else {
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    i.b(upperBounds, "argument.upperBounds");
                    cls = (Type) m0.k.a.a.l0(upperBounds);
                }
            }
            str = "if (argument !is Wildcar…ument.upperBounds.first()";
        } else {
            StringBuilder s2 = m0.b.a.a.a.s("Non-generic type has been queried for arguments: ");
            s2.append(this.h.g);
            throw new h0(s2.toString());
        }
        i.b(cls, str);
        return cls;
    }
}
