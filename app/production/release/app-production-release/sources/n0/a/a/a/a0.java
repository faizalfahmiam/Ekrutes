package n0.a.a.a;

import java.lang.reflect.Field;
import n0.a.a.a.b0;
import n0.a.a.a.u0.b.f0;
import n0.g;
import n0.h;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public class a0<D, E, R> extends b0<R> implements Object<D, E, R>, p {
    public final k0<a<D, E, R>> n;
    public final g<Field> o = m0.k.a.a.X1(h.PUBLICATION, new c(this));

    public static final class a<D, E, R> extends b0.b<R> implements Object<D, E, R>, p {
        public final a0<D, E, R> j;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.a.a.a.a0<D, E, ? extends R> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(a0<D, E, ? extends R> a0Var) {
            if (a0Var != 0) {
                this.j = a0Var;
            } else {
                i.f("property");
                throw null;
            }
        }

        @Override // n0.z.b.p
        public R h(D d, E e) {
            return this.j.o(d, e);
        }

        @Override // n0.a.a.a.b0.a
        public b0 m() {
            return this.j;
        }
    }

    public static final class b extends j implements n0.z.b.a<a<D, E, ? extends R>> {
        public final /* synthetic */ a0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(a0 a0Var) {
            super(0);
            this.g = a0Var;
        }

        @Override // n0.z.b.a
        public Object invoke() {
            return new a(this.g);
        }
    }

    public static final class c extends j implements n0.z.b.a<Field> {
        public final /* synthetic */ a0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(a0 a0Var) {
            super(0);
            this.g = a0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Field invoke() {
            return this.g.l();
        }
    }

    public a0(m mVar, f0 f0Var) {
        super(mVar, f0Var);
        k0<a<D, E, R>> Z1 = m0.k.a.a.Z1(new b(this));
        i.b(Z1, "ReflectProperties.lazy { Getter(this) }");
        this.n = Z1;
    }

    @Override // n0.z.b.p
    public R h(D d, E e) {
        return o(d, e);
    }

    @Override // n0.a.a.a.b0
    public b0.b n() {
        a<D, E, R> a2 = this.n.a();
        i.b(a2, "_getter()");
        return a2;
    }

    public R o(D d, E e) {
        a<D, E, R> a2 = this.n.a();
        i.b(a2, "_getter()");
        return a2.e(d, e);
    }
}
