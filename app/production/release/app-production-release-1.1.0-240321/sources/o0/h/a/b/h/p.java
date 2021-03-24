package o0.h.a.b.h;

import java.util.concurrent.Executor;

public final class p<TResult, TContinuationResult> implements b, d, e<TContinuationResult>, b0<TResult> {
    public final Executor a;
    public final a<TResult, h<TContinuationResult>> b;
    public final e0<TContinuationResult> c;

    public p(Executor executor, a<TResult, h<TContinuationResult>> aVar, e0<TContinuationResult> e0Var) {
        this.a = executor;
        this.b = aVar;
        this.c = e0Var;
    }

    @Override // o0.h.a.b.h.b0
    public final void a(h<TResult> hVar) {
        this.a.execute(new q(this, hVar));
    }

    @Override // o0.h.a.b.h.b
    public final void b() {
        this.c.q();
    }

    @Override // o0.h.a.b.h.e
    public final void c(TContinuationResult tcontinuationresult) {
        this.c.p(tcontinuationresult);
    }

    @Override // o0.h.a.b.h.d
    public final void d(Exception exc) {
        this.c.o(exc);
    }
}
