package m0.d.a.l.v.y;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import m0.d.a.l.v.g;
import m0.d.a.l.v.n;
import m0.d.a.l.v.o;
import m0.d.a.l.v.r;

public class b implements n<Uri, InputStream> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final n<g, InputStream> a;

    public static class a implements o<Uri, InputStream> {
        @Override // m0.d.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new b(rVar.b(g.class, InputStream.class));
        }
    }

    public b(n<g, InputStream> nVar) {
        this.a = nVar;
    }

    /* Return type fixed from 'm0.d.a.l.v.n$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.v.n
    public n.a<InputStream> a(Uri uri, int i, int i2, m0.d.a.l.o oVar) {
        return this.a.a(new g(uri.toString()), i, i2, oVar);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.d.a.l.v.n
    public boolean b(Uri uri) {
        return b.contains(uri.getScheme());
    }
}
