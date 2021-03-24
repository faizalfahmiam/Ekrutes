package o0.d.a.l.v.y;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import o0.d.a.l.t.p.b;
import o0.d.a.l.v.n;
import o0.d.a.l.v.o;
import o0.d.a.l.v.r;
import o0.d.a.l.w.c.b0;
import u0.x.f;

public class d implements n<Uri, InputStream> {
    public final Context a;

    public static class a implements o<Uri, InputStream> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o0.d.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new d(this.a);
        }
    }

    public d(Context context) {
        this.a = context.getApplicationContext();
    }

    /* Return type fixed from 'o0.d.a.l.v.n$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.v.n
    public n.a<InputStream> a(Uri uri, int i, int i2, o0.d.a.l.o oVar) {
        Uri uri2 = uri;
        if (f.g(i, i2)) {
            Long l = (Long) oVar.c(b0.d);
            if (l != null && l.longValue() == -1) {
                o0.d.a.q.d dVar = new o0.d.a.q.d(uri2);
                Context context = this.a;
                return new n.a(dVar, b.c(context, uri2, new b.C0041b(context.getContentResolver())));
            }
        }
        return null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return f.f(uri2) && uri2.getPathSegments().contains("video");
    }
}
