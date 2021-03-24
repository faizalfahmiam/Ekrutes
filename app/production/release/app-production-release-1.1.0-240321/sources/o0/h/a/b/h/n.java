package o0.h.a.b.h;

import java.util.concurrent.Executor;

public final class n<TResult, TContinuationResult> implements b0<TResult> {
    public final Executor a;
    public final a<TResult, TContinuationResult> b;
    public final e0<TContinuationResult> c;

    public n(Executor executor, a<TResult, TContinuationResult> aVar, e0<TContinuationResult> e0Var) {
        this.a = executor;
        this.b = aVar;
        this.c = e0Var;
    }

    @Override // o0.h.a.b.h.b0
    public final void a(h<TResult> hVar) {
        this.a.execute(new o(this, hVar));
    }
}
