package o0.d.a.l.w.c;

import android.content.Context;
import android.graphics.Bitmap;
import o0.d.a.b;
import o0.d.a.l.s;
import o0.d.a.l.u.c0.d;
import o0.d.a.l.u.w;
import o0.d.a.r.j;

public abstract class f implements s<Bitmap> {
    @Override // o0.d.a.l.s
    public final w<Bitmap> a(Context context, w<Bitmap> wVar, int i, int i2) {
        if (j.i(i, i2)) {
            d dVar = b.b(context).f;
            Bitmap bitmap = wVar.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap c = c(dVar, bitmap, i, i2);
            return bitmap.equals(c) ? wVar : e.e(c, dVar);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    public abstract Bitmap c(d dVar, Bitmap bitmap, int i, int i2);
}
