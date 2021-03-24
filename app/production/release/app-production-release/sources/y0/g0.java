package y0;

import java.io.Closeable;
import n0.z.c.i;
import y0.l0.f.c;
import y0.v;

public final class g0 implements Closeable {
    public e f;
    public final d0 g;
    public final b0 h;
    public final String i;
    public final int j;
    public final u k;
    public final v l;
    public final h0 m;
    public final g0 n;
    public final g0 o;
    public final g0 p;
    public final long q;
    public final long r;
    public final c s;

    public static class a {
        public d0 a;
        public b0 b;
        public int c;
        public String d;
        public u e;
        public v.a f;
        public h0 g;
        public g0 h;
        public g0 i;
        public g0 j;
        public long k;
        public long l;
        public c m;

        public a() {
            this.c = -1;
            this.f = new v.a();
        }

        public a(g0 g0Var) {
            if (g0Var != null) {
                this.c = -1;
                this.a = g0Var.g;
                this.b = g0Var.h;
                this.c = g0Var.j;
                this.d = g0Var.i;
                this.e = g0Var.k;
                this.f = g0Var.l.h();
                this.g = g0Var.m;
                this.h = g0Var.n;
                this.i = g0Var.o;
                this.j = g0Var.p;
                this.k = g0Var.q;
                this.l = g0Var.r;
                this.m = g0Var.s;
                return;
            }
            i.f("response");
            throw null;
        }

        public a a(String str, String str2) {
            this.f.a(str, str2);
            return this;
        }

        public g0 b() {
            int i2 = this.c;
            if (i2 >= 0) {
                d0 d0Var = this.a;
                if (d0Var != null) {
                    b0 b0Var = this.b;
                    if (b0Var != null) {
                        String str = this.d;
                        if (str != null) {
                            return new g0(d0Var, b0Var, str, i2, this.e, this.f.d(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
                        }
                        throw new IllegalStateException("message == null".toString());
                    }
                    throw new IllegalStateException("protocol == null".toString());
                }
                throw new IllegalStateException("request == null".toString());
            }
            StringBuilder s = m0.b.a.a.a.s("code < 0: ");
            s.append(this.c);
            throw new IllegalStateException(s.toString().toString());
        }

        public a c(g0 g0Var) {
            d("cacheResponse", g0Var);
            this.i = g0Var;
            return this;
        }

        public final void d(String str, g0 g0Var) {
            if (g0Var != null) {
                boolean z = false;
                if (g0Var.m == null) {
                    if (g0Var.n == null) {
                        if (g0Var.o == null) {
                            if (g0Var.p == null) {
                                z = true;
                            }
                            if (!z) {
                                throw new IllegalArgumentException(m0.b.a.a.a.h(str, ".priorResponse != null").toString());
                            }
                            return;
                        }
                        throw new IllegalArgumentException(m0.b.a.a.a.h(str, ".cacheResponse != null").toString());
                    }
                    throw new IllegalArgumentException(m0.b.a.a.a.h(str, ".networkResponse != null").toString());
                }
                throw new IllegalArgumentException(m0.b.a.a.a.h(str, ".body != null").toString());
            }
        }

        public a e(v vVar) {
            if (vVar != null) {
                this.f = vVar.h();
                return this;
            }
            i.f("headers");
            throw null;
        }

        public a f(String str) {
            if (str != null) {
                this.d = str;
                return this;
            }
            i.f("message");
            throw null;
        }

        public a g(b0 b0Var) {
            if (b0Var != null) {
                this.b = b0Var;
                return this;
            }
            i.f("protocol");
            throw null;
        }
    }

    public g0(d0 d0Var, b0 b0Var, String str, int i2, u uVar, v vVar, h0 h0Var, g0 g0Var, g0 g0Var2, g0 g0Var3, long j2, long j3, c cVar) {
        this.g = d0Var;
        this.h = b0Var;
        this.i = str;
        this.j = i2;
        this.k = uVar;
        this.l = vVar;
        this.m = h0Var;
        this.n = g0Var;
        this.o = g0Var2;
        this.p = g0Var3;
        this.q = j2;
        this.r = j3;
        this.s = cVar;
    }

    public static String f(g0 g0Var, String str, String str2, int i2) {
        int i3 = i2 & 2;
        String f2 = g0Var.l.f(str);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    public final e a() {
        e eVar = this.f;
        if (eVar != null) {
            return eVar;
        }
        e b = e.o.b(this.l);
        this.f = b;
        return b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        h0 h0Var = this.m;
        if (h0Var != null) {
            h0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    public final boolean g() {
        int i2 = this.j;
        return 200 <= i2 && 299 >= i2;
    }

    public String toString() {
        StringBuilder s2 = m0.b.a.a.a.s("Response{protocol=");
        s2.append(this.h);
        s2.append(", code=");
        s2.append(this.j);
        s2.append(", message=");
        s2.append(this.i);
        s2.append(", url=");
        s2.append(this.g.b);
        s2.append('}');
        return s2.toString();
    }
}
