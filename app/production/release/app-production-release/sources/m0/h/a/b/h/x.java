package m0.h.a.b.h;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

public final class x<TResult> implements b0<TResult> {
    public final Executor a;
    public final Object b = new Object();
    @GuardedBy("mLock")
    public e<? super TResult> c;

    public x(Executor executor, e<? super TResult> eVar) {
        this.a = executor;
        this.c = eVar;
    }

    @Override // m0.h.a.b.h.b0
    public final void a(h<TResult> hVar) {
        if (hVar.m()) {
            synchronized (this.b) {
                if (this.c != null) {
                    this.a.execute(new y(this, hVar));
                }
            }
        }
    }
}
