package x0.a.n;

import x0.a.f;
import x0.a.j.b;
import x0.a.m.h.c;

public final class a<T> implements f<T>, b {
    public final f<? super T> f;
    public b g;
    public boolean h;
    public x0.a.m.h.a<Object> i;
    public volatile boolean j;

    public a(f<? super T> fVar) {
        this.f = fVar;
    }

    @Override // x0.a.f
    public void a() {
        if (!this.j) {
            synchronized (this) {
                if (!this.j) {
                    if (this.h) {
                        x0.a.m.h.a<Object> aVar = this.i;
                        if (aVar == null) {
                            aVar = new x0.a.m.h.a<>(4);
                            this.i = aVar;
                        }
                        aVar.a(c.COMPLETE);
                        return;
                    }
                    this.j = true;
                    this.h = true;
                    this.f.a();
                }
            }
        }
    }

    @Override // x0.a.f
    public void b(b bVar) {
        if (x0.a.m.a.b.n(this.g, bVar)) {
            this.g = bVar;
            this.f.b(this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        if (r1 == false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0035, code lost:
        o0.k.a.a.l2(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0038, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0039, code lost:
        r3.f.c(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003e, code lost:
        return;
     */
    @Override // x0.a.f
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(java.lang.Throwable r4) {
        /*
            r3 = this;
            boolean r0 = r3.j
            if (r0 == 0) goto L_0x0008
            o0.k.a.a.l2(r4)
            return
        L_0x0008:
            monitor-enter(r3)
            boolean r0 = r3.j     // Catch:{ all -> 0x003f }
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0011
            r1 = 1
            goto L_0x0032
        L_0x0011:
            boolean r0 = r3.h     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x002e
            r3.j = r2     // Catch:{ all -> 0x003f }
            x0.a.m.h.a<java.lang.Object> r0 = r3.i     // Catch:{ all -> 0x003f }
            if (r0 != 0) goto L_0x0023
            x0.a.m.h.a r0 = new x0.a.m.h.a     // Catch:{ all -> 0x003f }
            r2 = 4
            r0.<init>(r2)     // Catch:{ all -> 0x003f }
            r3.i = r0     // Catch:{ all -> 0x003f }
        L_0x0023:
            x0.a.m.h.c$b r2 = new x0.a.m.h.c$b     // Catch:{ all -> 0x003f }
            r2.<init>(r4)     // Catch:{ all -> 0x003f }
            java.lang.Object[] r4 = r0.a     // Catch:{ all -> 0x003f }
            r4[r1] = r2     // Catch:{ all -> 0x003f }
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            return
        L_0x002e:
            r3.j = r2     // Catch:{ all -> 0x003f }
            r3.h = r2     // Catch:{ all -> 0x003f }
        L_0x0032:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            if (r1 == 0) goto L_0x0039
            o0.k.a.a.l2(r4)
            return
        L_0x0039:
            x0.a.f<? super T> r0 = r3.f
            r0.c(r4)
            return
        L_0x003f:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.a.n.a.c(java.lang.Throwable):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0037, code lost:
        r8.f.d(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003c, code lost:
        monitor-enter(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r9 = r8.i;
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0040, code lost:
        if (r9 != null) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0042, code lost:
        r8.h = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0044, code lost:
        monitor-exit(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0046, code lost:
        r8.i = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0049, code lost:
        monitor-exit(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x004a, code lost:
        r4 = r8.f;
        r9 = r9.a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x004e, code lost:
        if (r9 == null) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0050, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0051, code lost:
        if (r5 >= 4) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0053, code lost:
        r6 = r9[r5];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0055, code lost:
        if (r6 != null) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x005a, code lost:
        if (r6 != x0.a.m.h.c.f) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x005c, code lost:
        r4.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0062, code lost:
        if ((r6 instanceof x0.a.m.h.c.b) == false) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0064, code lost:
        r4.c(((x0.a.m.h.c.b) r6).f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x006b, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x006f, code lost:
        if ((r6 instanceof x0.a.m.h.c.a) == false) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0071, code lost:
        r6 = (x0.a.m.h.c.a) r6;
        r4.b(null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0077, code lost:
        r4.d(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x007a, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x007b, code lost:
        if (r6 == false) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x007d, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x007f, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0082, code lost:
        r9 = r9[4];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0087, code lost:
        if (r2 == false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
        return;
     */
    @Override // x0.a.f
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(T r9) {
        /*
        // Method dump skipped, instructions count: 144
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.a.n.a.d(java.lang.Object):void");
    }

    @Override // x0.a.j.b
    public void f() {
        this.g.f();
    }
}
