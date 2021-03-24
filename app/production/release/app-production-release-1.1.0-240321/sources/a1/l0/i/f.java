package a1.l0.i;

import a1.l0.i.n;
import a1.l0.i.o;
import a1.l0.k.g;
import b1.h;
import b1.i;
import b1.j;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p0.q;

public final class f implements Closeable {
    public static final t H;
    public static final f I = null;
    public long A;
    public long B;
    public long C;
    public final Socket D;
    public final p E;
    public final d F;
    public final Set<Integer> G;
    public final boolean f;
    public final c g;
    public final Map<Integer, o> h = new LinkedHashMap();
    public final String i;
    public int j;
    public int k;
    public boolean l;
    public final a1.l0.e.c m;
    public final a1.l0.e.b n;
    public final a1.l0.e.b o;
    public final a1.l0.e.b p;
    public final s q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public final t x;
    public t y;
    public long z;

    public static final class a extends a1.l0.e.a {
        public final /* synthetic */ f e;
        public final /* synthetic */ long f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, f fVar, long j) {
            super(str2, true);
            this.e = fVar;
            this.f = j;
        }

        @Override // a1.l0.e.a
        public long a() {
            f fVar;
            boolean z;
            synchronized (this.e) {
                fVar = this.e;
                long j = fVar.s;
                long j2 = fVar.r;
                if (j < j2) {
                    z = true;
                } else {
                    fVar.r = j2 + 1;
                    z = false;
                }
            }
            if (z) {
                b bVar = b.h;
                fVar.a(bVar, bVar, null);
                return -1;
            }
            fVar.D(false, 1, 0);
            return this.f;
        }
    }

    public static final class b {
        public Socket a;
        public String b;
        public i c;
        public h d;
        public c e;
        public s f;
        public int g;
        public boolean h;
        public final a1.l0.e.c i;

        public b(boolean z, a1.l0.e.c cVar) {
            if (cVar != null) {
                this.h = z;
                this.i = cVar;
                this.e = c.a;
                this.f = s.a;
                return;
            }
            p0.z.c.i.f("taskRunner");
            throw null;
        }
    }

    public static abstract class c {
        public static final c a = new a();

        public static final class a extends c {
            @Override // a1.l0.i.f.c
            public void b(o oVar) {
                if (oVar != null) {
                    oVar.c(b.k, null);
                } else {
                    p0.z.c.i.f("stream");
                    throw null;
                }
            }
        }

        public void a(f fVar, t tVar) {
            if (fVar == null) {
                p0.z.c.i.f("connection");
                throw null;
            } else if (tVar == null) {
                p0.z.c.i.f("settings");
                throw null;
            }
        }

        public abstract void b(o oVar);
    }

    public final class d implements Runnable, n.b {
        public final n f;

        public static final class a extends a1.l0.e.a {
            public final /* synthetic */ o e;
            public final /* synthetic */ d f;
            public final /* synthetic */ List g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z, String str2, boolean z2, o oVar, d dVar, o oVar2, int i, List list, boolean z3) {
                super(str2, z2);
                this.e = oVar;
                this.f = dVar;
                this.g = list;
            }

            @Override // a1.l0.e.a
            public long a() {
                try {
                    f.this.g.b(this.e);
                    return -1;
                } catch (IOException e2) {
                    g.a aVar = g.c;
                    g gVar = g.a;
                    StringBuilder s = o0.b.a.a.a.s("Http2Connection.Listener failure for ");
                    s.append(f.this.i);
                    gVar.k(s.toString(), 4, e2);
                    try {
                        this.e.c(b.h, e2);
                        return -1;
                    } catch (IOException unused) {
                        return -1;
                    }
                }
            }
        }

        public static final class b extends a1.l0.e.a {
            public final /* synthetic */ d e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z, String str2, boolean z2, d dVar, int i, int i2) {
                super(str2, z2);
                this.e = dVar;
                this.f = i;
                this.g = i2;
            }

            @Override // a1.l0.e.a
            public long a() {
                f.this.D(true, this.f, this.g);
                return -1;
            }
        }

        public static final class c extends a1.l0.e.a {
            public final /* synthetic */ d e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ t g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z, String str2, boolean z2, d dVar, boolean z3, t tVar) {
                super(str2, z2);
                this.e = dVar;
                this.f = z3;
                this.g = tVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:25:0x0082 A[Catch:{ all -> 0x0111 }] */
            /* JADX WARNING: Removed duplicated region for block: B:54:0x0104  */
            @Override // a1.l0.e.a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public long a() {
                /*
                // Method dump skipped, instructions count: 292
                */
                throw new UnsupportedOperationException("Method not decompiled: a1.l0.i.f.d.c.a():long");
            }
        }

        public d(n nVar) {
            this.f = nVar;
        }

        @Override // a1.l0.i.n.b
        public void a() {
        }

        @Override // a1.l0.i.n.b
        public void b(boolean z, t tVar) {
            a1.l0.e.b bVar = f.this.n;
            String l = o0.b.a.a.a.l(new StringBuilder(), f.this.i, " applyAndAckSettings");
            bVar.c(new c(l, true, l, true, this, z, tVar), 0);
        }

        @Override // a1.l0.i.n.b
        public void c(boolean z, int i, i iVar, int i2) {
            boolean z2;
            boolean z3;
            long j;
            if (iVar == null) {
                p0.z.c.i.f("source");
                throw null;
            } else if (f.this.g(i)) {
                f fVar = f.this;
                Objects.requireNonNull(fVar);
                b1.f fVar2 = new b1.f();
                long j2 = (long) i2;
                iVar.M(j2);
                iVar.H(fVar2, j2);
                String str = fVar.i + '[' + i + "] onData";
                fVar.o.c(new h(str, true, str, true, fVar, i, fVar2, i2, z), 0);
            } else {
                o f2 = f.this.f(i);
                if (f2 == null) {
                    f.this.N(i, b.h);
                    long j3 = (long) i2;
                    f.this.l(j3);
                    iVar.b(j3);
                    return;
                }
                byte[] bArr = a1.l0.c.a;
                o.b bVar = f2.g;
                long j4 = (long) i2;
                Objects.requireNonNull(bVar);
                while (true) {
                    boolean z4 = true;
                    if (j4 <= 0) {
                        break;
                    }
                    synchronized (o.this) {
                        z2 = bVar.j;
                        z3 = bVar.g.g + j4 > bVar.i;
                    }
                    if (z3) {
                        iVar.b(j4);
                        o.this.e(b.j);
                        break;
                    } else if (z2) {
                        iVar.b(j4);
                        break;
                    } else {
                        long H = iVar.H(bVar.f, j4);
                        if (H != -1) {
                            j4 -= H;
                            synchronized (o.this) {
                                if (bVar.h) {
                                    b1.f fVar3 = bVar.f;
                                    j = fVar3.g;
                                    fVar3.b(j);
                                } else {
                                    b1.f fVar4 = bVar.g;
                                    if (fVar4.g != 0) {
                                        z4 = false;
                                    }
                                    fVar4.n(bVar.f);
                                    if (z4) {
                                        o oVar = o.this;
                                        if (oVar != null) {
                                            oVar.notifyAll();
                                        } else {
                                            throw new q("null cannot be cast to non-null type java.lang.Object");
                                        }
                                    }
                                    j = 0;
                                }
                            }
                            if (j > 0) {
                                bVar.a(j);
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                }
                if (z) {
                    f2.j(a1.l0.c.b, true);
                }
            }
        }

        @Override // a1.l0.i.n.b
        public void d(boolean z, int i, int i2) {
            if (z) {
                synchronized (f.this) {
                    if (i == 1) {
                        f.this.s++;
                    } else if (i == 2) {
                        f.this.u++;
                    } else if (i == 3) {
                        f fVar = f.this;
                        fVar.v++;
                        fVar.notifyAll();
                    }
                }
                return;
            }
            a1.l0.e.b bVar = f.this.n;
            String l = o0.b.a.a.a.l(new StringBuilder(), f.this.i, " ping");
            bVar.c(new b(l, true, l, true, this, i, i2), 0);
        }

        @Override // a1.l0.i.n.b
        public void e(int i, int i2, int i3, boolean z) {
        }

        @Override // a1.l0.i.n.b
        public void f(int i, b bVar) {
            if (bVar == null) {
                p0.z.c.i.f("errorCode");
                throw null;
            } else if (f.this.g(i)) {
                f fVar = f.this;
                String str = fVar.i + '[' + i + "] onReset";
                fVar.o.c(new k(str, true, str, true, fVar, i, bVar), 0);
            } else {
                o h = f.this.h(i);
                if (h != null) {
                    h.k(bVar);
                }
            }
        }

        @Override // a1.l0.i.n.b
        public void g(boolean z, int i, int i2, List<c> list) {
            if (f.this.g(i)) {
                f fVar = f.this;
                String str = fVar.i + '[' + i + "] onHeaders";
                fVar.o.c(new i(str, true, str, true, fVar, i, list, z), 0);
                return;
            }
            synchronized (f.this) {
                o f2 = f.this.f(i);
                if (f2 == null) {
                    f fVar2 = f.this;
                    if (!fVar2.l) {
                        if (i > fVar2.j) {
                            if (i % 2 != fVar2.k % 2) {
                                o oVar = new o(i, f.this, false, z, a1.l0.c.u(list));
                                f fVar3 = f.this;
                                fVar3.j = i;
                                fVar3.h.put(Integer.valueOf(i), oVar);
                                String str2 = f.this.i + '[' + i + "] onStream";
                                f.this.m.f().c(new a(str2, true, str2, true, oVar, this, f2, i, list, z), 0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                f2.j(a1.l0.c.u(list), z);
            }
        }

        @Override // a1.l0.i.n.b
        public void h(int i, long j) {
            Object obj;
            if (i == 0) {
                Object obj2 = f.this;
                synchronized (obj2) {
                    f fVar = f.this;
                    fVar.C += j;
                    fVar.notifyAll();
                    obj = obj2;
                }
            } else {
                o f2 = f.this.f(i);
                if (f2 != null) {
                    synchronized (f2) {
                        f2.d += j;
                        obj = f2;
                        if (j > 0) {
                            f2.notifyAll();
                            obj = f2;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        @Override // a1.l0.i.n.b
        public void i(int i, int i2, List<c> list) {
            f fVar = f.this;
            synchronized (fVar) {
                if (fVar.G.contains(Integer.valueOf(i2))) {
                    fVar.N(i2, b.h);
                    return;
                }
                fVar.G.add(Integer.valueOf(i2));
                String str = fVar.i + '[' + i2 + "] onRequest";
                fVar.o.c(new j(str, true, str, true, fVar, i2, list), 0);
            }
        }

        @Override // a1.l0.i.n.b
        public void j(int i, b bVar, j jVar) {
            int i2;
            o[] oVarArr;
            if (bVar == null) {
                p0.z.c.i.f("errorCode");
                throw null;
            } else if (jVar != null) {
                jVar.m();
                synchronized (f.this) {
                    Object[] array = f.this.h.values().toArray(new o[0]);
                    if (array != null) {
                        oVarArr = (o[]) array;
                        f.this.l = true;
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                for (o oVar : oVarArr) {
                    if (oVar.m > i && oVar.h()) {
                        oVar.k(b.k);
                        f.this.h(oVar.m);
                    }
                }
            } else {
                p0.z.c.i.f("debugData");
                throw null;
            }
        }

        public void run() {
            Throwable th;
            b bVar;
            b bVar2 = b.i;
            IOException e = null;
            try {
                this.f.f(this);
                while (this.f.a(false, this)) {
                }
                bVar = b.g;
                try {
                    f.this.a(bVar, b.l, null);
                } catch (IOException e2) {
                    e = e2;
                    try {
                        b bVar3 = b.h;
                        f.this.a(bVar3, bVar3, e);
                        a1.l0.c.d(this.f);
                    } catch (Throwable th2) {
                        th = th2;
                        f.this.a(bVar, bVar2, e);
                        a1.l0.c.d(this.f);
                        throw th;
                    }
                }
            } catch (IOException e3) {
                e = e3;
                bVar = bVar2;
                b bVar32 = b.h;
                f.this.a(bVar32, bVar32, e);
                a1.l0.c.d(this.f);
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                f.this.a(bVar, bVar2, e);
                a1.l0.c.d(this.f);
                throw th;
            }
            a1.l0.c.d(this.f);
        }
    }

    public static final class e extends a1.l0.e.a {
        public final /* synthetic */ f e;
        public final /* synthetic */ int f;
        public final /* synthetic */ b g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z, String str2, boolean z2, f fVar, int i, b bVar) {
            super(str2, z2);
            this.e = fVar;
            this.f = i;
            this.g = bVar;
        }

        @Override // a1.l0.e.a
        public long a() {
            try {
                f fVar = this.e;
                int i = this.f;
                b bVar = this.g;
                if (bVar != null) {
                    fVar.E.u(i, bVar);
                    return -1;
                }
                p0.z.c.i.f("statusCode");
                throw null;
            } catch (IOException e2) {
                f fVar2 = this.e;
                b bVar2 = b.h;
                fVar2.a(bVar2, bVar2, e2);
                return -1;
            }
        }
    }

    /* renamed from: a1.l0.i.f$f  reason: collision with other inner class name */
    public static final class C0007f extends a1.l0.e.a {
        public final /* synthetic */ f e;
        public final /* synthetic */ int f;
        public final /* synthetic */ long g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0007f(String str, boolean z, String str2, boolean z2, f fVar, int i, long j) {
            super(str2, z2);
            this.e = fVar;
            this.f = i;
            this.g = j;
        }

        @Override // a1.l0.e.a
        public long a() {
            try {
                this.e.E.D(this.f, this.g);
                return -1;
            } catch (IOException e2) {
                f fVar = this.e;
                b bVar = b.h;
                fVar.a(bVar, bVar, e2);
                return -1;
            }
        }
    }

    static {
        t tVar = new t();
        tVar.c(7, 65535);
        tVar.c(5, 16384);
        H = tVar;
    }

    public f(b bVar) {
        boolean z2 = bVar.h;
        this.f = z2;
        this.g = bVar.e;
        String str = bVar.b;
        if (str != null) {
            this.i = str;
            this.k = bVar.h ? 3 : 2;
            a1.l0.e.c cVar = bVar.i;
            this.m = cVar;
            a1.l0.e.b f2 = cVar.f();
            this.n = f2;
            this.o = cVar.f();
            this.p = cVar.f();
            this.q = s.a;
            t tVar = new t();
            if (bVar.h) {
                tVar.c(7, 16777216);
            }
            this.x = tVar;
            t tVar2 = H;
            this.y = tVar2;
            this.C = (long) tVar2.a();
            Socket socket = bVar.a;
            if (socket != null) {
                this.D = socket;
                h hVar = bVar.d;
                if (hVar != null) {
                    this.E = new p(hVar, z2);
                    i iVar = bVar.c;
                    if (iVar != null) {
                        this.F = new d(new n(iVar, z2));
                        this.G = new LinkedHashSet();
                        int i2 = bVar.g;
                        if (i2 != 0) {
                            long nanos = TimeUnit.MILLISECONDS.toNanos((long) i2);
                            String h2 = o0.b.a.a.a.h(str, " ping");
                            f2.c(new a(h2, h2, this, nanos), nanos);
                            return;
                        }
                        return;
                    }
                    p0.z.c.i.g("source");
                    throw null;
                }
                p0.z.c.i.g("sink");
                throw null;
            }
            p0.z.c.i.g("socket");
            throw null;
        }
        p0.z.c.i.g("connectionName");
        throw null;
    }

    public final void D(boolean z2, int i2, int i3) {
        try {
            this.E.l(z2, i2, i3);
        } catch (IOException e2) {
            b bVar = b.h;
            a(bVar, bVar, e2);
        }
    }

    public final void N(int i2, b bVar) {
        String str = this.i + '[' + i2 + "] writeSynReset";
        this.n.c(new e(str, true, str, true, this, i2, bVar), 0);
    }

    public final void U(int i2, long j2) {
        String str = this.i + '[' + i2 + "] windowUpdate";
        this.n.c(new C0007f(str, true, str, true, this, i2, j2), 0);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:0|(2:1|2)|5|(2:16|(5:18|19|20|33|21))|23|24|25|26|27|29) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0043 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(a1.l0.i.b r4, a1.l0.i.b r5, java.io.IOException r6) {
        /*
            r3 = this;
            byte[] r0 = a1.l0.c.a
            r3.i(r4)     // Catch:{ IOException -> 0x0005 }
        L_0x0005:
            monitor-enter(r3)
            java.util.Map<java.lang.Integer, a1.l0.i.o> r4 = r3.h     // Catch:{ all -> 0x0058 }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x0058 }
            r4 = r4 ^ 1
            r0 = 0
            if (r4 == 0) goto L_0x002f
            java.util.Map<java.lang.Integer, a1.l0.i.o> r4 = r3.h     // Catch:{ all -> 0x0058 }
            java.util.Collection r4 = r4.values()     // Catch:{ all -> 0x0058 }
            a1.l0.i.o[] r1 = new a1.l0.i.o[r0]     // Catch:{ all -> 0x0058 }
            java.lang.Object[] r4 = r4.toArray(r1)     // Catch:{ all -> 0x0058 }
            if (r4 == 0) goto L_0x0027
            a1.l0.i.o[] r4 = (a1.l0.i.o[]) r4     // Catch:{ all -> 0x0058 }
            java.util.Map<java.lang.Integer, a1.l0.i.o> r1 = r3.h     // Catch:{ all -> 0x0058 }
            r1.clear()     // Catch:{ all -> 0x0058 }
            goto L_0x0030
        L_0x0027:
            p0.q r4 = new p0.q     // Catch:{ all -> 0x0058 }
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.Array<T>"
            r4.<init>(r5)     // Catch:{ all -> 0x0058 }
            throw r4     // Catch:{ all -> 0x0058 }
        L_0x002f:
            r4 = 0
        L_0x0030:
            monitor-exit(r3)
            if (r4 == 0) goto L_0x003e
            int r1 = r4.length
        L_0x0034:
            if (r0 >= r1) goto L_0x003e
            r2 = r4[r0]
            r2.c(r5, r6)     // Catch:{ IOException -> 0x003b }
        L_0x003b:
            int r0 = r0 + 1
            goto L_0x0034
        L_0x003e:
            a1.l0.i.p r4 = r3.E     // Catch:{ IOException -> 0x0043 }
            r4.close()     // Catch:{ IOException -> 0x0043 }
        L_0x0043:
            java.net.Socket r4 = r3.D     // Catch:{ IOException -> 0x0048 }
            r4.close()     // Catch:{ IOException -> 0x0048 }
        L_0x0048:
            a1.l0.e.b r4 = r3.n
            r4.f()
            a1.l0.e.b r4 = r3.o
            r4.f()
            a1.l0.e.b r4 = r3.p
            r4.f()
            return
        L_0x0058:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.i.f.a(a1.l0.i.b, a1.l0.i.b, java.io.IOException):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a(b.g, b.l, null);
    }

    public final synchronized o f(int i2) {
        return this.h.get(Integer.valueOf(i2));
    }

    public final boolean g(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    public final synchronized o h(int i2) {
        o remove;
        remove = this.h.remove(Integer.valueOf(i2));
        notifyAll();
        return remove;
    }

    public final void i(b bVar) {
        synchronized (this.E) {
            synchronized (this) {
                if (!this.l) {
                    this.l = true;
                    this.E.h(this.j, bVar, a1.l0.c.a);
                }
            }
        }
    }

    public final synchronized void l(long j2) {
        long j3 = this.z + j2;
        this.z = j3;
        long j4 = j3 - this.A;
        if (j4 >= ((long) (this.x.a() / 2))) {
            U(0, j4);
            this.A += j4;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.E.g);
        r6 = (long) r3;
        r8.B += r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(int r9, boolean r10, b1.f r11, long r12) {
        /*
        // Method dump skipped, instructions count: 105
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.i.f.u(int, boolean, b1.f, long):void");
    }
}
