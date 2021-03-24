package v0.a;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import v0.a.m.g.d;

public abstract class g {

    public static final class a implements v0.a.j.b, Runnable {
        public final Runnable f;
        public final b g;
        public Thread h;

        public a(Runnable runnable, b bVar) {
            this.f = runnable;
            this.g = bVar;
        }

        @Override // v0.a.j.b
        public void f() {
            if (this.h == Thread.currentThread()) {
                b bVar = this.g;
                if (bVar instanceof d) {
                    d dVar = (d) bVar;
                    if (!dVar.g) {
                        dVar.g = true;
                        dVar.f.shutdown();
                        return;
                    }
                    return;
                }
            }
            this.g.f();
        }

        public void run() {
            this.h = Thread.currentThread();
            try {
                this.f.run();
            } finally {
                f();
                this.h = null;
            }
        }
    }

    public static abstract class b implements v0.a.j.b {
        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public v0.a.j.b b(Runnable runnable) {
            return c(runnable, 0, TimeUnit.NANOSECONDS);
        }

        public abstract v0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit);
    }

    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());
    }

    public abstract b a();

    public v0.a.j.b b(Runnable runnable) {
        return c(runnable, 0, TimeUnit.NANOSECONDS);
    }

    public v0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        b a2 = a();
        Objects.requireNonNull(runnable, "run is null");
        a aVar = new a(runnable, a2);
        a2.c(aVar, j, timeUnit);
        return aVar;
    }
}
