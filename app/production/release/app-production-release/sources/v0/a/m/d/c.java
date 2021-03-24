package v0.a.m.d;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import v0.a.f;
import v0.a.j.b;
import v0.a.l.a;
import v0.a.m.b.a;

public final class c<T> extends AtomicReference<b> implements f<T>, b {
    public final v0.a.l.b<? super T> f;
    public final v0.a.l.b<? super Throwable> g;
    public final a h;
    public final v0.a.l.b<? super b> i;

    public c(v0.a.l.b<? super T> bVar, v0.a.l.b<? super Throwable> bVar2, a aVar, v0.a.l.b<? super b> bVar3) {
        this.f = bVar;
        this.g = bVar2;
        this.h = aVar;
        this.i = bVar3;
    }

    @Override // v0.a.f
    public void a() {
        if (!e()) {
            lazySet(v0.a.m.a.b.DISPOSED);
            try {
                Objects.requireNonNull((a.C0245a) this.h);
            } catch (Throwable th) {
                m0.k.a.a.U2(th);
                m0.k.a.a.l2(th);
            }
        }
    }

    @Override // v0.a.f
    public void b(b bVar) {
        if (v0.a.m.a.b.l(this, bVar)) {
            try {
                this.i.a(this);
            } catch (Throwable th) {
                m0.k.a.a.U2(th);
                bVar.f();
                c(th);
            }
        }
    }

    @Override // v0.a.f
    public void c(Throwable th) {
        if (!e()) {
            lazySet(v0.a.m.a.b.DISPOSED);
            try {
                this.g.a(th);
            } catch (Throwable th2) {
                m0.k.a.a.U2(th2);
                m0.k.a.a.l2(new v0.a.k.a(th, th2));
            }
        } else {
            m0.k.a.a.l2(th);
        }
    }

    @Override // v0.a.f
    public void d(T t) {
        if (!e()) {
            try {
                this.f.a(t);
            } catch (Throwable th) {
                m0.k.a.a.U2(th);
                ((b) get()).f();
                c(th);
            }
        }
    }

    public boolean e() {
        return get() == v0.a.m.a.b.DISPOSED;
    }

    @Override // v0.a.j.b
    public void f() {
        v0.a.m.a.b.j(this);
    }
}
