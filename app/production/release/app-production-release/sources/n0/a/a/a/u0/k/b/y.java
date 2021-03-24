package n0.a.a.a.u0.k.b;

import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.e.c;
import n0.a.a.a.u0.e.z.c;
import n0.a.a.a.u0.e.z.e;
import n0.z.c.f;
import n0.z.c.i;

public abstract class y {
    public final c a;
    public final e b;
    public final m0 c;

    public static final class a extends y {
        public final n0.a.a.a.u0.f.a d;
        public final c.EnumC0160c e;
        public final boolean f;
        public final n0.a.a.a.u0.e.c g;
        public final a h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(n0.a.a.a.u0.e.c cVar, n0.a.a.a.u0.e.z.c cVar2, e eVar, m0 m0Var, a aVar) {
            super(cVar2, eVar, m0Var, null);
            if (cVar2 == null) {
                i.f("nameResolver");
                throw null;
            } else if (eVar != null) {
                this.g = cVar;
                this.h = aVar;
                this.d = m0.k.a.a.y0(cVar2, cVar.j);
                c.EnumC0160c d2 = n0.a.a.a.u0.e.z.b.e.d(cVar.i);
                this.e = d2 == null ? c.EnumC0160c.CLASS : d2;
                this.f = m0.b.a.a.a.F(n0.a.a.a.u0.e.z.b.f, cVar.i, "Flags.IS_INNER.get(classProto.flags)");
            } else {
                i.f("typeTable");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.k.b.y
        public n0.a.a.a.u0.f.b a() {
            n0.a.a.a.u0.f.b b = this.d.b();
            i.b(b, "classId.asSingleFqName()");
            return b;
        }
    }

    public static final class b extends y {
        public final n0.a.a.a.u0.f.b d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(n0.a.a.a.u0.f.b bVar, n0.a.a.a.u0.e.z.c cVar, e eVar, m0 m0Var) {
            super(cVar, eVar, m0Var, null);
            if (bVar == null) {
                i.f("fqName");
                throw null;
            } else if (cVar == null) {
                i.f("nameResolver");
                throw null;
            } else if (eVar != null) {
                this.d = bVar;
            } else {
                i.f("typeTable");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.k.b.y
        public n0.a.a.a.u0.f.b a() {
            return this.d;
        }
    }

    public y(n0.a.a.a.u0.e.z.c cVar, e eVar, m0 m0Var, f fVar) {
        this.a = cVar;
        this.b = eVar;
        this.c = m0Var;
    }

    public abstract n0.a.a.a.u0.f.b a();

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
