package d1.h0.a;

import d1.a0;
import x0.a.d;
import x0.a.f;
import x0.a.j.b;

public final class a<T> extends d<T> {
    public final d<a0<T>> f;

    /* renamed from: d1.h0.a.a$a  reason: collision with other inner class name */
    public static class C0023a<R> implements f<a0<R>> {
        public final f<? super R> f;
        public boolean g;

        public C0023a(f<? super R> fVar) {
            this.f = fVar;
        }

        @Override // x0.a.f
        public void a() {
            if (!this.g) {
                this.f.a();
            }
        }

        @Override // x0.a.f
        public void b(b bVar) {
            this.f.b(bVar);
        }

        @Override // x0.a.f
        public void c(Throwable th) {
            if (!this.g) {
                this.f.c(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            o0.k.a.a.l2(assertionError);
        }

        /* renamed from: e */
        public void d(a0<R> a0Var) {
            if (a0Var.a()) {
                this.f.d(a0Var.b);
                return;
            }
            this.g = true;
            c cVar = new c(a0Var);
            try {
                this.f.c(cVar);
            } catch (Throwable th) {
                o0.k.a.a.U2(th);
                o0.k.a.a.l2(new x0.a.k.a(cVar, th));
            }
        }
    }

    public a(d<a0<T>> dVar) {
        this.f = dVar;
    }

    @Override // x0.a.d
    public void c(f<? super T> fVar) {
        this.f.b(new C0023a(fVar));
    }
}
