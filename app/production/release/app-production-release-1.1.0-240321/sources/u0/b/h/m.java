package u0.b.h;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import u0.b.b;
import u0.b.d.a.a;
import u0.h.j.l;

public class m {
    public final ImageView a;
    public t0 b;
    public t0 c;

    public m(ImageView imageView) {
        this.a = imageView;
    }

    public void a() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            c0.b(drawable);
        }
        if (drawable != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z = true;
            if (i <= 21 && i == 21) {
                if (this.c == null) {
                    this.c = new t0();
                }
                t0 t0Var = this.c;
                t0Var.a = null;
                t0Var.d = false;
                t0Var.b = null;
                t0Var.c = false;
                ColorStateList imageTintList = this.a.getImageTintList();
                if (imageTintList != null) {
                    t0Var.d = true;
                    t0Var.a = imageTintList;
                }
                PorterDuff.Mode imageTintMode = this.a.getImageTintMode();
                if (imageTintMode != null) {
                    t0Var.c = true;
                    t0Var.b = imageTintMode;
                }
                if (t0Var.d || t0Var.c) {
                    j.f(drawable, t0Var, this.a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            t0 t0Var2 = this.b;
            if (t0Var2 != null) {
                j.f(drawable, t0Var2, this.a.getDrawableState());
            }
        }
    }

    public void b(AttributeSet attributeSet, int i) {
        Drawable drawable;
        Drawable drawable2;
        int l;
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.a.getContext();
        int[] iArr = b.f;
        v0 q = v0.q(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.a;
        l.p(imageView, imageView.getContext(), iArr, attributeSet, q.b, i, 0);
        try {
            Drawable drawable3 = this.a.getDrawable();
            if (!(drawable3 != null || (l = q.l(1, -1)) == -1 || (drawable3 = a.b(this.a.getContext(), l)) == null)) {
                this.a.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                c0.b(drawable3);
            }
            if (q.o(2)) {
                ImageView imageView2 = this.a;
                imageView2.setImageTintList(q.c(2));
                if (!(i2 != 21 || (drawable2 = imageView2.getDrawable()) == null || imageView2.getImageTintList() == null)) {
                    if (drawable2.isStateful()) {
                        drawable2.setState(imageView2.getDrawableState());
                    }
                    imageView2.setImageDrawable(drawable2);
                }
            }
            if (q.o(3)) {
                ImageView imageView3 = this.a;
                imageView3.setImageTintMode(c0.c(q.j(3, -1), null));
                if (!(i2 != 21 || (drawable = imageView3.getDrawable()) == null || imageView3.getImageTintList() == null)) {
                    if (drawable.isStateful()) {
                        drawable.setState(imageView3.getDrawableState());
                    }
                    imageView3.setImageDrawable(drawable);
                }
            }
            q.b.recycle();
        } catch (Throwable th) {
            q.b.recycle();
            throw th;
        }
    }

    public void c(int i) {
        if (i != 0) {
            Drawable b2 = a.b(this.a.getContext(), i);
            if (b2 != null) {
                c0.b(b2);
            }
            this.a.setImageDrawable(b2);
        } else {
            this.a.setImageDrawable(null);
        }
        a();
    }

    public void d(ColorStateList colorStateList) {
        if (this.b == null) {
            this.b = new t0();
        }
        t0 t0Var = this.b;
        t0Var.a = colorStateList;
        t0Var.d = true;
        a();
    }

    public void e(PorterDuff.Mode mode) {
        if (this.b == null) {
            this.b = new t0();
        }
        t0 t0Var = this.b;
        t0Var.b = mode;
        t0Var.c = true;
        a();
    }
}
