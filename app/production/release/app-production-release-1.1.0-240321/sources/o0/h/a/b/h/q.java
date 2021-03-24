package o0.h.a.b.h;

import java.util.concurrent.Executor;

public final class q implements Runnable {
    public final /* synthetic */ h f;
    public final /* synthetic */ p g;

    public q(p pVar, h hVar) {
        this.g = pVar;
        this.f = hVar;
    }

    public final void run() {
        try {
            h<TContinuationResult> a = this.g.b.a(this.f);
            if (a == null) {
                p pVar = this.g;
                pVar.c.o(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = j.b;
            a.d(executor, this.g);
            a.c(executor, this.g);
            a.a(executor, this.g);
        } catch (f e) {
            if (e.getCause() instanceof Exception) {
                this.g.c.o((Exception) e.getCause());
            } else {
                this.g.c.o(e);
            }
        } catch (Exception e2) {
            this.g.c.o(e2);
        }
    }
}
