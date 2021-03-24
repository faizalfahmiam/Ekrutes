package p0.a.a.a.u0.d.a;

import java.util.List;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.d.a.a0.f;
import p0.a.a.a.u0.j.h;
import p0.a.a.a.u0.j.l;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.o1.c;
import p0.c0.f;
import p0.c0.q;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class k implements h {

    public static final class a extends j implements l<w0, d0> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public d0 i(w0 w0Var) {
            w0 w0Var2 = w0Var;
            i.b(w0Var2, "it");
            return w0Var2.b();
        }
    }

    @Override // p0.a.a.a.u0.j.h
    public h.b a(p0.a.a.a.u0.b.a aVar, p0.a.a.a.u0.b.a aVar2, e eVar) {
        boolean z;
        p0.a.a.a.u0.b.a aVar3;
        boolean z2;
        h.b bVar = h.b.UNKNOWN;
        if (aVar2 instanceof f) {
            f fVar = (f) aVar2;
            List<r0> A = fVar.A();
            i.b(A, "subDescriptor.typeParameters");
            if (!(!A.isEmpty())) {
                l.d i = p0.a.a.a.u0.j.l.i(aVar, aVar2);
                if ((i != null ? i.c() : null) != null) {
                    return bVar;
                }
                List<w0> j = fVar.j();
                i.b(j, "subDescriptor.valueParameters");
                p0.c0.h g = q.g(p0.v.f.d(j), a.g);
                d0 d0Var = fVar.l;
                if (d0Var != null) {
                    p0.c0.h i2 = q.i(g, d0Var);
                    i0 i0Var = fVar.m;
                    f.a aVar4 = new f.a((p0.c0.f) c.A(c.g0(i2, p0.v.f.d(p0.v.f.C(i0Var != null ? i0Var.b() : null)))));
                    while (true) {
                        if (!aVar4.b()) {
                            z = false;
                            break;
                        }
                        d0 d0Var2 = (d0) aVar4.next();
                        if (!(!d0Var2.V0().isEmpty()) || (d0Var2.Z0() instanceof p0.a.a.a.u0.d.a.b0.o.i)) {
                            z2 = false;
                            continue;
                        } else {
                            z2 = true;
                            continue;
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                    }
                    if (z || (aVar3 = (p0.a.a.a.u0.b.a) aVar.e(p0.a.a.a.u0.d.a.b0.o.h.d.c())) == null) {
                        return bVar;
                    }
                    if (aVar3 instanceof l0) {
                        l0 l0Var = (l0) aVar3;
                        List<r0> A2 = l0Var.A();
                        i.b(A2, "erasedSuper.typeParameters");
                        if ((!A2.isEmpty()) && (aVar3 = l0Var.w().k(p0.v.l.f).g()) == null) {
                            i.e();
                            throw null;
                        }
                    }
                    l.d n = p0.a.a.a.u0.j.l.d.n(aVar3, aVar2, false);
                    i.b(n, "OverridingUtil.DEFAULT.i…er, subDescriptor, false)");
                    l.d.a c = n.c();
                    i.b(c, "OverridingUtil.DEFAULT.i…Descriptor, false).result");
                    return c.ordinal() != 0 ? bVar : h.b.OVERRIDABLE;
                }
                i.e();
                throw null;
            }
        }
        return bVar;
    }

    @Override // p0.a.a.a.u0.j.h
    public h.a b() {
        return h.a.SUCCESS_ONLY;
    }
}
