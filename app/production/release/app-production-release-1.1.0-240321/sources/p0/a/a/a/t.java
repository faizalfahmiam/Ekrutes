package p0.a.a.a;

import p0.a.a.a.b0;
import p0.a.a.a.u0.b.f0;
import p0.z.b.p;
import p0.z.b.q;
import p0.z.c.i;
import p0.z.c.j;

public final class t<D, E, R> extends a0<D, E, R> implements Object<D, E, R>, p {
    public final k0<a<D, E, R>> p;

    public static final class a<D, E, R> extends b0.c<R> implements Object<D, E, R>, q {
        public final t<D, E, R> j;

        public a(t<D, E, R> tVar) {
            if (tVar != null) {
                this.j = tVar;
            } else {
                i.f("property");
                throw null;
            }
        }

        @Override // p0.z.b.q
        public Object g(Object obj, Object obj2, Object obj3) {
            a<D, E, R> a = this.j.p.a();
            i.b(a, "_setter()");
            a.e(obj, obj2, obj3);
            return p0.t.a;
        }

        @Override // p0.a.a.a.b0.a
        public b0 m() {
            return this.j;
        }
    }

    public static final class b extends j implements p0.z.b.a<a<D, E, R>> {
        public final /* synthetic */ t g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(t tVar) {
            super(0);
            this.g = tVar;
        }

        @Override // p0.z.b.a
        public Object invoke() {
            return new a(this.g);
        }
    }

    public t(m mVar, f0 f0Var) {
        super(mVar, f0Var);
        k0<a<D, E, R>> Z1 = o0.k.a.a.Z1(new b(this));
        i.b(Z1, "ReflectProperties.lazy { Setter(this) }");
        this.p = Z1;
    }
}
