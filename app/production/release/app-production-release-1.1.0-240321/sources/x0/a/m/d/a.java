package x0.a.m.d;

import x0.a.f;
import x0.a.j.b;

public abstract class a<T, R> implements f<T>, x0.a.m.c.a<R> {
    public final f<? super R> f;
    public b g;
    public x0.a.m.c.a<T> h;
    public boolean i;
    public int j;

    public a(f<? super R> fVar) {
        this.f = fVar;
    }

    @Override // x0.a.f
    public void a() {
        if (!this.i) {
            this.i = true;
            this.f.a();
        }
    }

    @Override // x0.a.f
    public final void b(b bVar) {
        if (x0.a.m.a.b.n(this.g, bVar)) {
            this.g = bVar;
            if (bVar instanceof x0.a.m.c.a) {
                this.h = (x0.a.m.c.a) bVar;
            }
            this.f.b(this);
        }
    }

    @Override // x0.a.f
    public void c(Throwable th) {
        if (this.i) {
            o0.k.a.a.l2(th);
            return;
        }
        this.i = true;
        this.f.c(th);
    }

    public void clear() {
        this.h.clear();
    }

    @Override // x0.a.j.b
    public void f() {
        this.g.f();
    }

    public boolean isEmpty() {
        return this.h.isEmpty();
    }

    public final boolean j(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
