package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.w;
import m0.d.a.l.w.e.b;
import m0.d.a.l.w.e.d;

public class x implements q<Uri, Bitmap> {
    public final d a;
    public final m0.d.a.l.u.c0.d b;

    public x(d dVar, m0.d.a.l.u.c0.d dVar2) {
        this.a = dVar;
        this.b = dVar2;
    }

    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public w<Bitmap> a(Uri uri, int i, int i2, o oVar) {
        w c = this.a.c(uri);
        if (c == null) {
            return null;
        }
        return n.a(this.b, (Drawable) ((b) c).get(), i, i2);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public boolean b(Uri uri, o oVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
