package o0.d.a.l.w.h;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import o0.d.a.l.o;
import o0.d.a.l.u.w;
import o0.d.a.l.w.c.u;

public class b implements e<Bitmap, BitmapDrawable> {
    public final Resources a;

    public b(Resources resources) {
        this.a = resources;
    }

    @Override // o0.d.a.l.w.h.e
    public w<BitmapDrawable> a(w<Bitmap> wVar, o oVar) {
        return u.e(this.a, wVar);
    }
}
