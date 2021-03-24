package o0.d.a.l.w.g;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.karumi.dexter.R;
import o0.d.a.b;
import o0.d.a.l.s;
import o0.d.a.l.w.g.g;
import u0.x.f;

public class c extends Drawable implements g.b, Animatable {
    public final a f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j = true;
    public int k;
    public int l = -1;
    public boolean m;
    public Paint n;
    public Rect o;

    public static final class a extends Drawable.ConstantState {
        public final g a;

        public a(g gVar) {
            this.a = gVar;
        }

        public int getChangingConfigurations() {
            return 0;
        }

        public Drawable newDrawable() {
            return new c(this);
        }

        public Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    public c(Context context, o0.d.a.k.a aVar, s<Bitmap> sVar, int i2, int i3, Bitmap bitmap) {
        a aVar2 = new a(new g(b.b(context), aVar, i2, i3, sVar, bitmap));
        this.f = aVar2;
    }

    @Override // o0.d.a.l.w.g.g.b
    public void a() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        g gVar = this.f.a;
        g.a aVar = gVar.i;
        if ((aVar != null ? aVar.j : -1) == gVar.a.d() - 1) {
            this.k++;
        }
        int i2 = this.l;
        if (i2 != -1 && this.k >= i2) {
            stop();
        }
    }

    public Bitmap b() {
        return this.f.a.l;
    }

    public final Paint c() {
        if (this.n == null) {
            this.n = new Paint(2);
        }
        return this.n;
    }

    public final void d() {
        f.a(!this.i, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f.a.a.d() != 1) {
            if (!this.g) {
                this.g = true;
                g gVar = this.f.a;
                if (gVar.j) {
                    throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
                } else if (!gVar.c.contains(this)) {
                    boolean isEmpty = gVar.c.isEmpty();
                    gVar.c.add(this);
                    if (isEmpty && !gVar.f) {
                        gVar.f = true;
                        gVar.j = false;
                        gVar.a();
                    }
                } else {
                    throw new IllegalStateException("Cannot subscribe twice in a row");
                }
            } else {
                return;
            }
        }
        invalidateSelf();
    }

    public void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!this.i) {
            if (this.m) {
                int intrinsicWidth = getIntrinsicWidth();
                int intrinsicHeight = getIntrinsicHeight();
                Rect bounds = getBounds();
                if (this.o == null) {
                    this.o = new Rect();
                }
                Gravity.apply(R.styleable.AppCompatTheme_windowFixedHeightMinor, intrinsicWidth, intrinsicHeight, bounds, this.o);
                this.m = false;
            }
            g gVar = this.f.a;
            g.a aVar = gVar.i;
            if (aVar != null) {
                bitmap = aVar.l;
            } else {
                bitmap = gVar.l;
            }
            if (this.o == null) {
                this.o = new Rect();
            }
            canvas.drawBitmap(bitmap, (Rect) null, this.o, c());
        }
    }

    public final void e() {
        this.g = false;
        g gVar = this.f.a;
        gVar.c.remove(this);
        if (gVar.c.isEmpty()) {
            gVar.f = false;
        }
    }

    public Drawable.ConstantState getConstantState() {
        return this.f;
    }

    public int getIntrinsicHeight() {
        return this.f.a.q;
    }

    public int getIntrinsicWidth() {
        return this.f.a.p;
    }

    public int getOpacity() {
        return -2;
    }

    public boolean isRunning() {
        return this.g;
    }

    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.m = true;
    }

    public void setAlpha(int i2) {
        c().setAlpha(i2);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        c().setColorFilter(colorFilter);
    }

    public boolean setVisible(boolean z, boolean z2) {
        f.a(!this.i, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.j = z;
        if (!z) {
            e();
        } else if (this.h) {
            d();
        }
        return super.setVisible(z, z2);
    }

    public void start() {
        this.h = true;
        this.k = 0;
        if (this.j) {
            d();
        }
    }

    public void stop() {
        this.h = false;
        e();
    }

    public c(a aVar) {
        this.f = aVar;
    }
}
