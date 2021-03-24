package v0.a.m.g;

import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import v0.a.g;
import v0.a.m.e.b.k;

public final class j extends g {
    public static final j a = new j();

    public static final class a implements Runnable {
        public final Runnable f;
        public final c g;
        public final long h;

        public a(Runnable runnable, c cVar, long j) {
            this.f = runnable;
            this.g = cVar;
            this.h = j;
        }

        public void run() {
            if (!this.g.i) {
                long a = this.g.a(TimeUnit.MILLISECONDS);
                long j = this.h;
                if (j > a) {
                    try {
                        Thread.sleep(j - a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        m0.k.a.a.l2(e);
                        return;
                    }
                }
                if (!this.g.i) {
                    this.f.run();
                }
            }
        }
    }

    public static final class b implements Comparable<b> {
        public final Runnable f;
        public final long g;
        public final int h;
        public volatile boolean i;

        public b(Runnable runnable, Long l, int i2) {
            this.f = runnable;
            this.g = l.longValue();
            this.h = i2;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            b bVar2 = bVar;
            int i2 = 0;
            int i3 = (this.g > bVar2.g ? 1 : (this.g == bVar2.g ? 0 : -1));
            int i4 = i3 < 0 ? -1 : i3 > 0 ? 1 : 0;
            if (i4 != 0) {
                return i4;
            }
            int i5 = this.h;
            int i6 = bVar2.h;
            if (i5 < i6) {
                i2 = -1;
            } else if (i5 > i6) {
                i2 = 1;
            }
            return i2;
        }
    }

    public static final class c extends g.b implements v0.a.j.b {
        public final PriorityBlockingQueue<b> f = new PriorityBlockingQueue<>();
        public final AtomicInteger g = new AtomicInteger();
        public final AtomicInteger h = new AtomicInteger();
        public volatile boolean i;

        public final class a implements Runnable {
            public final b f;

            public a(b bVar) {
                this.f = bVar;
            }

            public void run() {
                this.f.i = true;
                c.this.f.remove(this.f);
            }
        }

        @Override // v0.a.g.b
        public v0.a.j.b b(Runnable runnable) {
            return d(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // v0.a.g.b
        public v0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j) + a(TimeUnit.MILLISECONDS);
            return d(new a(runnable, this, millis), millis);
        }

        public v0.a.j.b d(Runnable runnable, long j) {
            v0.a.m.a.c cVar = v0.a.m.a.c.INSTANCE;
            if (this.i) {
                return cVar;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.h.incrementAndGet());
            this.f.add(bVar);
            if (this.g.getAndIncrement() != 0) {
                return new v0.a.j.c(new a(bVar));
            }
            int i2 = 1;
            while (!this.i) {
                b poll = this.f.poll();
                if (poll == null) {
                    i2 = this.g.addAndGet(-i2);
                    if (i2 == 0) {
                        return cVar;
                    }
                } else if (!poll.i) {
                    poll.f.run();
                }
            }
            this.f.clear();
            return cVar;
        }

        @Override // v0.a.j.b
        public void f() {
            this.i = true;
        }
    }

    @Override // v0.a.g
    public g.b a() {
        return new c();
    }

    @Override // v0.a.g
    public v0.a.j.b b(Runnable runnable) {
        ((k.b) runnable).run();
        return v0.a.m.a.c.INSTANCE;
    }

    @Override // v0.a.g
    public v0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            Objects.requireNonNull(runnable, "run is null");
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            m0.k.a.a.l2(e);
        }
        return v0.a.m.a.c.INSTANCE;
    }
}
