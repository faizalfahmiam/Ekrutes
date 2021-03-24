package b1.h0.a;

import b1.a0;
import java.util.Objects;
import v0.a.d;
import v0.a.f;
import v0.a.j.b;

public final class e<T> extends d<d<T>> {
    public final d<a0<T>> f;

    public static class a<R> implements f<a0<R>> {
        public final f<? super d<R>> f;

        public a(f<? super d<R>> fVar) {
            this.f = fVar;
        }

        @Override // v0.a.f
        public void a() {
            this.f.a();
        }

        @Override // v0.a.f
        public void b(b bVar) {
            this.f.b(bVar);
        }

        @Override // v0.a.f
        public void c(Throwable th) {
            try {
                f<? super d<R>> fVar = this.f;
                Objects.requireNonNull(th, "error == null");
                fVar.d(new d(null, th));
                this.f.a();
            } catch (Throwable th2) {
                m0.k.a.a.U2(th2);
                m0.k.a.a.l2(new v0.a.k.a(th, th2));
            }
        }

        @Override // v0.a.f
        public void d(Object obj) {
            a0 a0Var = (a0) obj;
            f<? super d<R>> fVar = this.f;
            Objects.requireNonNull(a0Var, "response == null");
            fVar.d(new d(a0Var, null));
        }
    }

    public e(d<a0<T>> dVar) {
        this.f = dVar;
    }

    @Override // v0.a.d
    public void c(f<? super d<T>> fVar) {
        this.f.b(new a(fVar));
    }
}
