package x0.a.m.e.b;

import java.util.Objects;
import x0.a.d;
import x0.a.e;
import x0.a.l.c;

public final class f<T, U> extends a<T, U> {
    public final c<? super T, ? extends U> g;

    public static final class a<T, U> extends x0.a.m.d.a<T, U> {
        public final c<? super T, ? extends U> k;

        public a(x0.a.f<? super U> fVar, c<? super T, ? extends U> cVar) {
            super(fVar);
            this.k = cVar;
        }

        @Override // x0.a.f
        public void d(T t) {
            if (!this.i) {
                if (this.j != 0) {
                    this.f.d(null);
                    return;
                }
                try {
                    Object a = this.k.a(t);
                    Objects.requireNonNull(a, "The mapper function returned a null value.");
                    this.f.d(a);
                } catch (Throwable th) {
                    o0.k.a.a.U2(th);
                    this.g.f();
                    c(th);
                }
            }
        }

        public U l() {
            T l = this.h.l();
            if (l == null) {
                return null;
            }
            U u = (U) this.k.a(l);
            Objects.requireNonNull(u, "The mapper function returned a null value.");
            return u;
        }

        @Override // x0.a.m.c.a
        public int m(int i) {
            x0.a.m.c.a<T> aVar = this.h;
            if (aVar == null || (i & 4) != 0) {
                return 0;
            }
            int m = aVar.m(i);
            if (m == 0) {
                return m;
            }
            this.j = m;
            return m;
        }
    }

    public f(e<T> eVar, c<? super T, ? extends U> cVar) {
        super(eVar);
        this.g = cVar;
    }

    @Override // x0.a.d
    public void c(x0.a.f<? super U> fVar) {
        ((d) this.f).b(new a(fVar, this.g));
    }
}
