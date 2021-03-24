package a1.l0.g;

import a1.b0;
import a1.d0;
import a1.e0;
import a1.f;
import a1.g0;
import a1.h0;
import a1.l0.f.c;
import a1.s;
import a1.u;
import a1.v;
import a1.x;
import b1.h;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Objects;
import o0.b.a.a.a;
import p0.d0.g;
import p0.z.c.i;

public final class b implements x {
    public final boolean a;

    public b(boolean z) {
        this.a = z;
    }

    @Override // a1.x
    public g0 a(x.a aVar) {
        boolean z;
        g0.a aVar2;
        int i;
        g0 g0Var;
        g gVar = (g) aVar;
        c cVar = gVar.d;
        if (cVar != null) {
            d0 d0Var = gVar.f;
            e0 e0Var = d0Var.e;
            long currentTimeMillis = System.currentTimeMillis();
            try {
                s sVar = cVar.d;
                f fVar = cVar.c;
                Objects.requireNonNull(sVar);
                if (fVar != null) {
                    cVar.f.b(d0Var);
                    s sVar2 = cVar.d;
                    f fVar2 = cVar.c;
                    Objects.requireNonNull(sVar2);
                    if (fVar2 != null) {
                        if (!f.a(d0Var.c) || e0Var == null) {
                            cVar.b.e(cVar, true, false, null);
                            z = true;
                            aVar2 = null;
                        } else {
                            if (g.e("100-continue", d0Var.b("Expect"), true)) {
                                try {
                                    cVar.f.c();
                                    aVar2 = cVar.d(true);
                                    cVar.e();
                                    z = false;
                                } catch (IOException e) {
                                    cVar.d.c(cVar.c, e);
                                    cVar.f(e);
                                    throw e;
                                }
                            } else {
                                z = true;
                                aVar2 = null;
                            }
                            if (aVar2 == null) {
                                h k = p0.a.a.a.u0.m.o1.c.k(cVar.c(d0Var, false));
                                e0Var.c(k);
                                ((b1.s) k).close();
                            } else {
                                cVar.b.e(cVar, true, false, null);
                                a1.l0.f.g b = cVar.b();
                                if (b == null) {
                                    i.e();
                                    throw null;
                                } else if (!b.f()) {
                                    a1.l0.f.g h = cVar.f.h();
                                    if (h != null) {
                                        h.h();
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                }
                            }
                        }
                        try {
                            cVar.f.a();
                            if (aVar2 == null) {
                                aVar2 = cVar.d(false);
                                if (aVar2 == null) {
                                    i.e();
                                    throw null;
                                } else if (z) {
                                    cVar.e();
                                    z = false;
                                }
                            }
                            aVar2.a = d0Var;
                            a1.l0.f.g b2 = cVar.b();
                            if (b2 != null) {
                                aVar2.e = b2.d;
                                aVar2.k = currentTimeMillis;
                                aVar2.l = System.currentTimeMillis();
                                g0 b3 = aVar2.b();
                                int i2 = b3.j;
                                if (i2 == 100) {
                                    g0.a d = cVar.d(false);
                                    if (d != null) {
                                        if (z) {
                                            cVar.e();
                                        }
                                        d.a = d0Var;
                                        a1.l0.f.g b4 = cVar.b();
                                        if (b4 != null) {
                                            d.e = b4.d;
                                            d.k = currentTimeMillis;
                                            d.l = System.currentTimeMillis();
                                            b3 = d.b();
                                            i2 = b3.j;
                                        } else {
                                            i.e();
                                            throw null;
                                        }
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                }
                                s sVar3 = cVar.d;
                                f fVar3 = cVar.c;
                                Objects.requireNonNull(sVar3);
                                if (fVar3 != null) {
                                    if (!this.a || i2 != 101) {
                                        i = i2;
                                        d0 d0Var2 = b3.g;
                                        b0 b0Var = b3.h;
                                        int i3 = b3.j;
                                        String str = b3.i;
                                        u uVar = b3.k;
                                        v.a h2 = b3.l.h();
                                        g0 g0Var2 = b3.n;
                                        g0 g0Var3 = b3.o;
                                        g0 g0Var4 = b3.p;
                                        long j = b3.q;
                                        long j2 = b3.r;
                                        c cVar2 = b3.s;
                                        try {
                                            String f = g0.f(b3, "Content-Type", null, 2);
                                            long d2 = cVar.f.d(b3);
                                            h hVar = new h(f, d2, p0.a.a.a.u0.m.o1.c.l(new c.b(cVar, cVar.f.e(b3), d2)));
                                            if (!(i3 >= 0)) {
                                                throw new IllegalStateException(a.c("code < 0: ", i3).toString());
                                            } else if (d0Var2 == null) {
                                                throw new IllegalStateException("request == null".toString());
                                            } else if (b0Var == null) {
                                                throw new IllegalStateException("protocol == null".toString());
                                            } else if (str != null) {
                                                g0Var = new g0(d0Var2, b0Var, str, i3, uVar, h2.d(), hVar, g0Var2, g0Var3, g0Var4, j, j2, cVar2);
                                            } else {
                                                throw new IllegalStateException("message == null".toString());
                                            }
                                        } catch (IOException e2) {
                                            cVar.d.d(cVar.c, e2);
                                            cVar.f(e2);
                                            throw e2;
                                        }
                                    } else {
                                        d0 d0Var3 = b3.g;
                                        b0 b0Var2 = b3.h;
                                        int i4 = b3.j;
                                        String str2 = b3.i;
                                        u uVar2 = b3.k;
                                        v.a h3 = b3.l.h();
                                        g0 g0Var5 = b3.n;
                                        g0 g0Var6 = b3.o;
                                        g0 g0Var7 = b3.p;
                                        i = i2;
                                        long j3 = b3.q;
                                        long j4 = b3.r;
                                        c cVar3 = b3.s;
                                        h0 h0Var = a1.l0.c.c;
                                        if (!(i4 >= 0)) {
                                            throw new IllegalStateException(a.c("code < 0: ", i4).toString());
                                        } else if (d0Var3 == null) {
                                            throw new IllegalStateException("request == null".toString());
                                        } else if (b0Var2 == null) {
                                            throw new IllegalStateException("protocol == null".toString());
                                        } else if (str2 != null) {
                                            g0Var = new g0(d0Var3, b0Var2, str2, i4, uVar2, h3.d(), h0Var, g0Var5, g0Var6, g0Var7, j3, j4, cVar3);
                                        } else {
                                            throw new IllegalStateException("message == null".toString());
                                        }
                                    }
                                    if (g.e("close", g0Var.g.b("Connection"), true) || g.e("close", g0.f(g0Var, "Connection", null, 2), true)) {
                                        a1.l0.f.g h4 = cVar.f.h();
                                        if (h4 != null) {
                                            h4.h();
                                        } else {
                                            i.e();
                                            throw null;
                                        }
                                    }
                                    if (i == 204 || i == 205) {
                                        h0 h0Var2 = g0Var.m;
                                        if ((h0Var2 != null ? h0Var2.a() : -1) > 0) {
                                            StringBuilder t = a.t("HTTP ", i, " had non-zero Content-Length: ");
                                            h0 h0Var3 = g0Var.m;
                                            t.append(h0Var3 != null ? Long.valueOf(h0Var3.a()) : null);
                                            throw new ProtocolException(t.toString());
                                        }
                                    }
                                    return g0Var;
                                }
                                i.f("call");
                                throw null;
                            }
                            i.e();
                            throw null;
                        } catch (IOException e3) {
                            cVar.d.c(cVar.c, e3);
                            cVar.f(e3);
                            throw e3;
                        }
                    } else {
                        i.f("call");
                        throw null;
                    }
                } else {
                    i.f("call");
                    throw null;
                }
            } catch (IOException e4) {
                cVar.d.c(cVar.c, e4);
                cVar.f(e4);
                throw e4;
            }
        } else {
            i.e();
            throw null;
        }
    }
}
