package n0.a.a.a.u0.m;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Set;
import n0.a.a.a.u0.m.n1.f;
import n0.a.a.a.u0.m.n1.h;
import n0.a.a.a.u0.m.n1.j;
import n0.a.a.a.u0.m.n1.l;
import n0.a.a.a.u0.o.m;
import n0.z.c.i;

public abstract class g implements l {
    public int a;
    public boolean b;
    public ArrayDeque<n0.a.a.a.u0.m.n1.g> c;
    public Set<n0.a.a.a.u0.m.n1.g> d;

    public static abstract class a {

        /* renamed from: n0.a.a.a.u0.m.g$a$a  reason: collision with other inner class name */
        public static abstract class AbstractC0184a extends a {
            public AbstractC0184a() {
                super(null);
            }
        }

        public static final class b extends a {
            public static final b a = new b();

            public b() {
                super(null);
            }

            @Override // n0.a.a.a.u0.m.g.a
            public n0.a.a.a.u0.m.n1.g a(g gVar, f fVar) {
                if (fVar != null) {
                    return gVar.n(fVar);
                }
                i.f("type");
                throw null;
            }
        }

        public static final class c extends a {
            public static final c a = new c();

            public c() {
                super(null);
            }

            @Override // n0.a.a.a.u0.m.g.a
            public n0.a.a.a.u0.m.n1.g a(g gVar, f fVar) {
                if (fVar != null) {
                    throw new UnsupportedOperationException("Should not be called");
                }
                i.f("type");
                throw null;
            }
        }

        public static final class d extends a {
            public static final d a = new d();

            public d() {
                super(null);
            }

            @Override // n0.a.a.a.u0.m.g.a
            public n0.a.a.a.u0.m.n1.g a(g gVar, f fVar) {
                if (fVar != null) {
                    return gVar.e(fVar);
                }
                i.f("type");
                throw null;
            }
        }

        public a(n0.z.c.f fVar) {
        }

        public abstract n0.a.a.a.u0.m.n1.g a(g gVar, f fVar);
    }

    public Boolean D(f fVar, f fVar2) {
        if (fVar == null) {
            i.f("subType");
            throw null;
        } else if (fVar2 != null) {
            return null;
        } else {
            i.f("superType");
            throw null;
        }
    }

    public abstract boolean E(j jVar, j jVar2);

    public final void F() {
        ArrayDeque<n0.a.a.a.u0.m.n1.g> arrayDeque = this.c;
        if (arrayDeque != null) {
            arrayDeque.clear();
            Set<n0.a.a.a.u0.m.n1.g> set = this.d;
            if (set != null) {
                set.clear();
                this.b = false;
                return;
            }
            i.e();
            throw null;
        }
        i.e();
        throw null;
    }

    public abstract List<n0.a.a.a.u0.m.n1.g> G(n0.a.a.a.u0.m.n1.g gVar, j jVar);

    public abstract n0.a.a.a.u0.m.n1.i H(h hVar, int i);

    public abstract n0.a.a.a.u0.m.n1.i I(n0.a.a.a.u0.m.n1.g gVar, int i);

    public abstract boolean J(f fVar);

    public final void K() {
        this.b = true;
        if (this.c == null) {
            this.c = new ArrayDeque<>(4);
        }
        if (this.d == null) {
            this.d = m.b.a();
        }
    }

    public abstract boolean L(n0.a.a.a.u0.m.n1.g gVar);

    public abstract boolean M(f fVar);

    public abstract boolean N(f fVar);

    public abstract boolean O();

    public abstract boolean P(n0.a.a.a.u0.m.n1.g gVar);

    public abstract f Q(f fVar);

    public abstract f R(f fVar);

    public abstract a S(n0.a.a.a.u0.m.n1.g gVar);

    @Override // n0.a.a.a.u0.m.n1.l
    public abstract n0.a.a.a.u0.m.n1.g e(f fVar);

    @Override // n0.a.a.a.u0.m.n1.l
    public abstract n0.a.a.a.u0.m.n1.g n(f fVar);

    @Override // n0.a.a.a.u0.m.n1.l
    public abstract j o(f fVar);
}
