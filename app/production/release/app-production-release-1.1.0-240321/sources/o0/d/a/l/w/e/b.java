package o0.d.a.l.w.e;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.Objects;
import o0.d.a.l.u.s;
import o0.d.a.l.u.w;
import o0.d.a.l.w.g.c;

public abstract class b<T extends Drawable> implements w<T>, s {
    public final T f;

    public b(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f = t;
    }

    @Override // o0.d.a.l.u.s
    public void a() {
        Bitmap b;
        T t = this.f;
        if (t instanceof BitmapDrawable) {
            b = ((BitmapDrawable) t).getBitmap();
        } else if (t instanceof c) {
            b = ((c) t).b();
        } else {
            return;
        }
        b.prepareToDraw();
    }

    @Override // o0.d.a.l.u.w
    public Object get() {
        Drawable.ConstantState constantState = this.f.getConstantState();
        return constantState == null ? this.f : constantState.newDrawable();
    }
}
