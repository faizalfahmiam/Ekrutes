package o0.i.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import o0.i.a.t;

public class l extends a<ImageView> {
    public e m;

    public l(t tVar, ImageView imageView, w wVar, int i, int i2, int i3, Drawable drawable, String str, Object obj, e eVar, boolean z) {
        super(tVar, imageView, wVar, i, i2, i3, null, str, null, z);
        this.m = eVar;
    }

    @Override // o0.i.a.a
    public void a() {
        this.l = true;
        if (this.m != null) {
            this.m = null;
        }
    }

    @Override // o0.i.a.a
    public void b(Bitmap bitmap, t.d dVar) {
        T t = this.c.get();
        if (t != null) {
            t tVar = this.a;
            u.b(t, tVar.e, bitmap, dVar, this.d, tVar.m);
            e eVar = this.m;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    @Override // o0.i.a.a
    public void c(Exception exc) {
        T t = this.c.get();
        if (t != null) {
            Drawable drawable = t.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).stop();
            }
            int i = this.g;
            if (i != 0) {
                t.setImageResource(i);
            } else {
                Drawable drawable2 = this.h;
                if (drawable2 != null) {
                    t.setImageDrawable(drawable2);
                }
            }
            e eVar = this.m;
            if (eVar != null) {
                eVar.a(exc);
            }
        }
    }
}
