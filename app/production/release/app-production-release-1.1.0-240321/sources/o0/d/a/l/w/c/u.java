package o0.d.a.l.w.c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.Objects;
import o0.d.a.l.u.s;
import o0.d.a.l.u.w;

public final class u implements w<BitmapDrawable>, s {
    public final Resources f;
    public final w<Bitmap> g;

    public u(Resources resources, w<Bitmap> wVar) {
        Objects.requireNonNull(resources, "Argument must not be null");
        this.f = resources;
        this.g = wVar;
    }

    public static w<BitmapDrawable> e(Resources resources, w<Bitmap> wVar) {
        if (wVar == null) {
            return null;
        }
        return new u(resources, wVar);
    }

    @Override // o0.d.a.l.u.s
    public void a() {
        w<Bitmap> wVar = this.g;
        if (wVar instanceof s) {
            ((s) wVar).a();
        }
    }

    @Override // o0.d.a.l.u.w
    public int b() {
        return this.g.b();
    }

    @Override // o0.d.a.l.u.w
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // o0.d.a.l.u.w
    public void d() {
        this.g.d();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // o0.d.a.l.u.w
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f, this.g.get());
    }
}
