package m0.h.a.b.h;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

public final class a0 implements Runnable {
    public final /* synthetic */ h f;
    public final /* synthetic */ z g;

    public a0(z zVar, h hVar) {
        this.g = zVar;
        this.f = hVar;
    }

    public final void run() {
        try {
            h<TContinuationResult> a = this.g.b.a((TResult) this.f.i());
            if (a == null) {
                z zVar = this.g;
                zVar.c.o(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = j.b;
            a.d(executor, this.g);
            a.c(executor, this.g);
            a.a(executor, this.g);
        } catch (f e) {
            if (e.getCause() instanceof Exception) {
                this.g.c.o((Exception) e.getCause());
                return;
            }
            this.g.c.o(e);
        } catch (CancellationException unused) {
            this.g.c.q();
        } catch (Exception e2) {
            this.g.c.o(e2);
        }
    }
}
