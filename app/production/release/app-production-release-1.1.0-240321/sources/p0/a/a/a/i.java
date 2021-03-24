package p0.a.a.a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import p0.a.a.a.f;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.s;
import p0.x.c;
import p0.z.b.a;
import p0.z.c.j;

public final class i extends j implements a<Type> {
    public final /* synthetic */ f.c g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(f.c cVar) {
        super(0);
        this.g = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public Type invoke() {
        Type[] lowerBounds;
        f fVar = this.g.g;
        b f = fVar.f();
        Type type = null;
        if (!(f instanceof s)) {
            f = null;
        }
        s sVar = (s) f;
        if (sVar != null && sVar.q0()) {
            Object A = p0.v.f.A(fVar.a().j());
            if (!(A instanceof ParameterizedType)) {
                A = null;
            }
            ParameterizedType parameterizedType = (ParameterizedType) A;
            if (p0.z.c.i.a(parameterizedType != null ? parameterizedType.getRawType() : null, c.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                p0.z.c.i.b(actualTypeArguments, "continuationType.actualTypeArguments");
                Object L2 = o0.k.a.a.L2(actualTypeArguments);
                if (!(L2 instanceof WildcardType)) {
                    L2 = null;
                }
                WildcardType wildcardType = (WildcardType) L2;
                if (!(wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null)) {
                    type = (Type) o0.k.a.a.l0(lowerBounds);
                }
            }
        }
        return type != null ? type : this.g.g.a().i();
    }
}
