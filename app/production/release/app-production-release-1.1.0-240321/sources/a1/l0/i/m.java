package a1.l0.i;

import a1.a0;
import a1.b0;
import a1.d0;
import a1.g0;
import a1.l0.c;
import a1.l0.f.g;
import a1.l0.g.d;
import a1.l0.g.e;
import a1.l0.i.o;
import a1.v;
import a1.w;
import a1.x;
import b1.j;
import b1.z;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import o0.b.a.a.a;
import p0.q;
import p0.v.f;
import p0.z.c.i;

public final class m implements d {
    public static final List<String> g = c.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List<String> h = c.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public volatile o a;
    public final b0 b;
    public volatile boolean c;
    public final g d;
    public final x.a e;
    public final f f;

    public m(a0 a0Var, g gVar, x.a aVar, f fVar) {
        this.d = gVar;
        this.e = aVar;
        this.f = fVar;
        List<b0> list = a0Var.y;
        b0 b0Var = b0.H2_PRIOR_KNOWLEDGE;
        this.b = !list.contains(b0Var) ? b0.HTTP_2 : b0Var;
    }

    @Override // a1.l0.g.d
    public void a() {
        o oVar = this.a;
        if (oVar != null) {
            ((o.a) oVar.g()).close();
        } else {
            i.e();
            throw null;
        }
    }

