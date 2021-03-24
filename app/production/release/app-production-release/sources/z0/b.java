package z0;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import n0.z.c.f;
import n0.z.c.i;

public class b extends a0 {
    public static final long h;
    public static final long i;
    public static b j;
    public static final a k = new a(null);
    public boolean e;
    public b f;
    public long g;

    public static final class a {
        public a(f fVar) {
        }

        public final b a() {
            b bVar = b.j;
            if (bVar != null) {
                b bVar2 = bVar.f;
                long nanoTime = System.nanoTime();
                if (bVar2 == null) {
                    b.class.wait(b.h);
                    b bVar3 = b.j;
                    if (bVar3 == null) {
                        i.e();
                        throw null;
                    } else if (bVar3.f != null || System.nanoTime() - nanoTime < b.i) {
                        return null;
                    } else {
                        return b.j;
                    }
                } else {
                    long j = bVar2.g - nanoTime;
                    if (j > 0) {
                        long j2 = j / 1000000;
                        b.class.wait(j2, (int) (j - (1000000 * j2)));
                        return null;
                    }
                    b bVar4 = b.j;
                    if (bVar4 != null) {
                        bVar4.f = bVar2.f;
                        bVar2.f = null;
                        return bVar2;
                    }
                    i.e();
                    throw null;
                }
            } else {
                i.e();
                throw null;
            }
        }
    }

    /* renamed from: z0.b$b  reason: collision with other inner class name */
    public static final class C0266b extends Thread {
        public C0266b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0013, code lost:
            if (r1 == null) goto L_0x0000;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
            r1.m();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r3 = this;
            L_0x0000:
                java.lang.Class<z0.b> r0 = z0.b.class
                monitor-enter(r0)     // Catch:{ InterruptedException -> 0x0000 }
                z0.b$a r1 = z0.b.k     // Catch:{ all -> 0x0019 }
                z0.b r1 = r1.a()     // Catch:{ all -> 0x0019 }
                z0.b r2 = z0.b.j     // Catch:{ all -> 0x0019 }
                if (r1 != r2) goto L_0x0012
                r1 = 0
                z0.b.j = r1     // Catch:{ all -> 0x0019 }
                monitor-exit(r0)
                return
            L_0x0012:
                monitor-exit(r0)
                if (r1 == 0) goto L_0x0000
                r1.m()
                goto L_0x0000
            L_0x0019:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: z0.b.C0266b.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60);
        h = millis;
        i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x004e A[LOOP:0: B:22:0x004e->B:27:0x005a, LOOP_START, PHI: r0 
      PHI: (r0v8 z0.b) = (r0v6 z0.b), (r0v9 z0.b) binds: [B:21:0x004c, B:27:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0069  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
        // Method dump skipped, instructions count: 131
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.b.h():void");
    }

    public final boolean i() {
        boolean z = false;
        if (!this.e) {
            return false;
        }
        this.e = false;
        synchronized (b.class) {
            b bVar = j;
            while (true) {
                if (bVar == null) {
                    z = true;
                    break;
                }
                b bVar2 = bVar.f;
                if (bVar2 == this) {
                    bVar.f = this.f;
                    this.f = null;
                    break;
                }
                bVar = bVar2;
            }
        }
        return z;
    }

    public final IOException j(IOException iOException) {
        return !i() ? iOException : l(iOException);
    }

    public final void k(boolean z) {
        if (i() && z) {
            throw l(null);
        }
    }

    public IOException l(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void m() {
    }
}
