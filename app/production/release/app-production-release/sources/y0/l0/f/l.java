package y0.l0.f;

import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import n0.z.c.i;
import y0.a0;
import y0.d0;
import y0.f;
import y0.l0.c;
import y0.l0.k.g;
import y0.s;

public final class l {
    public final h a;
    public final s b;
    public final b c;
    public Object d;
    public d0 e;
    public d f;
    public g g;
    public c h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public final a0 n;
    public final f o;

    public static final class a extends WeakReference<l> {
        public final Object a;

        public a(l lVar, Object obj) {
            super(lVar);
            this.a = obj;
        }
    }

    public static final class b extends z0.b {
        public final /* synthetic */ l l;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(l lVar) {
            this.l = lVar;
        }

        @Override // z0.b
        public void m() {
            this.l.c();
        }
    }

    public l(a0 a0Var, f fVar) {
        this.n = a0Var;
        this.o = fVar;
        this.a = a0Var.g.a;
        this.b = a0Var.j.a(fVar);
        b bVar = new b(this);
        bVar.g((long) a0Var.C, TimeUnit.MILLISECONDS);
        this.c = bVar;
    }

    public final void a(g gVar) {
        if (gVar != null) {
            byte[] bArr = c.a;
            if (this.g == null) {
                this.g = gVar;
                gVar.n.add(new a(this, this.d));
                return;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        i.f("connection");
        throw null;
    }

    public final void b() {
        g.a aVar = g.c;
        this.d = g.a.i("response.body().close()");
        s sVar = this.b;
        f fVar = this.o;
        Objects.requireNonNull(sVar);
        if (fVar == null) {
            i.f("call");
            throw null;
        }
    }

    public final void c() {
        c cVar;
        g gVar;
        Socket socket;
        synchronized (this.a) {
            this.k = true;
            cVar = this.h;
            d dVar = this.f;
            if (dVar != null) {
                byte[] bArr = c.a;
                gVar = dVar.c;
                if (gVar != null) {
                }
            }
            gVar = this.g;
        }
        if (cVar != null) {
            cVar.f.cancel();
        } else if (gVar != null && (socket = gVar.b) != null) {
            c.e(socket);
        }
    }

    public final void d() {
        synchronized (this.a) {
            c cVar = this.h;
            if (cVar != null) {
                cVar.f.cancel();
                cVar.b.e(cVar, true, true, null);
            }
            if (!this.m) {
                this.h = null;
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0049, code lost:
        if (r1 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        return (E) g(r7, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        return r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <E extends java.io.IOException> E e(y0.l0.f.c r4, boolean r5, boolean r6, E r7) {
        /*
            r3 = this;
            y0.l0.f.h r0 = r3.a
            monitor-enter(r0)
            y0.l0.f.c r1 = r3.h     // Catch:{ all -> 0x0050 }
            boolean r4 = n0.z.c.i.a(r4, r1)     // Catch:{ all -> 0x0050 }
            r1 = 1
            r4 = r4 ^ r1
            if (r4 == 0) goto L_0x000f
            monitor-exit(r0)
            return r7
        L_0x000f:
            r4 = 0
            if (r5 == 0) goto L_0x0018
            boolean r5 = r3.i
            r5 = r5 ^ r1
            r3.i = r1
            goto L_0x0019
        L_0x0018:
            r5 = 0
        L_0x0019:
            if (r6 == 0) goto L_0x0022
            boolean r6 = r3.j
            if (r6 != 0) goto L_0x0020
            r5 = 1
        L_0x0020:
            r3.j = r1
        L_0x0022:
            boolean r6 = r3.i
            if (r6 == 0) goto L_0x0047
            boolean r6 = r3.j
            if (r6 == 0) goto L_0x0047
            if (r5 == 0) goto L_0x0047
            y0.l0.f.c r5 = r3.h
            r6 = 0
            if (r5 == 0) goto L_0x0043
            y0.l0.f.g r5 = r5.b()
            if (r5 == 0) goto L_0x003f
            int r2 = r5.k
            int r2 = r2 + r1
            r5.k = r2
            r3.h = r6
            goto L_0x0048
        L_0x003f:
            n0.z.c.i.e()
            throw r6
        L_0x0043:
            n0.z.c.i.e()
            throw r6
        L_0x0047:
            r1 = 0
        L_0x0048:
            monitor-exit(r0)
            if (r1 == 0) goto L_0x004f
            java.io.IOException r7 = r3.g(r7, r4)
        L_0x004f:
            return r7
        L_0x0050:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.f.l.e(y0.l0.f.c, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            z = this.k;
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0014 A[Catch:{ all -> 0x000e }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0097  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <E extends java.io.IOException> E g(E r7, boolean r8) {
        /*
        // Method dump skipped, instructions count: 165
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.f.l.g(java.io.IOException, boolean):java.io.IOException");
    }

    public final IOException h(IOException iOException) {
        synchronized (this.a) {
            this.m = true;
        }
        return g(iOException, false);
    }

    public final Socket i() {
        byte[] bArr = c.a;
        g gVar = this.g;
        if (gVar != null) {
            Iterator<Reference<l>> it = gVar.n.iterator();
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (i.a(it.next().get(), this)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 != -1) {
                g gVar2 = this.g;
                if (gVar2 != null) {
                    gVar2.n.remove(i2);
                    this.g = null;
                    if (gVar2.n.isEmpty()) {
                        gVar2.o = System.nanoTime();
                        h hVar = this.a;
                        Objects.requireNonNull(hVar);
                        byte[] bArr2 = c.a;
                        if (gVar2.i || hVar.f == 0) {
                            hVar.d.remove(gVar2);
                            if (hVar.d.isEmpty()) {
                                hVar.b.a();
                            }
                            z = true;
                        } else {
                            y0.l0.e.b.d(hVar.b, hVar.c, 0, 2);
                        }
                        if (z) {
                            return gVar2.j();
                        }
                    }
                    return null;
                }
                i.e();
                throw null;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        i.e();
        throw null;
    }
}
