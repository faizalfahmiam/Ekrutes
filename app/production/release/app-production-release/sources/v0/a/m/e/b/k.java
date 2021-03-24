package v0.a.m.e.b;

import java.util.concurrent.atomic.AtomicReference;
import v0.a.d;
import v0.a.e;
import v0.a.f;
import v0.a.g;

public final class k<T> extends a<T, T> {
    public final g g;

    public static final class a<T> extends AtomicReference<v0.a.j.b> implements f<T>, v0.a.j.b {
        public final f<? super T> f;
        public final AtomicReference<v0.a.j.b> g = new AtomicReference<>();

        public a(f<? super T> fVar) {
            this.f = fVar;
        }

        @Override // v0.a.f
        public void a() {
            this.f.a();
        }

        @Override // v0.a.f
        public void b(v0.a.j.b bVar) {
            v0.a.m.a.b.l(this.g, bVar);
        }

        @Override // v0.a.f
        public void c(Throwable th) {
            this.f.c(th);
        }

        @Override // v0.a.f
        public void d(T t) {
            this.f.d(t);
        }

        @Override // v0.a.j.b
        public void f() {
            v0.a.m.a.b.j(this.g);
            v0.a.m.a.b.j(this);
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

    @Override // v0.a.d
    public void c(f<? super T> fVar) {
        a aVar = new a(fVar);
        fVar.b(aVar);
        v0.a.m.a.b.l(aVar, this.g.b(new b(aVar)));
    }
}
