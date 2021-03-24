package v0.a.m.d;

import v0.a.f;
import v0.a.j.b;

public abstract class a<T, R> implements f<T>, v0.a.m.c.a<R> {
    public final f<? super R> f;
    public b g;
    public v0.a.m.c.a<T> h;
    public boolean i;
    public int j;

    public a(f<? super R> fVar) {
        this.f = fVar;
    }

    @Override // v0.a.f
    public void a() {
        if (!this.i) {
            this.i = true;
            this.f.a();
        }
    }

    @Override // v0.a.f
    public final void b(b bVar) {
        if (v0.a.m.a.b.n(this.g, bVar)) {
            this.g = bVar;
            if (bVar instanceof v0.a.m.c.a) {
                this.h = (v0.a.m.c.a) bVar;
            }
            this.f.b(this);
        }
    }

    @Override // v0.a.f
    public void c(Throwable th) {
        if (this.i) {
            m0.k.a.a.l2(th);
            return;
        }
        this.i = true;
        this.f.c(th);
    }

    public void clear() {
        this.h.clear();
    }

    @Override // v0.a.j.b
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
