package p0.a.a.a;

import p0.a.a.a.b0;
import p0.a.a.a.u0.b.f0;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;

public final class q<R> extends w<R> implements Object<R>, p0.z.b.a {
    public final k0<a<R>> p;

    public static final class a<R> extends b0.c<R> implements Object<R>, l {
        public final q<R> j;

        public a(q<R> qVar) {
            if (qVar != null) {
                this.j = qVar;
            } else {
                i.f("property");
                throw null;
            }
        }

        @Override // p0.z.b.l
        public Object i(Object obj) {
            a<R> a = this.j.p.a();
            i.b(a, "_setter()");
            a.e(obj);
            return t.a;
        }

        @Override // p0.a.a.a.b0.a
        public b0 m() {
            return this.j;
        }
    }

    public q(m mVar, f0 f0Var) {
        super(mVar, f0Var);
        k0<a<R>> Z1 = o0.k.a.a.Z1(new r(this));
        i.b(Z1, "ReflectProperties.lazy { Setter(this) }");
        this.p = Z1;
    }
}
