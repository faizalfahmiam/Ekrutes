package m0.d.a.p.h;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import m0.d.a.p.i.b;

public abstract class e<Z> extends i<ImageView, Z> {
    public Animatable h;

    public e(ImageView imageView) {
        super(imageView);
    }

    @Override // m0.d.a.p.h.h
    public void b(Z z, b<? super Z> bVar) {
        m(z);
    }

    @Override // m0.d.a.p.h.h
    public void c(Drawable drawable) {
        m(null);
        ((ImageView) this.f).setImageDrawable(drawable);
    }

    @Override // m0.d.a.m.i
    public void d() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // m0.d.a.p.h.h
    public void e(Drawable drawable) {
        m(null);
        ((ImageView) this.f).setImageDrawable(drawable);
    }

    @Override // m0.d.a.p.h.h
    public void g(Drawable drawable) {
        this.g.a();
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
        m(null);
        ((ImageView) this.f).setImageDrawable(drawable);
    }

    @Override // m0.d.a.m.i
    public void i() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.start();
        }
    }

    public abstract void l(Z z);

    public final void m(Z z) {
        l(z);
        if (z instanceof Animatable) {
            Z z2 = z;
            this.h = z2;
            z2.start();
            return;
        }
        this.h = null;
    }
}
