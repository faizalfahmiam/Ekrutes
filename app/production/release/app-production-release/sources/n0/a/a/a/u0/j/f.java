package n0.a.a.a.u0.j;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.i;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.f.d;

public class f extends i {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(e eVar, m0 m0Var) {
        super(eVar, null, h.a.a, true, b.a.DECLARATION, m0Var);
        z0 z0Var;
        if (eVar == null) {
            Z(0);
            throw null;
        } else if (m0Var != null) {
            Objects.requireNonNull(h.c);
            List<w0> emptyList = Collections.emptyList();
            d dVar = g.a;
            n0.a.a.a.u0.b.f o = eVar.o();
            if (o == n0.a.a.a.u0.b.f.ENUM_CLASS || o.f() || g.v(eVar)) {
                z0Var = y0.a;
                if (z0Var == null) {
                    g.a(47);
                    throw null;
                }
            } else if (g.n(eVar)) {
                z0Var = y0.k;
                if (z0Var == null) {
                    g.a(48);
                    throw null;
                }
            } else {
                z0Var = y0.e;
                if (z0Var == null) {
                    g.a(49);
                    throw null;
                }
            }
            d1(emptyList, z0Var);
        } else {
            Z(1);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        Object[] objArr = new Object[3];
        if (i != 1) {
            objArr[0] = "containingClass";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
