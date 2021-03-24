package y0.l0.f;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import n0.v.l;
import n0.z.c.i;
import y0.f;
import y0.j0;
import y0.l0.c;
import y0.s;
import y0.w;

public final class k {
    public List<? extends Proxy> a;
    public int b;
    public List<? extends InetSocketAddress> c;
    public final List<j0> d;
    public final y0.a e;
    public final i f;
    public final f g;
    public final s h;

    public static final class a {
        public int a;
        public final List<j0> b;

        public a(List<j0> list) {
            this.b = list;
        }

        public final boolean a() {
            return this.a < this.b.size();
        }
    }

    public k(y0.a aVar, i iVar, f fVar, s sVar) {
        List<? extends Proxy> list;
        if (iVar != null) {
            this.e = aVar;
            this.f = iVar;
            this.g = fVar;
            this.h = sVar;
            l lVar = l.f;
            this.a = lVar;
            this.c = lVar;
            this.d = new ArrayList();
            w wVar = aVar.a;
            Proxy proxy = aVar.j;
            if (wVar != null) {
                if (proxy != null) {
                    list = m0.k.a.a.c2(proxy);
                } else {
                    List<Proxy> select = aVar.k.select(wVar.j());
                    if (select == null || !(!select.isEmpty())) {
                        list = c.l(Proxy.NO_PROXY);
                    } else {
                        list = c.w(select);
                    }
                }
                this.a = list;
                this.b = 0;
                return;
            }
            i.f("url");
            throw null;
        }
        i.f("routeDatabase");
        throw null;
    }

    public final boolean a() {
        return b() || (this.d.isEmpty() ^ true);
    }

    public final boolean b() {
        return this.b < this.a.size();
    }
}
