package p0.a.a.a.u0.b.a1;

import java.util.Map;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;
import p0.g;
import p0.h;
import p0.z.c.i;

public final class j implements c {
    public final g a = o0.k.a.a.X1(h.PUBLICATION, new a(this));
    public final p0.a.a.a.u0.a.g b;
    public final b c;
    public final Map<d, p0.a.a.a.u0.j.s.g<?>> d;

    public static final class a extends p0.z.c.j implements p0.z.b.a<k0> {
        public final /* synthetic */ j g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j jVar) {
            super(0);
            this.g = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public k0 invoke() {
            j jVar = this.g;
            e i = jVar.b.i(jVar.c);
            i.b(i, "builtIns.getBuiltInClassByFqName(fqName)");
            return i.p();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Map<p0.a.a.a.u0.f.d, ? extends p0.a.a.a.u0.j.s.g<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    public j(p0.a.a.a.u0.a.g gVar, b bVar, Map<d, ? extends p0.a.a.a.u0.j.s.g<?>> map) {
        this.b = gVar;
        this.c = bVar;
        this.d = map;
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public Map<d, p0.a.a.a.u0.j.s.g<?>> a() {
        return this.d;
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public d0 b() {
        return (d0) this.a.getValue();
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public b f() {
        return this.c;
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public m0 v() {
        m0 m0Var = m0.a;
        i.b(m0Var, "SourceElement.NO_SOURCE");
        return m0Var;
    }
}
