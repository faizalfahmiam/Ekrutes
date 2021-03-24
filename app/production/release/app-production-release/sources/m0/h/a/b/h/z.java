package m0.h.a.b.h;

import java.util.concurrent.Executor;

public final class z<TResult, TContinuationResult> implements b, d, e<TContinuationResult>, b0<TResult> {
    public final Executor a;
    public final g<TResult, TContinuationResult> b;
    public final e0<TContinuationResult> c;

    public z(Executor executor, g<TResult, TContinuationResult> gVar, e0<TContinuationResult> e0Var) {
        this.a = executor;
        this.b = gVar;
        this.c = e0Var;
    }

    @Override // m0.h.a.b.h.b0
    public final void a(h<TResult> hVar) {
        this.a.execute(new a0(this, hVar));
    }

    @Override // m0.h.a.b.h.b
    public final void b() {
        this.c.q();
    }

    @Override // m0.h.a.b.h.e
    public final void c(TContinuationResult tcontinuationresult) {
        this.c.p(tcontinuationresult);
    }

    @Override // m0.h.a.b.h.d
    public final void d(Exception exc) {
        this.c.o(exc);
    }
}
