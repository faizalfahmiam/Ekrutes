package v0.a.m.g;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v0.a.g;

public final class b extends g {
    public static final e c;
    public static final e d;
    public static final long e = Long.getLong("rx2.io-keep-alive-time", 60).longValue();
    public static final TimeUnit f = TimeUnit.SECONDS;
    public static final c g;
    public static final a h;
    public final ThreadFactory a;
    public final AtomicReference<a> b;

    public static final class a implements Runnable {
        public final long f;
        public final ConcurrentLinkedQueue<c> g;
        public final v0.a.j.a h;
        public final ScheduledExecutorService i;
        public final Future<?> j;
        public final ThreadFactory k;

        public a(long j2, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            long nanos = timeUnit != null ? timeUnit.toNanos(j2) : 0;
            this.f = nanos;
            this.g = new ConcurrentLinkedQueue<>();
            this.h = new v0.a.j.a();
            this.k = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, b.d);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.i = scheduledExecutorService;
            this.j = scheduledFuture;
        }

        public void run() {
            if (!this.g.isEmpty()) {
                long nanoTime = System.nanoTime();
                Iterator<c> it = this.g.iterator();
                while (it.hasNext()) {
                    c next = it.next();
                    if (next.h > nanoTime) {
                        return;
                    }
                    if (this.g.remove(next) && this.h.a(next)) {
                        next.f();
                    }
                }
            }
        }
    }

    /* renamed from: v0.a.m.g.b$b  reason: collision with other inner class name */
    public static final class C0249b extends g.b {
        public final v0.a.j.a f;
        public final a g;
        public final c h;
        public final AtomicBoolean i = new AtomicBoolean();

        public C0249b(a aVar) {
            c cVar;
            c cVar2;
            this.g = aVar;
            this.f = new v0.a.j.a();
            if (aVar.h.g) {
                cVar = b.g;
            } else {
                while (true) {
                    if (aVar.g.isEmpty()) {
                        cVar2 = new c(aVar.k);
                        aVar.h.c(cVar2);
                        break;
                    }
                    cVar2 = aVar.g.poll();
                    if (cVar2 != null) {
                        break;
                    }
                }
                cVar = cVar2;
            }
            this.h = cVar;
        }

        @Override // v0.a.g.b
        public v0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f.g ? v0.a.m.a.c.INSTANCE : this.h.d(runnable, j, timeUnit, this.f);
        }

        @Override // v0.a.j.b
        public void f() {
            if (this.i.compareAndSet(false, true)) {
                this.f.f();
                a aVar = this.g;
                c cVar = this.h;
                Objects.requireNonNull(aVar);
                cVar.h = System.nanoTime() + aVar.f;
                aVar.g.offer(cVar);
            }
        }
    }

    public static final class c extends d {
        public long h = 0;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new e("RxCachedThreadSchedulerShutdown"));
        g = cVar;
        cVar.f();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        e eVar = new e("RxCachedThreadScheduler", max);
        c = eVar;
        d = new e("RxCachedWorkerPoolEvictor", max);
        a aVar = new a(0, null, eVar);
        h = aVar;
        aVar.h.f();
        Future<?> future = aVar.j;
        if (future != null) {
            future.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.i;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public b() {
        e eVar = c;
        this.a = eVar;
        a aVar = h;
        AtomicReference<a> atomicReference = new AtomicReference<>(aVar);
        this.b = atomicReference;
        a aVar2 = new a(e, f, eVar);
        if (!atomicReference.compareAndSet(aVar, aVar2)) {
            aVar2.h.f();
            Future<?> future = aVar2.j;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = aVar2.i;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    @Override // v0.a.g
    public g.b a() {
        return new C0249b(this.b.get());
    }
}
