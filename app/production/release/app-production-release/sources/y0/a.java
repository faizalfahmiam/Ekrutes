package y0;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import n0.a.a.a.u0.m.o1.c;
import n0.d0.g;
import n0.z.c.i;
import y0.w;

public final class a {
    public final w a;
    public final List<b0> b;
    public final List<l> c;
    public final r d;
    public final SocketFactory e;
    public final SSLSocketFactory f;
    public final HostnameVerifier g;
    public final h h;
    public final c i;
    public final Proxy j;
    public final ProxySelector k;

    public a(String str, int i2, r rVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, h hVar, c cVar, Proxy proxy, List<? extends b0> list, List<l> list2, ProxySelector proxySelector) {
        if (str == null) {
            i.f("uriHost");
            throw null;
        } else if (rVar == null) {
            i.f("dns");
            throw null;
        } else if (socketFactory == null) {
            i.f("socketFactory");
            throw null;
        } else if (cVar == null) {
            i.f("proxyAuthenticator");
            throw null;
        } else if (list == null) {
            i.f("protocols");
            throw null;
        } else if (list2 == null) {
            i.f("connectionSpecs");
            throw null;
        } else if (proxySelector != null) {
            this.d = rVar;
            this.e = socketFactory;
            this.f = sSLSocketFactory;
            this.g = hostnameVerifier;
            this.h = hVar;
            this.i = cVar;
            this.j = proxy;
            this.k = proxySelector;
            w.a aVar = new w.a();
            String str2 = "https";
            String str3 = sSLSocketFactory != null ? str2 : "http";
            boolean z = true;
            if (g.e(str3, "http", true)) {
                str2 = "http";
            } else if (!g.e(str3, str2, true)) {
                throw new IllegalArgumentException(m0.b.a.a.a.h("unexpected scheme: ", str3));
            }
            aVar.a = str2;
            String n02 = c.n0(w.b.e(w.l, str, 0, 0, false, 7));
            if (n02 != null) {
                aVar.d = n02;
                if ((1 > i2 || 65535 < i2) ? false : z) {
                    aVar.e = i2;
                    this.a = aVar.b();
                    this.b = y0.l0.c.w(list);
                    this.c = y0.l0.c.w(list2);
                    return;
                }
                throw new IllegalArgumentException(m0.b.a.a.a.c("unexpected port: ", i2).toString());
            }
            throw new IllegalArgumentException(m0.b.a.a.a.h("unexpected host: ", str));
        } else {
            i.f("proxySelector");
            throw null;
        }
    }

    public final boolean a(a aVar) {
        if (aVar != null) {
            return i.a(this.d, aVar.d) && i.a(this.i, aVar.i) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.k, aVar.k) && i.a(this.j, aVar.j) && i.a(this.f, aVar.f) && i.a(this.g, aVar.g) && i.a(this.h, aVar.h) && this.a.f == aVar.a.f;
        }
        i.f("that");
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && a(aVar);
        }
    }

    public int hashCode() {
        int hashCode = this.d.hashCode();
        int hashCode2 = this.i.hashCode();
        int hashCode3 = this.b.hashCode();
        int hashCode4 = this.c.hashCode();
        int hashCode5 = this.k.hashCode();
        int hashCode6 = Objects.hashCode(this.j);
        int hashCode7 = Objects.hashCode(this.f);
        int hashCode8 = Objects.hashCode(this.g);
        return Objects.hashCode(this.h) + ((hashCode8 + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        Object obj;
        StringBuilder sb;
        StringBuilder s = m0.b.a.a.a.s("Address{");
        s.append(this.a.e);
        s.append(':');
        s.append(this.a.f);
        s.append(", ");
        if (this.j != null) {
            sb = m0.b.a.a.a.s("proxy=");
            obj = this.j;
        } else {
            sb = m0.b.a.a.a.s("proxySelector=");
            obj = this.k;
        }
        sb.append(obj);
        s.append(sb.toString());
        s.append("}");
        return s.toString();
    }
}
