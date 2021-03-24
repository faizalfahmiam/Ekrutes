package m0.d.a.l.w.e;

import android.graphics.drawable.Drawable;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.w;

public class e implements q<Drawable, Drawable> {
    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public w<Drawable> a(Drawable drawable, int i, int i2, o oVar) {
        Drawable drawable2 = drawable;
        if (drawable2 != null) {
            return new c(drawable2);
        }
        return null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public /* bridge */ /* synthetic */ boolean b(Drawable drawable, o oVar) {
        return true;
    }
}
