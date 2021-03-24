package p0.a.a.a.u0.d.a.z;

import java.util.Collection;
import java.util.Map;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.d.a.a0.i;
import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.l.g;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;
import p0.a.j;
import p0.v.f;
import p0.v.m;
import p0.z.c.p;
import p0.z.c.u;

public class b implements c, i {
    public static final /* synthetic */ j[] f = {u.c(new p(u.a(b.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};
    public final m0 a;
    public final g b;
    public final p0.a.a.a.u0.d.a.d0.b c;
    public final boolean d;
    public final p0.a.a.a.u0.f.b e;

    public static final class a extends p0.z.c.j implements p0.z.b.a<k0> {
        public final /* synthetic */ b g;
        public final /* synthetic */ h h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(b bVar, h hVar) {
            super(0);
            this.g = bVar;
            this.h = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public k0 invoke() {
            e i = this.h.c.o.t().i(this.g.e);
            p0.z.c.i.b(i, "c.module.builtIns.getBuiltInClassByFqName(fqName)");
            return i.p();
        }
    }

    public b(h hVar, p0.a.a.a.u0.d.a.d0.a aVar, p0.a.a.a.u0.f.b bVar) {
        m0 m0Var;
        Collection<p0.a.a.a.u0.d.a.d0.b> D;
        this.e = bVar;
        if (aVar == null || (m0Var = hVar.c.j.a(aVar)) == null) {
            m0Var = m0.a;
            p0.z.c.i.b(m0Var, "SourceElement.NO_SOURCE");
        }
        this.a = m0Var;
        this.b = hVar.c.a.a(new a(this, hVar));
        this.c = (aVar == null || (D = aVar.D()) == null) ? null : (p0.a.a.a.u0.d.a.d0.b) f.p(D);
        boolean z = true;
        this.d = (aVar == null || !aVar.g()) ? false : z;
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public Map<d, p0.a.a.a.u0.j.s.g<?>> a() {
        return m.f;
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public d0 b() {
        return (k0) o0.k.a.a.b1(this.b, f[0]);
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public p0.a.a.a.u0.f.b f() {
        return this.e;
    }

    @Override // p0.a.a.a.u0.d.a.a0.i
    public boolean g() {
        return this.d;
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public m0 v() {
        return this.a;
    }
}
