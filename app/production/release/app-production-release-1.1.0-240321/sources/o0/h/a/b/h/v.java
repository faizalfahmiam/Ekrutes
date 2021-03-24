package o0.h.a.b.h;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

public final class v<TResult> implements b0<TResult> {
    public final Executor a;
    public final Object b = new Object();
    @GuardedBy("mLock")
    public d c;

    public v(Executor executor, d dVar) {
        this.a = executor;
        this.c = dVar;
    }

    @Override // o0.h.a.b.h.b0
    public final void a(h<TResult> hVar) {
        if (!hVar.m() && !hVar.k()) {
            synchronized (this.b) {
                if (this.c != null) {
                    this.a.execute(new w(this, hVar));
                }
            }
        }
    }
}
