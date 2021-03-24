package n0.a.a.a;

import n0.a.a.a.b0;
import n0.a.a.a.u0.b.f0;
import n0.g;
import n0.h;
import n0.z.c.i;

public class w<R> extends b0<R> implements Object<R>, n0.z.b.a {
    public final k0<a<R>> n;
    public final g<Object> o = m0.k.a.a.X1(h.PUBLICATION, new y(this));

    public static final class a<R> extends b0.b<R> implements Object<R>, n0.z.b.a {
        public final w<R> j;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.a.a.a.w<? extends R> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(w<? extends R> wVar) {
            if (wVar != 0) {
                this.j = wVar;
            } else {
                i.f("property");
                throw null;
            }
        }

        @Override // n0.z.b.a
        public R invoke() {
            return this.j.o();
        }

        @Override // n0.a.a.a.b0.a
        public b0 m() {
            return this.j;
        }
    }

    public w(m mVar, f0 f0Var) {
        super(mVar, f0Var);
        k0<a<R>> Z1 = m0.k.a.a.Z1(new x(this));
        i.b(Z1, "ReflectProperties.lazy { Getter(this) }");
        this.n = Z1;
    }

    @Override // n0.z.b.a
    public R invoke() {
        return o();
    }

    @Override // n0.a.a.a.b0
    public b0.b n() {
        a<R> a2 = this.n.a();
        i.b(a2, "_getter()");
        return a2;
    }

    public R o() {
        a<R> a2 = this.n.a();
        i.b(a2, "_getter()");
        return a2.e(new Object[0]);
    }
}
