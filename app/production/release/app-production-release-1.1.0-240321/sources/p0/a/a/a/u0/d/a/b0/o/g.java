package p0.a.a.a.u0.d.a.b0.o;

import java.util.List;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.d.a.z.l;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.m.a1;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.o1.c;
import p0.a.a.a.u0.m.p0;
import p0.a.a.a.u0.m.y0;
import p0.q;
import p0.v.f;
import p0.z.b.a;
import p0.z.c.i;

public final class g {
    public static final b a = new b("java.lang.Class");

    public static final d0 a(r0 r0Var, r0 r0Var2, a<? extends d0> aVar) {
        if (r0Var == null) {
            i.f("$this$getErasedUpperBound");
            throw null;
        } else if (aVar == null) {
            i.f("defaultValue");
            throw null;
        } else if (r0Var == r0Var2) {
            return (d0) aVar.invoke();
        } else {
            List<d0> upperBounds = r0Var.getUpperBounds();
            i.b(upperBounds, "upperBounds");
            d0 d0Var = (d0) f.o(upperBounds);
            if (d0Var.W0().d() instanceof e) {
                i.b(d0Var, "firstUpperBound");
                return c.c0(d0Var);
            }
            if (r0Var2 != null) {
                r0Var = r0Var2;
            }
            h d = d0Var.W0().d();
            if (d != null) {
                do {
                    r0 r0Var3 = (r0) d;
                    if (!(!i.a(r0Var3, r0Var))) {
                        return (d0) aVar.invoke();
                    }
                    List<d0> upperBounds2 = r0Var3.getUpperBounds();
                    i.b(upperBounds2, "current.upperBounds");
                    d0 d0Var2 = (d0) f.o(upperBounds2);
                    if (d0Var2.W0().d() instanceof e) {
                        i.b(d0Var2, "nextUpperBound");
                        return c.c0(d0Var2);
                    }
                    d = d0Var2.W0().d();
                } while (d != null);
                throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        }
    }

    public static final y0 b(r0 r0Var, a aVar) {
        if (r0Var == null) {
            i.f("typeParameter");
            throw null;
        } else if (aVar != null) {
            return aVar.a == l.SUPERTYPE ? new a1(o0.k.a.a.Q2(r0Var)) : new p0(r0Var);
        } else {
            i.f("attr");
            throw null;
        }
    }

    public static a c(l lVar, boolean z, r0 r0Var, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            r0Var = null;
        }
        return new a(lVar, b.INFLEXIBLE, z, r0Var);
    }
}
