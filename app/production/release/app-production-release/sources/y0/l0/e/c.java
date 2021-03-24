package y0.l0.e;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import n0.z.c.f;
import n0.z.c.i;

public final class c {
    public static final c h = new c(new C0258c(new y0.l0.b("OkHttp TaskRunner", true)));
    public static final Logger i;
    public static final b j = new b(null);
    public int a = 10000;
    public boolean b;
    public long c;
    public final List<b> d = new ArrayList();
    public final List<b> e = new ArrayList();
    public final Runnable f = new d(this);
    public final a g;

    public interface a {
        void a(c cVar);

        void b(c cVar, long j);

        long c();

        void execute(Runnable runnable);
    }

    public static final class b {
        public b(f fVar) {
        }
    }

    /* renamed from: y0.l0.e.c$c  reason: collision with other inner class name */
    public static final class C0258c implements a {
        public final ThreadPoolExecutor a;

        public C0258c(ThreadFactory threadFactory) {
            this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // y0.l0.e.c.a
        public void a(c cVar) {
            cVar.notify();
        }

        @Override // y0.l0.e.c.a
        public void b(c cVar, long j) {
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                cVar.wait(j2, (int) j3);
            }
        }

        @Override // y0.l0.e.c.a
        public long c() {
            return System.nanoTime();
        }

        @Override // y0.l0.e.c.a
        public void execute(Runnable runnable) {
            if (runnable != null) {
                this.a.execute(runnable);
            } else {
                i.f("runnable");
                throw null;
            }
        }
    }

    public static final class d implements Runnable {
        public final /* synthetic */ c f;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d(c cVar) {
            this.f = cVar;
        }

        public void run() {
            a c;
            while (true) {
                synchronized (this.f) {
                    c = this.f.c();
                }
                if (c != null) {
                    b bVar = c.a;
                    if (bVar != null) {
                        long j = -1;
                        b bVar2 = c.j;
                        boolean isLoggable = c.i.isLoggable(Level.FINE);
                        if (isLoggable) {
                            j = bVar.e.g.c();
                            n0.a.a.a.u0.m.o1.c.b(c, bVar, "starting");
                        }
                        try {
                            c.a(this.f, c);
                            if (isLoggable) {
                                long c2 = bVar.e.g.c() - j;
                                StringBuilder s = m0.b.a.a.a.s("finished run in ");
                                s.append(n0.a.a.a.u0.m.o1.c.B(c2));
                                n0.a.a.a.u0.m.o1.c.b(c, bVar, s.toString());
                            }
                        } catch (Throwable th) {
                            if (isLoggable) {
                                long c3 = bVar.e.g.c() - j;
                                StringBuilder s2 = m0.b.a.a.a.s("failed a run in ");
                                s2.append(n0.a.a.a.u0.m.o1.c.B(c3));
                                n0.a.a.a.u0.m.o1.c.b(c, bVar, s2.toString());
                            }
                            throw th;
                        }
                    } else {
                        i.e();
                        throw null;
                    }
                } else {
                    return;
                }
            }
        }
    }

    static {
        byte[] bArr = y0.l0.c.a;
        Logger logger = Logger.getLogger(c.class.getName());
        i.b(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        i = logger;
    }

    public c(a aVar) {
        this.g = aVar;
    }

    public static final void a(c cVar, a aVar) {
        Objects.requireNonNull(cVar);
        byte[] bArr = y0.l0.c.a;
        Thread currentThread = Thread.currentThread();
        i.b(currentThread, "currentThread");
        String name = currentThread.getName();
        currentThread.setName(aVar.c);
        try {
            long a2 = aVar.a();
            synchronized (cVar) {
                cVar.b(aVar, a2);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (cVar) {
                cVar.b(aVar, -1);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(a aVar, long j2) {
        byte[] bArr = y0.l0.c.a;
        b bVar = aVar.a;
        if (bVar != null) {
            if (bVar.b == aVar) {
                boolean z = bVar.d;
                bVar.d = false;
                bVar.b = null;
                this.d.remove(bVar);
                if (j2 != -1 && !z && !bVar.a) {
                    bVar.e(aVar, j2, true);
                }
                if (!bVar.c.isEmpty()) {
                    this.e.add(bVar);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        i.e();
        throw null;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:38:0x00a6 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final y0.l0.e.a c() {
        /*
        // Method dump skipped, instructions count: 173
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.e.c.c():y0.l0.e.a");
    }

    public final void d() {
        for (int size = this.d.size() - 1; size >= 0; size--) {
            this.e.get(size).b();
        }
        for (int size2 = this.e.size() - 1; size2 >= 0; size2--) {
            b bVar = this.e.get(size2);
            bVar.b();
            if (bVar.c.isEmpty()) {
                this.e.remove(size2);
            }
        }
    }

    public final void e(b bVar) {
        byte[] bArr = y0.l0.c.a;
        if (bVar.b == null) {
            if (!bVar.c.isEmpty()) {
                List<b> list = this.e;
                if (list == null) {
                    i.f("$this$addIfAbsent");
                    throw null;
                } else if (!list.contains(bVar)) {
                    list.add(bVar);
                }
            } else {
                this.e.remove(bVar);
            }
        }
        if (this.b) {
            this.g.a(this);
        } else {
            this.g.execute(this.f);
        }
    }

    public final b f() {
        int i2;
        synchronized (this) {
            i2 = this.a;
            this.a = i2 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i2);
        return new b(this, sb.toString());
    }
}
