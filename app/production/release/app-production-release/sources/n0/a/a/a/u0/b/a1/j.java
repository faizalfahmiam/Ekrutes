package n0.a.a.a.u0.b.a1;

import java.util.Map;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.g;
import n0.h;
import n0.z.c.i;

public final class j implements c {
    public final g a = m0.k.a.a.X1(h.PUBLICATION, new a(this));
    public final n0.a.a.a.u0.a.g b;
    public final b c;
    public final Map<d, n0.a.a.a.u0.j.s.g<?>> d;

    public static final class a extends n0.z.c.j implements n0.z.b.a<k0> {
        public final /* synthetic */ j g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j jVar) {
            super(0);
            this.g = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public k0 invoke() {
            j jVar = this.g;
            e i = jVar.b.i(jVar.c);
            i.b(i, "builtIns.getBuiltInClassByFqName(fqName)");
            return i.p();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Map<n0.a.a.a.u0.f.d, ? extends n0.a.a.a.u0.j.s.g<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    public j(n0.a.a.a.u0.a.g gVar, b bVar, Map<d, ? extends n0.a.a.a.u0.j.s.g<?>> map) {
        this.b = gVar;
        this.c = bVar;
        this.d = map;
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public Map<d, n0.a.a.a.u0.j.s.g<?>> a() {
        return this.d;
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public d0 b() {
        return (d0) this.a.getValue();
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public b f() {
        return this.c;
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public m0 v() {
        m0 m0Var = m0.a;
        i.b(m0Var, "SourceElement.NO_SOURCE");
        return m0Var;
    }
}
