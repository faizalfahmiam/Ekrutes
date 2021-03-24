package o0.d.a.l.w.h;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import o0.d.a.l.o;
import o0.d.a.l.u.c0.d;
import o0.d.a.l.u.w;
import o0.d.a.l.w.c.e;

public final class c implements e<Drawable, byte[]> {
    public final d a;
    public final e<Bitmap, byte[]> b;
    public final e<o0.d.a.l.w.g.c, byte[]> c;

    public c(d dVar, e<Bitmap, byte[]> eVar, e<o0.d.a.l.w.g.c, byte[]> eVar2) {
        this.a = dVar;
        this.b = eVar;
        this.c = eVar2;
    }

    @Override // o0.d.a.l.w.h.e
    public w<byte[]> a(w<Drawable> wVar, o oVar) {
        Drawable drawable = wVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(e.e(((BitmapDrawable) drawable).getBitmap(), this.a), oVar);
        }
        if (drawable instanceof o0.d.a.l.w.g.c) {
            return this.c.a(wVar, oVar);
        }
        return null;
    }
}
