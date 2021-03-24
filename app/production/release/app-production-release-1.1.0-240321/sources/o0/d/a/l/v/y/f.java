package o0.d.a.l.v.y;

import java.io.InputStream;
import java.net.URL;
import o0.d.a.l.v.g;
import o0.d.a.l.v.n;
import o0.d.a.l.v.o;
import o0.d.a.l.v.r;

public class f implements n<URL, InputStream> {
    public final n<g, InputStream> a;

    public static class a implements o<URL, InputStream> {
        @Override // o0.d.a.l.v.o
        public n<URL, InputStream> b(r rVar) {
            return new f(rVar.b(g.class, InputStream.class));
        }
    }

    public f(n<g, InputStream> nVar) {
        this.a = nVar;
    }

    /* Return type fixed from 'o0.d.a.l.v.n$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.v.n
    public n.a<InputStream> a(URL url, int i, int i2, o0.d.a.l.o oVar) {
        return this.a.a(new g(url), i, i2, oVar);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(URL url) {
        return true;
    }
}
