package m0.h.a.b.h;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

public final class t<TResult> implements b0<TResult> {
    public final Executor a;
    public final Object b = new Object();
    @GuardedBy("mLock")
    public c<TResult> c;

    public t(Executor executor, c<TResult> cVar) {
        this.a = executor;
        this.c = cVar;
    }

    @Override // m0.h.a.b.h.b0
    public final void a(h<TResult> hVar) {
        synchronized (this.b) {
            if (this.c != null) {
                this.a.execute(new u(this, hVar));
            }
        }
    }
}
