package p0.a.a.a.u0.m.l1;

import java.util.Collection;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.j0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.v0;

public abstract class f {

    public static final class a extends f {
        public static final a a = new a();

        @Override // p0.a.a.a.u0.m.l1.f
        public e a(p0.a.a.a.u0.f.a aVar) {
            return null;
        }

        @Override // p0.a.a.a.u0.m.l1.f
        public <S extends i> S b(e eVar, p0.z.b.a<? extends S> aVar) {
            if (eVar != null) {
                return (S) ((i) ((j0.b) aVar).invoke());
            }
            p0.z.c.i.f("classDescriptor");
            throw null;
        }

        @Override // p0.a.a.a.u0.m.l1.f
        public boolean c(w wVar) {
            return false;
        }

        @Override // p0.a.a.a.u0.m.l1.f
        public boolean d(v0 v0Var) {
            return false;
        }

        @Override // p0.a.a.a.u0.m.l1.f
        public h e(k kVar) {
            if (kVar != null) {
                return null;
            }
            p0.z.c.i.f("descriptor");
            throw null;
        }

        @Override // p0.a.a.a.u0.m.l1.f
        public Collection<d0> f(e eVar) {
            if (eVar != null) {
                v0 l = eVar.l();
                p0.z.c.i.b(l, "classDescriptor.typeConstructor");
                Collection<d0> e = l.e();
                p0.z.c.i.b(e, "classDescriptor.typeConstructor.supertypes");
                return e;
            }
            p0.z.c.i.f("classDescriptor");
            throw null;
        }

        @Override // p0.a.a.a.u0.m.l1.f
        public d0 g(d0 d0Var) {
            if (d0Var != null) {
                return d0Var;
            }
            p0.z.c.i.f("type");
            throw null;
        }
    }

    public abstract e a(p0.a.a.a.u0.f.a aVar);

    public abstract <S extends i> S b(e eVar, p0.z.b.a<? extends S> aVar);

    public abstract boolean c(w wVar);

    public abstract boolean d(v0 v0Var);

    public abstract h e(k kVar);

    public abstract Collection<d0> f(e eVar);

    public abstract d0 g(d0 d0Var);
}
