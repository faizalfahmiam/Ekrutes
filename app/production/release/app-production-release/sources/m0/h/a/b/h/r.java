package m0.h.a.b.h;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

public final class r<TResult> implements b0<TResult> {
    public final Executor a;
    public final Object b = new Object();
    @GuardedBy("mLock")
    public b c;

    public r(Executor executor, b bVar) {
        this.a = executor;
        this.c = bVar;
    }

    @Override // m0.h.a.b.h.b0
    public final void a(h hVar) {
        if (hVar.k()) {
            synchronized (this.b) {
                if (this.c != null) {
                    this.a.execute(new s(this));
                }
            }
        }
    }
}
