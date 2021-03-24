package x0.a.m.g;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import x0.a.g;
import x0.a.j.b;
import x0.a.m.a.c;

public final class i extends g {
    public static final e b = new e("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    public static final ScheduledExecutorService c;
    public final AtomicReference<ScheduledExecutorService> a;

    public static final class a extends g.b {
        public final ScheduledExecutorService f;
        public final x0.a.j.a g = new x0.a.j.a();
        public volatile boolean h;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f = scheduledExecutorService;
        }

        @Override // x0.a.g.b
        public b c(Runnable runnable, long j, TimeUnit timeUnit) {
            Future<?> future;
            c cVar = c.INSTANCE;
            if (this.h) {
                return cVar;
            }
            Objects.requireNonNull(runnable, "run is null");
            g gVar = new g(runnable, this.g);
            this.g.c(gVar);
            if (j <= 0) {
                try {
                    future = this.f.submit((Callable) gVar);
                } catch (RejectedExecutionException e) {
                    f();
                    o0.k.a.a.l2(e);
                    return cVar;
                }
            } else {
                future = this.f.schedule((Callable) gVar, j, timeUnit);
            }
            gVar.a(future);
            return gVar;
        }

        @Override // x0.a.j.b
        public void f() {
            if (!this.h) {
                this.h = true;
                this.g.f();
            }
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public i() {
        e eVar = b;
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.a = atomicReference;
        atomicReference.lazySet(h.a(eVar));
    }

    @Override // x0.a.g
    public g.b a() {
        return new a(this.a.get());
    }

    @Override // x0.a.g
    public b c(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        Objects.requireNonNull(runnable, "run is null");
        f fVar = new f(runnable);
        if (j <= 0) {
            try {
                future = this.a.get().submit(fVar);
            } catch (RejectedExecutionException e) {
                o0.k.a.a.l2(e);
                return c.INSTANCE;
            }
        } else {
            future = this.a.get().schedule(fVar, j, timeUnit);
        }
        fVar.a(future);
        return fVar;
    }
}
