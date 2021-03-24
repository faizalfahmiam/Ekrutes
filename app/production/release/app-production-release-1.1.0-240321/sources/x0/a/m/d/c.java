package x0.a.m.d;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import x0.a.f;
import x0.a.j.b;
import x0.a.l.a;
import x0.a.m.b.a;

public final class c<T> extends AtomicReference<b> implements f<T>, b {
    public final x0.a.l.b<? super T> f;
    public final x0.a.l.b<? super Throwable> g;
    public final a h;
    public final x0.a.l.b<? super b> i;

    public c(x0.a.l.b<? super T> bVar, x0.a.l.b<? super Throwable> bVar2, a aVar, x0.a.l.b<? super b> bVar3) {
        this.f = bVar;
        this.g = bVar2;
        this.h = aVar;
        this.i = bVar3;
    }

    @Override // x0.a.f
    public void a() {
        if (!e()) {
            lazySet(x0.a.m.a.b.DISPOSED);
            try {
                Objects.requireNonNull((a.C0259a) this.h);
            } catch (Throwable th) {
                o0.k.a.a.U2(th);
                o0.k.a.a.l2(th);
            }
        }
    }

    @Override // x0.a.f
    public void b(b bVar) {
        if (x0.a.m.a.b.l(this, bVar)) {
            try {
                this.i.a(this);
            } catch (Throwable th) {
                o0.k.a.a.U2(th);
                bVar.f();
                c(th);
            }
        }
    }

    @Override // x0.a.f
    public void c(Throwable th) {
        if (!e()) {
            lazySet(x0.a.m.a.b.DISPOSED);
            try {
                this.g.a(th);
            } catch (Throwable th2) {
                o0.k.a.a.U2(th2);
                o0.k.a.a.l2(new x0.a.k.a(th, th2));
            }
        } else {
            o0.k.a.a.l2(th);
        }
    }

    @Override // x0.a.f
    public void d(T t) {
        if (!e()) {
            try {
                this.f.a(t);
            } catch (Throwable th) {
                o0.k.a.a.U2(th);
                ((b) get()).f();
                c(th);
            }
        }
    }

    public boolean e() {
        return get() == x0.a.m.a.b.DISPOSED;
    }

    @Override // x0.a.j.b
    public void f() {
        x0.a.m.a.b.j(this);
    }
}
