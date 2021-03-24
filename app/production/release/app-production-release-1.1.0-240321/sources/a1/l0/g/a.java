package a1.l0.g;

import a1.d0;
import a1.e0;
import a1.g0;
import a1.h0;
import a1.l0.c;
import a1.m;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import b1.n;
import java.util.List;
import p0.d0.g;
import p0.v.f;
import p0.z.c.i;

public final class a implements x {
    public final o a;

    public a(o oVar) {
        if (oVar != null) {
            this.a = oVar;
        } else {
            i.f("cookieJar");
            throw null;
        }
    }

    @Override // a1.x
    public g0 a(x.a aVar) {
        boolean z;
        h0 h0Var;
        g gVar = (g) aVar;
        d0 d0Var = gVar.f;
        d0.a aVar2 = new d0.a(d0Var);
        e0 e0Var = d0Var.e;
        if (e0Var != null) {
            y b = e0Var.b();
            if (b != null) {
                aVar2.c("Content-Type", b.a);
            }
            long a2 = e0Var.a();
            if (a2 != -1) {
                aVar2.c("Content-Length", String.valueOf(a2));
                aVar2.f("Transfer-Encoding");
            } else {
                aVar2.c("Transfer-Encoding", "chunked");
                aVar2.f("Content-Length");
            }
        }
        int i = 0;
        if (d0Var.b("Host") == null) {
            aVar2.c("Host", c.v(d0Var.b, false));
        }
        if (d0Var.b("Connection") == null) {
            aVar2.c("Connection", "Keep-Alive");
        }
        if (d0Var.b("Accept-Encoding") == null && d0Var.b("Range") == null) {
            aVar2.c("Accept-Encoding", "gzip");
            z = true;
        } else {
            z = false;
        }
        List<m> a3 = this.a.a(d0Var.b);
        if (!a3.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (T t : a3) {
                int i2 = i + 1;
                if (i >= 0) {
                    T t2 = t;
                    if (i > 0) {
                        sb.append("; ");
                    }
                    sb.append(t2.a);
                    sb.append('=');
                    sb.append(t2.b);
                    i = i2;
                } else {
                    f.T();
                    throw null;
                }
            }
            String sb2 = sb.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            aVar2.c("Cookie", sb2);
        }
        if (d0Var.b("User-Agent") == null) {
            aVar2.c("User-Agent", "okhttp/4.3.1");
        }
        g0 d = gVar.d(aVar2.a());
        e.b(this.a, d0Var.b, d.l);
        g0.a aVar3 = new g0.a(d);
        aVar3.a = d0Var;
        if (z && g.e("gzip", g0.f(d, "Content-Encoding", null, 2), true) && e.a(d) && (h0Var = d.m) != null) {
            n nVar = new n(h0Var.g());
            v.a h = d.l.h();
            h.f("Content-Encoding");
            h.f("Content-Length");
            aVar3.e(h.d());
            aVar3.g = new h(g0.f(d, "Content-Type", null, 2), -1, p0.a.a.a.u0.m.o1.c.l(nVar));
        }
        return aVar3.b();
    }
}
