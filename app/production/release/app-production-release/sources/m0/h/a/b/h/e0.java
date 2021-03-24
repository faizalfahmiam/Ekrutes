package m0.h.a.b.h;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import m0.g.a.a.c;

public final class e0<TResult> extends h<TResult> {
    public final Object a = new Object();
    public final c0<TResult> b = new c0<>();
    @GuardedBy("mLock")
    public boolean c;
    public volatile boolean d;
    @GuardedBy("mLock")
    public TResult e;
    @GuardedBy("mLock")
    public Exception f;

    @Override // m0.h.a.b.h.h
    public final h<TResult> a(Executor executor, b bVar) {
        this.b.b(new r(executor, bVar));
        r();
        return this;
    }

    @Override // m0.h.a.b.h.h
    public final h<TResult> b(Executor executor, c<TResult> cVar) {
        this.b.b(new t(executor, cVar));
        r();
        return this;
    }

    @Override // m0.h.a.b.h.h
    public final h<TResult> c(Executor executor, d dVar) {
        this.b.b(new v(executor, dVar));
        r();
        return this;
    }

    @Override // m0.h.a.b.h.h
    public final h<TResult> d(Executor executor, e<? super TResult> eVar) {
        this.b.b(new x(executor, eVar));
        r();
        return this;
    }

    @Override // m0.h.a.b.h.h
    public final <TContinuationResult> h<TContinuationResult> e(a<TResult, TContinuationResult> aVar) {
        return f(j.a, aVar);
    }

    @Override // m0.h.a.b.h.h
    public final <TContinuationResult> h<TContinuationResult> f(Executor executor, a<TResult, TContinuationResult> aVar) {
        e0 e0Var = new e0();
        this.b.b(new n(executor, aVar, e0Var));
        r();
        return e0Var;
    }

    @Override // m0.h.a.b.h.h
    public final <TContinuationResult> h<TContinuationResult> g(Executor executor, a<TResult, h<TContinuationResult>> aVar) {
        e0 e0Var = new e0();
        this.b.b(new p(executor, aVar, e0Var));
        r();
        return e0Var;
    }

    @Override // m0.h.a.b.h.h
    public final Exception h() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // m0.h.a.b.h.h
    public final TResult i() {
        TResult tresult;
        synchronized (this.a) {
            c.k(this.c, "Task is not yet complete");
            if (this.d) {
                throw new CancellationException("Task is already canceled.");
            } else if (this.f == null) {
                tresult = this.e;
            } else {
                throw new f(this.f);
            }
        }
        return tresult;
    }

    @Override // m0.h.a.b.h.h
    public final <X extends Throwable> TResult j(Class<X> cls) {
        TResult tresult;
        synchronized (this.a) {
            c.k(this.c, "Task is not yet complete");
            if (this.d) {
                throw new CancellationException("Task is already canceled.");
            } else if (cls.isInstance(this.f)) {
                throw cls.cast(this.f);
            } else if (this.f == null) {
                tresult = this.e;
            } else {
                throw new f(this.f);
            }
        }
        return tresult;
    }

    @Override // m0.h.a.b.h.h
    public final boolean k() {
        return this.d;
    }

    @Override // m0.h.a.b.h.h
    public final boolean l() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // m0.h.a.b.h.h
    public final boolean m() {
        boolean z;
        synchronized (this.a) {
            z = this.c && !this.d && this.f == null;
        }
        return z;
    }

    @Override // m0.h.a.b.h.h
    public final <TContinuationResult> h<TContinuationResult> n(Executor executor, g<TResult, TContinuationResult> gVar) {
        e0 e0Var = new e0();
        this.b.b(new z(executor, gVar, e0Var));
        r();
        return e0Var;
    }

    public final void o(Exception exc) {
        c.i(exc, "Exception must not be null");
        synchronized (this.a) {
            c.k(!this.c, "Task is already complete");
            this.c = true;
            this.f = exc;
        }
        this.b.a(this);
    }

    public final void p(TResult tresult) {
        synchronized (this.a) {
            c.k(!this.c, "Task is already complete");
            this.c = true;
            this.e = tresult;
        }
        this.b.a(this);
    }

    public final boolean q() {
        synchronized (this.a) {
            if (this.c) {
                return false;
            }
            this.c = true;
            this.d = true;
            this.b.a(this);
            return true;
        }
    }

    public final void r() {
        synchronized (this.a) {
            if (this.c) {
                this.b.a(this);
            }
        }
    }
}
