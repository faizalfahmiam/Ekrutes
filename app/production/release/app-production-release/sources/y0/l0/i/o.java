package y0.l0.i;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import n0.q;
import n0.z.c.i;
import y0.v;
import z0.a0;
import z0.f;
import z0.x;
import z0.z;

public final class o {
    public long a;
    public long b;
    public long c;
    public long d;
    public final ArrayDeque<v> e;
    public boolean f;
    public final b g;
    public final a h;
    public final c i;
    public final c j;
    public b k;
    public IOException l;
    public final int m;
    public final f n;

    public final class a implements x {
        public final f f = new f();
        public boolean g;
        public boolean h;

        public a(boolean z) {
            this.h = z;
        }

        /* JADX INFO: finally extract failed */
        public final void a(boolean z) {
            long min;
            boolean z2;
            synchronized (o.this) {
                o.this.j.h();
                while (true) {
                    try {
                        o oVar = o.this;
                        if (oVar.c < oVar.d || this.h || this.g || oVar.f() != null) {
                            o.this.j.n();
                            o.this.b();
                            o oVar2 = o.this;
                            min = Math.min(oVar2.d - oVar2.c, this.f.g);
                            o oVar3 = o.this;
                            oVar3.c += min;
                        } else {
                            o.this.l();
                        }
                    } catch (Throwable th) {
                        o.this.j.n();
                        throw th;
                    }
                }
                o.this.j.n();
                o.this.b();
                o oVar22 = o.this;
                min = Math.min(oVar22.d - oVar22.c, this.f.g);
                o oVar32 = o.this;
                oVar32.c += min;
                z2 = z && min == this.f.g && oVar32.f() == null;
            }
            o.this.j.h();
            try {
                o oVar4 = o.this;
                oVar4.n.u(oVar4.m, z2, this.f, min);
            } finally {
                o.this.j.n();
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0019, code lost:
            r0 = r14.i;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x001f, code lost:
            if (r0.h.h != false) goto L_0x0047;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
            if (r14.f.g <= 0) goto L_0x002c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
            r2 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x002c, code lost:
            if (r2 == false) goto L_0x003a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
            if (r14.f.g <= 0) goto L_0x0047;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0036, code lost:
            a(true);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
            if (r1 == false) goto L_0x0047;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x003c, code lost:
            r0.n.u(r0.m, true, null, 0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0047, code lost:
            r0 = r14.i;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0049, code lost:
            monitor-enter(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
            r14.g = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x004c, code lost:
            monitor-exit(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x004d, code lost:
            r14.i.n.E.flush();
            r14.i.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x005b, code lost:
            return;
         */
        @Override // java.io.Closeable, z0.x, java.lang.AutoCloseable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void close() {
            /*
                r14 = this;
                y0.l0.i.o r0 = y0.l0.i.o.this
                byte[] r1 = y0.l0.c.a
                monitor-enter(r0)
                boolean r1 = r14.g     // Catch:{ all -> 0x005f }
                if (r1 == 0) goto L_0x000b
                monitor-exit(r0)
                return
            L_0x000b:
                y0.l0.i.o r1 = y0.l0.i.o.this
                y0.l0.i.b r1 = r1.f()
                r2 = 0
                r3 = 1
                if (r1 != 0) goto L_0x0017
                r1 = 1
                goto L_0x0018
            L_0x0017:
                r1 = 0
            L_0x0018:
                monitor-exit(r0)
                y0.l0.i.o r0 = y0.l0.i.o.this
                y0.l0.i.o$a r4 = r0.h
                boolean r4 = r4.h
                if (r4 != 0) goto L_0x0047
                z0.f r4 = r14.f
                long r4 = r4.g
                r6 = 0
                int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r8 <= 0) goto L_0x002c
                r2 = 1
            L_0x002c:
                if (r2 == 0) goto L_0x003a
            L_0x002e:
                z0.f r0 = r14.f
                long r0 = r0.g
                int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
                if (r2 <= 0) goto L_0x0047
                r14.a(r3)
                goto L_0x002e
            L_0x003a:
                if (r1 == 0) goto L_0x0047
                y0.l0.i.f r8 = r0.n
                int r9 = r0.m
                r10 = 1
                r11 = 0
                r12 = 0
                r8.u(r9, r10, r11, r12)
            L_0x0047:
                y0.l0.i.o r0 = y0.l0.i.o.this
                monitor-enter(r0)
                r14.g = r3     // Catch:{ all -> 0x005c }
                monitor-exit(r0)
                y0.l0.i.o r0 = y0.l0.i.o.this
                y0.l0.i.f r0 = r0.n
                y0.l0.i.p r0 = r0.E
                r0.flush()
                y0.l0.i.o r0 = y0.l0.i.o.this
                r0.a()
                return
            L_0x005c:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            L_0x005f:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: y0.l0.i.o.a.close():void");
        }

        @Override // z0.x
        public a0 d() {
            return o.this.j;
        }

        @Override // z0.x, java.io.Flushable
        public void flush() {
            o oVar = o.this;
            byte[] bArr = y0.l0.c.a;
            synchronized (oVar) {
                o.this.b();
            }
            while (this.f.g > 0) {
                a(false);
                o.this.n.E.flush();
            }
        }

        @Override // z0.x
        public void k(f fVar, long j) {
            if (fVar != null) {
                byte[] bArr = y0.l0.c.a;
                this.f.k(fVar, j);
                while (this.f.g >= 16384) {
                    a(false);
                }
                return;
            }
            i.f("source");
            throw null;
        }
    }

    public final class b implements z {
        public final f f = new f();
        public final f g = new f();
        public boolean h;
        public final long i;
        public boolean j;

        public b(long j2, boolean z) {
            this.i = j2;
            this.j = z;
        }

        @Override // z0.z
        public long H(f fVar, long j2) {
            long j3;
            boolean z;
            long j4;
            Throwable th = null;
            if (fVar != null) {
                long j5 = 0;
                if (j2 >= 0) {
                    while (true) {
                        synchronized (o.this) {
                            o.this.i.h();
                            try {
                                if (o.this.f() != null) {
                                    Throwable th2 = o.this.l;
                                    if (th2 == null) {
                                        b f2 = o.this.f();
                                        if (f2 != null) {
                                            th2 = new u(f2);
                                        } else {
                                            i.e();
                                            throw th;
                                        }
                                    }
                                    th = th2;
                                }
                                if (!this.h) {
                                    f fVar2 = this.g;
                                    long j6 = fVar2.g;
                                    if (j6 > j5) {
                                        j4 = fVar2.H(fVar, Math.min(j2, j6));
                                        o oVar = o.this;
                                        long j7 = oVar.a + j4;
                                        oVar.a = j7;
                                        long j8 = j7 - oVar.b;
                                        if (th == null && j8 >= ((long) (oVar.n.x.a() / 2))) {
                                            o oVar2 = o.this;
                                            oVar2.n.U(oVar2.m, j8);
                                            o oVar3 = o.this;
                                            oVar3.b = oVar3.a;
                                        }
                                    } else if (this.j || th != null) {
                                        j4 = -1;
                                    } else {
                                        o.this.l();
                                        z = true;
                                        j3 = -1;
                                    }
                                    j3 = j4;
                                    z = false;
                                } else {
                                    throw new IOException("stream closed");
                                }
                            } finally {
                                o.this.i.n();
                            }
                        }
                        if (z) {
                            th = null;
                            j5 = 0;
                        } else if (j3 != -1) {
                            a(j3);
                            return j3;
                        } else if (th == null) {
                            return -1;
                        } else {
                            throw th;
                        }
                    }
                } else {
                    throw new IllegalArgumentException(m0.b.a.a.a.e("byteCount < 0: ", j2).toString());
                }
            } else {
                i.f("sink");
                throw null;
            }
        }

        public final void a(long j2) {
            o oVar = o.this;
            byte[] bArr = y0.l0.c.a;
            oVar.n.l(j2);
        }

        @Override // java.io.Closeable, z0.z, java.lang.AutoCloseable
        public void close() {
            long j2;
            synchronized (o.this) {
                this.h = true;
                f fVar = this.g;
                j2 = fVar.g;
                fVar.b(j2);
                o oVar = o.this;
                if (oVar != null) {
                    oVar.notifyAll();
                } else {
                    throw new q("null cannot be cast to non-null type java.lang.Object");
                }
            }
            if (j2 > 0) {
                a(j2);
            }
            o.this.a();
        }

        @Override // z0.z
        public a0 d() {
            return o.this.i;
        }
    }

    public final class c extends z0.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // z0.b
        public IOException l(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // z0.b
        public void m() {
            o.this.e(b.l);
            f fVar = o.this.n;
            synchronized (fVar) {
                long j = fVar.u;
                long j2 = fVar.t;
                if (j >= j2) {
                    fVar.t = j2 + 1;
                    fVar.w = System.nanoTime() + ((long) 1000000000);
                    y0.l0.e.b bVar = fVar.n;
                    String l2 = m0.b.a.a.a.l(new StringBuilder(), fVar.i, " ping");
                    bVar.c(new l(l2, true, l2, true, fVar), 0);
                }
            }
        }

        public final void n() {
            if (i()) {
                throw l(null);
            }
        }
    }

    public o(int i2, f fVar, boolean z, boolean z2, v vVar) {
        if (fVar != null) {
            this.m = i2;
            this.n = fVar;
            this.d = (long) fVar.y.a();
            ArrayDeque<v> arrayDeque = new ArrayDeque<>();
            this.e = arrayDeque;
            this.g = new b((long) fVar.x.a(), z2);
            this.h = new a(z);
            this.i = new c();
            this.j = new c();
            if (vVar != null) {
                if (!h()) {
                    arrayDeque.add(vVar);
                    return;
                }
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            } else if (!h()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            i.f("connection");
            throw null;
        }
    }

    public final void a() {
        boolean z;
        boolean i2;
        byte[] bArr = y0.l0.c.a;
        synchronized (this) {
            b bVar = this.g;
            if (!bVar.j && bVar.h) {
                a aVar = this.h;
                if (aVar.h || aVar.g) {
                    z = true;
                    i2 = i();
                }
            }
            z = false;
            i2 = i();
        }
        if (z) {
            c(b.l, null);
        } else if (!i2) {
            this.n.h(this.m);
        }
    }

    public final void b() {
        a aVar = this.h;
        if (aVar.g) {
            throw new IOException("stream closed");
        } else if (aVar.h) {
            throw new IOException("stream finished");
        } else if (this.k != null) {
            Throwable th = this.l;
            if (th == null) {
                b bVar = this.k;
                if (bVar == null) {
                    i.e();
                    throw null;
                }
                th = new u(bVar);
            }
            throw th;
        }
    }

    public final void c(b bVar, IOException iOException) {
        if (d(bVar, iOException)) {
            f fVar = this.n;
            fVar.E.u(this.m, bVar);
        }
    }

    public final boolean d(b bVar, IOException iOException) {
        byte[] bArr = y0.l0.c.a;
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.g.j && this.h.h) {
                return false;
            }
            this.k = bVar;
            this.l = iOException;
            notifyAll();
            this.n.h(this.m);
            return true;
        }
    }

    public final void e(b bVar) {
        if (d(bVar, null)) {
            this.n.N(this.m, bVar);
        }
    }

    public final synchronized b f() {
        return this.k;
    }

    public final x g() {
        synchronized (this) {
            if (!(this.f || h())) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.h;
    }

    public final boolean h() {
        return this.n.f == ((this.m & 1) == 1);
    }

    public final synchronized boolean i() {
        if (this.k != null) {
            return false;
        }
        b bVar = this.g;
        if (bVar.j || bVar.h) {
            a aVar = this.h;
            if ((aVar.h || aVar.g) && this.f) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(y0.v r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            if (r3 == 0) goto L_0x0037
            byte[] r0 = y0.l0.c.a
            monitor-enter(r2)
            boolean r0 = r2.f     // Catch:{ all -> 0x0034 }
            r1 = 1
            if (r0 == 0) goto L_0x0015
            if (r4 != 0) goto L_0x000f
            goto L_0x0015
        L_0x000f:
            y0.l0.i.o$b r3 = r2.g     // Catch:{ all -> 0x0034 }
            java.util.Objects.requireNonNull(r3)     // Catch:{ all -> 0x0034 }
            goto L_0x001c
        L_0x0015:
            r2.f = r1     // Catch:{ all -> 0x0034 }
            java.util.ArrayDeque<y0.v> r0 = r2.e     // Catch:{ all -> 0x0034 }
            r0.add(r3)     // Catch:{ all -> 0x0034 }
        L_0x001c:
            if (r4 == 0) goto L_0x0022
            y0.l0.i.o$b r3 = r2.g     // Catch:{ all -> 0x0034 }
            r3.j = r1     // Catch:{ all -> 0x0034 }
        L_0x0022:
            boolean r3 = r2.i()     // Catch:{ all -> 0x0034 }
            r2.notifyAll()     // Catch:{ all -> 0x0034 }
            monitor-exit(r2)
            if (r3 != 0) goto L_0x0033
            y0.l0.i.f r3 = r2.n
            int r4 = r2.m
            r3.h(r4)
        L_0x0033:
            return
        L_0x0034:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        L_0x0037:
            n0.z.c.i.f(r0)
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.i.o.j(y0.v, boolean):void");
    }

    public final synchronized void k(b bVar) {
        if (this.k == null) {
            this.k = bVar;
            notifyAll();
        }
    }

    public final void l() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
