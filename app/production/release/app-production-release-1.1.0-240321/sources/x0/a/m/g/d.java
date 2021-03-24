package x0.a.m.g;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import x0.a.g;
import x0.a.j.b;
import x0.a.m.a.a;
import x0.a.m.a.c;

public class d extends g.b implements b {
    public final ScheduledExecutorService f;
    public volatile boolean g;

    public d(ThreadFactory threadFactory) {
        this.f = h.a(threadFactory);
    }

    @Override // x0.a.g.b
    public b b(Runnable runnable) {
        return c(runnable, 0, null);
    }

    @Override // x0.a.g.b
    public b c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.g ? c.INSTANCE : d(runnable, j, timeUnit, null);
    }

    public g d(Runnable runnable, long j, TimeUnit timeUnit, a aVar) {
        Future<?> future;
        Objects.requireNonNull(runnable, "run is null");
        g gVar = new g(runnable, aVar);
        if (aVar != null && !aVar.c(gVar)) {
            return gVar;
        }
        if (j <= 0) {
            try {
                future = this.f.submit((Callable) gVar);
            } catch (RejectedExecutionException e) {
                if (aVar != null) {
                    aVar.b(gVar);
                }
                o0.k.a.a.l2(e);
            }
        } else {
            future = this.f.schedule((Callable) gVar, j, timeUnit);
        }
        gVar.a(future);
        return gVar;
    }

    @Override // x0.a.j.b
    public void f() {
        if (!this.g) {
            this.g = true;
            this.f.shutdownNow();
        }
    }
}
