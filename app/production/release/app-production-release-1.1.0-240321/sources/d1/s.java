package d1;

import a1.b0;
import a1.d0;
import a1.e0;
import a1.f;
import a1.g;
import a1.g0;
import a1.h0;
import a1.t;
import a1.u;
import a1.v;
import a1.w;
import a1.y;
import a1.z;
import b1.i;
import b1.l;
import b1.z;
import d1.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

public final class s<T> implements b<T> {
    public final z f;
    public final Object[] g;
    public final f.a h;
    public final j<h0, T> i;
    public volatile boolean j;
    @GuardedBy("this")
    @Nullable
    public f k;
    @GuardedBy("this")
    @Nullable
    public Throwable l;
    @GuardedBy("this")
    public boolean m;

    public class a implements g {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        public void a(f fVar, IOException iOException) {
            try {
                this.a.b(s.this, iOException);
            } catch (Throwable th) {
                g0.o(th);
                th.printStackTrace();
            }
        }

        public void b(f fVar, g0 g0Var) {
            try {
                try {
                    this.a.a(s.this, s.this.c(g0Var));
                } catch (Throwable th) {
                    g0.o(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                g0.o(th2);
                th2.printStackTrace();
            }
        }
    }

    public static final class b extends h0 {
        public final h0 h;
        public final i i;
        @Nullable
        public IOException j;

        public class a extends l {
            public a(z zVar) {
                super(zVar);
            }

            @Override // b1.l, b1.z
            public long H(b1.f fVar, long j) {
                try {
                    return super.H(fVar, j);
                } catch (IOException e) {
                    b.this.j = e;
                    throw e;
                }
            }
        }

        public b(h0 h0Var) {
            this.h = h0Var;
            this.i = p0.a.a.a.u0.m.o1.c.l(new a(h0Var.g()));
        }

        @Override // a1.h0
        public long a() {
            return this.h.a();
        }

        @Override // java.io.Closeable, a1.h0, java.lang.AutoCloseable
        public void close() {
            this.h.close();
        }

        @Override // a1.h0
        public y f() {
            return this.h.f();
        }

        @Override // a1.h0
        public i g() {
            return this.i;
        }
    }

    public static final class c extends h0 {
        @Nullable
        public final y h;
        public final long i;

        public c(@Nullable y yVar, long j) {
            this.h = yVar;
            this.i = j;
        }

        @Override // a1.h0
        public long a() {
            return this.i;
        }

        @Override // a1.h0
        public y f() {
            return this.h;
        }

        @Override // a1.h0
        public i g() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public s(z zVar, Object[] objArr, f.a aVar, j<h0, T> jVar) {
        this.f = zVar;
        this.g = objArr;
        this.h = aVar;
        this.i = jVar;
    }

    @Override // d1.b
    public void N(d<T> dVar) {
        f fVar;
        Throwable th;
        synchronized (this) {
            if (!this.m) {
                this.m = true;
                fVar = this.k;
                th = this.l;
                if (fVar == null && th == null) {
                    try {
                        f b2 = b();
                        this.k = b2;
                        fVar = b2;
                    } catch (Throwable th2) {
                        th = th2;
                        g0.o(th);
                        this.l = th;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            dVar.b(this, th);
            return;
        }
        if (this.j) {
            fVar.cancel();
        }
        fVar.u(new a(dVar));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: a1.d0$a */
    /* JADX WARN: Multi-variable type inference failed */
    public final f b() {
        w wVar;
        f.a aVar = this.h;
        z zVar = this.f;
        Object[] objArr = this.g;
        w<?>[] wVarArr = zVar.j;
        int length = objArr.length;
        if (length == wVarArr.length) {
            y yVar = new y(zVar.c, zVar.b, zVar.d, zVar.e, zVar.f, zVar.g, zVar.h, zVar.i);
            if (zVar.k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                arrayList.add(objArr[i2]);
                wVarArr[i2].a(yVar, objArr[i2]);
            }
            w.a aVar2 = yVar.d;
            if (aVar2 != null) {
                wVar = aVar2.b();
            } else {
                wVar = yVar.b.i(yVar.c);
                if (wVar == null) {
                    StringBuilder s = o0.b.a.a.a.s("Malformed URL. Base: ");
                    s.append(yVar.b);
                    s.append(", Relative: ");
                    s.append(yVar.c);
                    throw new IllegalArgumentException(s.toString());
                }
            }
            e0 e0Var = yVar.k;
            if (e0Var == null) {
                t.a aVar3 = yVar.j;
                if (aVar3 != null) {
                    e0Var = new t(aVar3.a, aVar3.b);
                } else {
                    z.a aVar4 = yVar.i;
                    if (aVar4 != null) {
                        e0Var = aVar4.b();
                    } else if (yVar.h) {
                        long j2 = (long) 0;
                        a1.l0.c.c(j2, j2, j2);
                        e0Var = new e0.a.b(new byte[0], null, 0, 0);
                    }
                }
            }
            y yVar2 = yVar.g;
            y.a aVar5 = e0Var;
            if (yVar2 != null) {
                if (e0Var != null) {
                    aVar5 = new y.a(e0Var, yVar2);
                } else {
                    yVar.f.a("Content-Type", yVar2.a);
                    aVar5 = e0Var;
                }
            }
            d0.a aVar6 = yVar.e;
            aVar6.a = wVar;
            aVar6.d(yVar.f.d());
            aVar6.e(yVar.a, aVar5);
            aVar6.g(n.class, new n(zVar.a, arrayList));
            f b2 = aVar.b(aVar6.a());
            Objects.requireNonNull(b2, "Call.Factory returned null.");
            return b2;
        }
        throw new IllegalArgumentException(o0.b.a.a.a.k(o0.b.a.a.a.t("Argument count (", length, ") doesn't match expected count ("), wVarArr.length, ")"));
    }

    public a0<T> c(g0 g0Var) {
        h0 h0Var = g0Var.m;
        d0 d0Var = g0Var.g;
        b0 b0Var = g0Var.h;
        int i2 = g0Var.j;
        String str = g0Var.i;
        u uVar = g0Var.k;
        v.a h2 = g0Var.l.h();
        g0 g0Var2 = g0Var.n;
        g0 g0Var3 = g0Var.o;
        g0 g0Var4 = g0Var.p;
        long j2 = g0Var.q;
        long j3 = g0Var.r;
        a1.l0.f.c cVar = g0Var.s;
        c cVar2 = new c(h0Var.f(), h0Var.a());
        if (!(i2 >= 0)) {
            throw new IllegalStateException(o0.b.a.a.a.c("code < 0: ", i2).toString());
        } else if (d0Var == null) {
            throw new IllegalStateException("request == null".toString());
        } else if (b0Var == null) {
            throw new IllegalStateException("protocol == null".toString());
        } else if (str != null) {
            g0 g0Var5 = new g0(d0Var, b0Var, str, i2, uVar, h2.d(), cVar2, g0Var2, g0Var3, g0Var4, j2, j3, cVar);
            int i3 = g0Var5.j;
            if (i3 < 200 || i3 >= 300) {
                try {
                    h0 a2 = g0.a(h0Var);
                    if (!g0Var5.g()) {
                        return new a0<>(g0Var5, null, a2);
                    }
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                } finally {
                    h0Var.close();
                }
            } else if (i3 == 204 || i3 == 205) {
                h0Var.close();
                return a0.b(null, g0Var5);
            } else {
                b bVar = new b(h0Var);
                try {
                    return a0.b(this.i.a(bVar), g0Var5);
                } catch (RuntimeException e) {
                    IOException iOException = bVar.j;
                    if (iOException == null) {
                        throw e;
                    }
                    throw iOException;
                }
            }
        } else {
            throw new IllegalStateException("message == null".toString());
        }
    }

    @Override // d1.b
    public void cancel() {
        f fVar;
        this.j = true;
        synchronized (this) {
            fVar = this.k;
        }
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // java.lang.Object
    public Object clone() {
        return new s(this.f, this.g, this.h, this.i);
    }

    @Override // d1.b
    public a0<T> f() {
        f fVar;
        synchronized (this) {
            if (!this.m) {
                this.m = true;
                Throwable th = this.l;
                if (th == null) {
                    fVar = this.k;
                    if (fVar == null) {
                        try {
                            fVar = b();
                            this.k = fVar;
                        } catch (IOException | Error | RuntimeException e) {
                            g0.o(e);
                            this.l = e;
                            throw e;
                        }
                    }
                } else if (th instanceof IOException) {
                    throw ((IOException) th);
                } else if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                } else {
                    throw ((Error) th);
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.j) {
            fVar.cancel();
        }
        return c(fVar.f());
    }

    @Override // d1.b
    public synchronized d0 h() {
        f fVar = this.k;
        if (fVar != null) {
            return fVar.h();
        }
        Throwable th = this.l;
        if (th == null) {
            try {
                f b2 = b();
                this.k = b2;
                return b2.h();
            } catch (Error | RuntimeException e) {
                g0.o(e);
                this.l = e;
                throw e;
            } catch (IOException e2) {
                this.l = e2;
                throw new RuntimeException("Unable to create request.", e2);
            }
        } else if (th instanceof IOException) {
            throw new RuntimeException("Unable to create request.", this.l);
        } else if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else {
            throw ((Error) th);
        }
    }

    @Override // d1.b
    public boolean i() {
        boolean z = true;
        if (this.j) {
            return true;
        }
        synchronized (this) {
            f fVar = this.k;
            if (fVar == null || !fVar.i()) {
                z = false;
            }
        }
        return z;
    }

    @Override // d1.b
    public b l() {
        return new s(this.f, this.g, this.h, this.i);
    }
}