    @Override // a1.l0.g.d
    public void b(d0 d0Var) {
        int i;
        o oVar;
        if (this.a == null) {
            boolean z = false;
            boolean z2 = d0Var.e != null;
            v vVar = d0Var.d;
            ArrayList arrayList = new ArrayList(vVar.size() + 4);
            arrayList.add(new c(c.f, d0Var.c));
            j jVar = c.g;
            w wVar = d0Var.b;
            if (wVar != null) {
                String b2 = wVar.b();
                String d2 = wVar.d();
                if (d2 != null) {
                    b2 = a.L(b2, '?', d2);
                }
                arrayList.add(new c(jVar, b2));
                String b3 = d0Var.b("Host");
                if (b3 != null) {
                    arrayList.add(new c(c.i, b3));
                }
                arrayList.add(new c(c.h, d0Var.b.b));
                int size = vVar.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String g2 = vVar.g(i2);
                    Locale locale = Locale.US;
                    i.b(locale, "Locale.US");
                    if (g2 != null) {
                        String lowerCase = g2.toLowerCase(locale);
                        i.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        if (!g.contains(lowerCase) || (i.a(lowerCase, "te") && i.a(vVar.i(i2), "trailers"))) {
                            arrayList.add(new c(lowerCase, vVar.i(i2)));
                        }
                    } else {
                        throw new q("null cannot be cast to non-null type java.lang.String");
                    }
                }
                f fVar = this.f;
                boolean z3 = !z2;
                synchronized (fVar.E) {
                    synchronized (fVar) {
                        if (fVar.k > 1073741823) {
                            fVar.i(b.k);
                        }
                        if (!fVar.l) {
                            i = fVar.k;
                            fVar.k = i + 2;
                            oVar = new o(i, fVar, z3, false, null);
                            if (!z2 || fVar.B >= fVar.C || oVar.c >= oVar.d) {
                                z = true;
                            }
                            if (oVar.i()) {
                                fVar.h.put(Integer.valueOf(i), oVar);
                            }
                        } else {
                            throw new a();
                        }
                    }
                    fVar.E.i(z3, i, arrayList);
                }
                if (z) {
                    fVar.E.flush();
                }
                this.a = oVar;
                if (this.c) {
                    o oVar2 = this.a;
                    if (oVar2 == null) {
                        i.e();
                        throw null;
                    } else {
                        oVar2.e(b.l);
                        throw new IOException("Canceled");
                    }
                } else {
                    o oVar3 = this.a;
                    if (oVar3 != null) {
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        oVar3.i.g((long) this.e.a(), timeUnit);
                        o oVar4 = this.a;
                        if (oVar4 != null) {
                            oVar4.j.g((long) this.e.b(), timeUnit);
                        } else {
                            i.e();
                            throw null;
                        }
                    } else {
                        i.e();
                        throw null;
                    }
                }
            } else {
                i.f("url");
                throw null;
            }
        }
    }

    @Override // a1.l0.g.d
    public void c() {
        this.f.E.flush();
    }

    @Override // a1.l0.g.d
    public void cancel() {
        this.c = true;
        o oVar = this.a;
        if (oVar != null) {
            oVar.e(b.l);
        }
    }

    @Override // a1.l0.g.d
    public long d(g0 g0Var) {
        if (!e.a(g0Var)) {
            return 0;
        }
        return c.k(g0Var);
    }

    @Override // a1.l0.g.d
    public z e(g0 g0Var) {
        o oVar = this.a;
        if (oVar != null) {
            return oVar.g;
        }
        i.e();
        throw null;
    }

    @Override // a1.l0.g.d
    public b1.x f(d0 d0Var, long j) {
        o oVar = this.a;
        if (oVar != null) {
            return oVar.g();
        }
        i.e();
        throw null;
    }

    /* JADX INFO: finally extract failed */
    @Override // a1.l0.g.d
    public g0.a g(boolean z) {
        v vVar;
        o oVar = this.a;
        if (oVar != null) {
            synchronized (oVar) {
                oVar.i.h();
                while (oVar.e.isEmpty() && oVar.k == null) {
                    try {
                        oVar.l();
                    } catch (Throwable th) {
                        oVar.i.n();
                        throw th;
                    }
                }
                oVar.i.n();
                if (!oVar.e.isEmpty()) {
                    v removeFirst = oVar.e.removeFirst();
                    i.b(removeFirst, "headersQueue.removeFirst()");
                    vVar = removeFirst;
                } else {
                    Throwable th2 = oVar.l;
                    if (th2 == null) {
                        b bVar = oVar.k;
                        if (bVar == null) {
                            i.e();
                            throw null;
                        }
                        th2 = new u(bVar);
                    }
                    throw th2;
                }
            }
            b0 b0Var = this.b;
            if (b0Var != null) {
                ArrayList arrayList = new ArrayList(20);
                int size = vVar.size();
                a1.l0.g.j jVar = null;
                for (int i = 0; i < size; i++) {
                    String g2 = vVar.g(i);
                    String i2 = vVar.i(i);
                    if (i.a(g2, ":status")) {
                        jVar = a1.l0.g.j.a("HTTP/1.1 " + i2);
                    } else if (h.contains(g2)) {
                        continue;
                    } else if (g2 == null) {
                        i.f("name");
                        throw null;
                    } else if (i2 != null) {
                        arrayList.add(g2);
                        arrayList.add(p0.d0.g.J(i2).toString());
                    } else {
                        i.f("value");
                        throw null;
                    }
                }
                if (jVar != null) {
                    g0.a aVar = new g0.a();
                    aVar.b = b0Var;
                    aVar.c = jVar.b;
                    aVar.f(jVar.c);
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array != null) {
                        String[] strArr = (String[]) array;
                        v.a aVar2 = new v.a();
                        List<String> list = aVar2.a;
                        if (list != null) {
                            list.addAll(f.c(strArr));
                            aVar.f = aVar2;
                            if (!z || aVar.c != 100) {
                                return aVar;
                            }
                            return null;
                        }
                        i.f("$this$addAll");
                        throw null;
                    }
                    throw new q("null cannot be cast to non-null type kotlin.Array<T>");
                }
                throw new ProtocolException("Expected ':status' header not present");
            }
            i.f("protocol");
            throw null;
        }
        i.e();
        throw null;
    }

    @Override // a1.l0.g.d
    public g h() {
        return this.d;
    }
}
