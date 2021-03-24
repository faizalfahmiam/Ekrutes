package x0.a.m.e.b;

import java.util.concurrent.atomic.AtomicReference;
import x0.a.d;
import x0.a.e;
import x0.a.f;
import x0.a.g;

public final class k<T> extends a<T, T> {
    public final g g;

    public static final class a<T> extends AtomicReference<x0.a.j.b> implements f<T>, x0.a.j.b {
        public final f<? super T> f;
        public final AtomicReference<x0.a.j.b> g = new AtomicReference<>();

        public a(f<? super T> fVar) {
            this.f = fVar;
        }

        @Override // x0.a.f
        public void a() {
            this.f.a();
        }

        @Override // x0.a.f
        public void b(x0.a.j.b bVar) {
            x0.a.m.a.b.l(this.g, bVar);
        }

        @Override // x0.a.f
        public void c(Throwable th) {
            this.f.c(th);
        }

        @Override // x0.a.f
        public void d(T t) {
            this.f.d(t);
        }

        @Override // x0.a.j.b
        public void f() {
            x0.a.m.a.b.j(this.g);
            x0.a.m.a.b.j(this);
        }
    }

    public final class b implements Runnable {
        public final a<T> f;

        public b(a<T> aVar) {
            this.f = aVar;
        }

        public void run() {
            ((d) k.this.f).b(this.f);
        }
    }

    public k(e<T> eVar, g gVar) {
        super(eVar);
        this.g = gVar;
    }

    @Override // x0.a.d
    public void c(f<? super T> fVar) {
        a aVar = new a(fVar);
        fVar.b(aVar);
        x0.a.m.a.b.l(aVar, this.g.b(new b(aVar)));
    }
}
