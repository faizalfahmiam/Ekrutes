package x0.a.m.g;

import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import x0.a.g;
import x0.a.m.a.d;

public final class a extends g {
    public static final b c;
    public static final e d;
    public static final int e;
    public static final c f;
    public final ThreadFactory a;
    public final AtomicReference<b> b;

    /* renamed from: x0.a.m.g.a$a  reason: collision with other inner class name */
    public static final class C0262a extends g.b {
        public final d f;
        public final x0.a.j.a g;
        public final d h;
        public final c i;
        public volatile boolean j;

        public C0262a(c cVar) {
            this.i = cVar;
            d dVar = new d();
            this.f = dVar;
            x0.a.j.a aVar = new x0.a.j.a();
            this.g = aVar;
            d dVar2 = new d();
            this.h = dVar2;
            dVar2.c(dVar);
            dVar2.c(aVar);
        }

        @Override // x0.a.g.b
        public x0.a.j.b b(Runnable runnable) {
            return this.j ? x0.a.m.a.c.INSTANCE : this.i.d(runnable, 0, TimeUnit.MILLISECONDS, this.f);
        }

        @Override // x0.a.g.b
        public x0.a.j.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
            return this.j ? x0.a.m.a.c.INSTANCE : this.i.d(runnable, j2, timeUnit, this.g);
        }

        @Override // x0.a.j.b
        public void f() {
            if (!this.j) {
                this.j = true;
                this.h.f();
            }
        }
    }

    public static final class b {
        public final int a;
        public final c[] b;
        public long c;

        public b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.a;
            if (i == 0) {
                return a.f;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }
    }

    public static final class c extends d {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        e = availableProcessors;
        c cVar = new c(new e("RxComputationShutdown"));
        f = cVar;
        cVar.f();
        e eVar = new e("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        d = eVar;
        b bVar = new b(0, eVar);
        c = bVar;
        for (c cVar2 : bVar.b) {
            cVar2.f();
        }
    }

    public a() {
        e eVar = d;
        this.a = eVar;
        b bVar = c;
        AtomicReference<b> atomicReference = new AtomicReference<>(bVar);
        this.b = atomicReference;
        b bVar2 = new b(e, eVar);
        if (!atomicReference.compareAndSet(bVar, bVar2)) {
            for (c cVar : bVar2.b) {
                cVar.f();
            }
        }
    }

    @Override // x0.a.g
    public g.b a() {
        return new C0262a(this.b.get().a());
    }

    @Override // x0.a.g
    public x0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        c a2 = this.b.get().a();
        Objects.requireNonNull(a2);
        Objects.requireNonNull(runnable, "run is null");
        f fVar = new f(runnable);
        if (j <= 0) {
            try {
                future = a2.f.submit(fVar);
            } catch (RejectedExecutionException e2) {
                o0.k.a.a.l2(e2);
                return x0.a.m.a.c.INSTANCE;
            }
        } else {
            future = a2.f.schedule(fVar, j, timeUnit);
        }
        fVar.a(future);
        return fVar;
    }
}
