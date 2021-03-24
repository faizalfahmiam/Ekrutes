package m0.d.a.l.w.e;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.w;

public class d implements q<Uri, Drawable> {
    public final Context a;

    public d(Context context) {
        this.a = context.getApplicationContext();
    }

    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public /* bridge */ /* synthetic */ w<Drawable> a(Uri uri, int i, int i2, o oVar) {
        return c(uri);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public boolean b(Uri uri, o oVar) {
        return uri.getScheme().equals("android.resource");
    }

    /* JADX WARN: Incorrect args count in method signature: (Landroid/net/Uri;IILm0/d/a/l/o;)Lm0/d/a/l/u/w<Landroid/graphics/drawable/Drawable;>; */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m0.d.a.l.u.w c(android.net.Uri r7) {
        /*
        // Method dump skipped, instructions count: 177
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.l.w.e.d.c(android.net.Uri):m0.d.a.l.u.w");
    }
}
