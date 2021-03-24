package o0.k.a.m;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yalantis.ucrop.UCropActivity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import o0.k.a.i.c;
import o0.k.a.m.c;

public class a extends c {
    public Runnable A;
    public float B;
    public float C;
    public int D;
    public int E;
    public long F;
    public final RectF u;
    public final Matrix v;
    public float w;
    public float x;
    public c y;
    public Runnable z;

    /* renamed from: o0.k.a.m.a$a  reason: collision with other inner class name */
    public static class RunnableC0122a implements Runnable {
        public final WeakReference<a> f;
        public final long g;
        public final long h = System.currentTimeMillis();
        public final float i;
        public final float j;
        public final float k;
        public final float l;
        public final float m;
        public final float n;
        public final boolean o;

        public RunnableC0122a(a aVar, long j2, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
            this.f = new WeakReference<>(aVar);
            this.g = j2;
            this.i = f2;
            this.j = f3;
            this.k = f4;
            this.l = f5;
            this.m = f6;
            this.n = f7;
            this.o = z;
        }

        public void run() {
            a aVar = this.f.get();
            if (aVar != null) {
                float min = (float) Math.min(this.g, System.currentTimeMillis() - this.h);
                float f2 = this.k;
                float f3 = (float) this.g;
                float f4 = (min / f3) - 1.0f;
                float f5 = (f4 * f4 * f4) + 1.0f;
                float f6 = (f2 * f5) + 0.0f;
                float f7 = (f5 * this.l) + 0.0f;
                float d0 = o0.k.a.a.d0(min, 0.0f, this.n, f3);
                if (min < ((float) this.g)) {
                    float[] fArr = aVar.g;
                    aVar.g(f6 - (fArr[0] - this.i), f7 - (fArr[1] - this.j));
                    if (!this.o) {
                        aVar.l(this.m + d0, aVar.u.centerX(), aVar.u.centerY());
                    }
                    if (!aVar.j(aVar.f)) {
                        aVar.post(this);
                    }
                }
            }
        }
    }

    public static class b implements Runnable {
        public final WeakReference<a> f;
        public final long g;
        public final long h = System.currentTimeMillis();
        public final float i;
        public final float j;
        public final float k;
        public final float l;

        public b(a aVar, long j2, float f2, float f3, float f4, float f5) {
            this.f = new WeakReference<>(aVar);
            this.g = j2;
            this.i = f2;
            this.j = f3;
            this.k = f4;
            this.l = f5;
        }

        public void run() {
            a aVar = this.f.get();
            if (aVar != null) {
                float min = (float) Math.min(this.g, System.currentTimeMillis() - this.h);
                float d0 = o0.k.a.a.d0(min, 0.0f, this.j, (float) this.g);
                if (min < ((float) this.g)) {
                    aVar.l(this.i + d0, this.k, this.l);
                    aVar.post(this);
                    return;
                }
                aVar.setImageToWrapCropBounds(true);
            }
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = new RectF();
        this.v = new Matrix();
        this.x = 10.0f;
        this.A = null;
        this.D = 0;
        this.E = 0;
        this.F = 500;
    }

    @Override // o0.k.a.m.c
    public void d() {
        super.d();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = (float) drawable.getIntrinsicWidth();
            float intrinsicHeight = (float) drawable.getIntrinsicHeight();
            if (this.w == 0.0f) {
                this.w = intrinsicWidth / intrinsicHeight;
            }
            int i = this.j;
            float f = (float) i;
            float f2 = this.w;
            int i2 = (int) (f / f2);
            int i3 = this.k;
            if (i2 > i3) {
                float f3 = (float) i3;
                int i4 = (int) (f2 * f3);
                int i5 = (i - i4) / 2;
                this.u.set((float) i5, 0.0f, (float) (i4 + i5), f3);
            } else {
                int i6 = (i3 - i2) / 2;
                this.u.set(0.0f, (float) i6, f, (float) (i2 + i6));
            }
            h(intrinsicWidth, intrinsicHeight);
            float width = this.u.width();
            float height = this.u.height();
            float max = Math.max(this.u.width() / intrinsicWidth, this.u.height() / intrinsicHeight);
            RectF rectF = this.u;
            float f4 = ((height - (intrinsicHeight * max)) / 2.0f) + rectF.top;
            this.i.reset();
            this.i.postScale(max, max);
            this.i.postTranslate(((width - (intrinsicWidth * max)) / 2.0f) + rectF.left, f4);
            setImageMatrix(this.i);
            c cVar = this.y;
            if (cVar != null) {
                ((d) cVar).a.g.setTargetAspectRatio(this.w);
            }
            c.a aVar = this.l;
            if (aVar != null) {
                ((UCropActivity.a) aVar).b(getCurrentScale());
                ((UCropActivity.a) this.l).a(getCurrentAngle());
            }
        }
    }

    @Override // o0.k.a.m.c
    public void f(float f, float f2, float f3) {
        if ((f > 1.0f && getCurrentScale() * f <= getMaxScale()) || (f < 1.0f && getCurrentScale() * f >= getMinScale())) {
            super.f(f, f2, f3);
        }
    }

    public o0.k.a.i.c getCropBoundsChangeListener() {
        return this.y;
    }

    public float getMaxScale() {
        return this.B;
    }

    public float getMinScale() {
        return this.C;
    }

    public float getTargetAspectRatio() {
        return this.w;
    }

    public final void h(float f, float f2) {
        float min = Math.min(Math.min(this.u.width() / f, this.u.width() / f2), Math.min(this.u.height() / f2, this.u.height() / f));
        this.C = min;
        this.B = min * this.x;
    }

    public void i() {
        removeCallbacks(this.z);
        removeCallbacks(this.A);
    }

    public boolean j(float[] fArr) {
        this.v.reset();
        this.v.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.v.mapPoints(copyOf);
        float[] A0 = o0.k.a.a.A0(this.u);
        this.v.mapPoints(A0);
        return o0.k.a.a.b3(copyOf).contains(o0.k.a.a.b3(A0));
    }

    public void k(float f) {
        e(f, this.u.centerX(), this.u.centerY());
    }

    public void l(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            f(f / getCurrentScale(), f2, f3);
        }
    }

    public void setCropBoundsChangeListener(o0.k.a.i.c cVar) {
        this.y = cVar;
    }

    public void setCropRect(RectF rectF) {
        this.w = rectF.width() / rectF.height();
        this.u.set(rectF.left - ((float) getPaddingLeft()), rectF.top - ((float) getPaddingTop()), rectF.right - ((float) getPaddingRight()), rectF.bottom - ((float) getPaddingBottom()));
        Drawable drawable = getDrawable();
        if (drawable != null) {
            h((float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
        }
        setImageToWrapCropBounds(true);
    }

    public void setImageToWrapCropBounds(boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        if (this.p && !j(this.f)) {
            float[] fArr = this.g;
            float f5 = fArr[0];
            float f6 = fArr[1];
            float currentScale = getCurrentScale();
            float centerX = this.u.centerX() - f5;
            float centerY = this.u.centerY() - f6;
            this.v.reset();
            this.v.setTranslate(centerX, centerY);
            float[] fArr2 = this.f;
            float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
            this.v.mapPoints(copyOf);
            boolean j = j(copyOf);
            if (j) {
                this.v.reset();
                this.v.setRotate(-getCurrentAngle());
                float[] fArr3 = this.f;
                float[] copyOf2 = Arrays.copyOf(fArr3, fArr3.length);
                float[] A0 = o0.k.a.a.A0(this.u);
                this.v.mapPoints(copyOf2);
                this.v.mapPoints(A0);
                RectF b3 = o0.k.a.a.b3(copyOf2);
                RectF b32 = o0.k.a.a.b3(A0);
                float f7 = b3.left - b32.left;
                float f8 = b3.top - b32.top;
                float f9 = b3.right - b32.right;
                float f10 = b3.bottom - b32.bottom;
                float[] fArr4 = new float[4];
                if (f7 <= 0.0f) {
                    f7 = 0.0f;
                }
                fArr4[0] = f7;
                if (f8 <= 0.0f) {
                    f8 = 0.0f;
                }
                fArr4[1] = f8;
                if (f9 >= 0.0f) {
                    f9 = 0.0f;
                }
                fArr4[2] = f9;
                if (f10 >= 0.0f) {
                    f10 = 0.0f;
                }
                fArr4[3] = f10;
                this.v.reset();
                this.v.setRotate(getCurrentAngle());
                this.v.mapPoints(fArr4);
                f4 = -(fArr4[0] + fArr4[2]);
                f3 = -(fArr4[1] + fArr4[3]);
                f = currentScale;
                f2 = 0.0f;
            } else {
                RectF rectF = new RectF(this.u);
                this.v.reset();
                this.v.setRotate(getCurrentAngle());
                this.v.mapRect(rectF);
                float[] fArr5 = this.f;
                f = currentScale;
                float[] fArr6 = {(float) Math.sqrt(Math.pow((double) (fArr5[1] - fArr5[3]), 2.0d) + Math.pow((double) (fArr5[0] - fArr5[2]), 2.0d)), (float) Math.sqrt(Math.pow((double) (fArr5[3] - fArr5[5]), 2.0d) + Math.pow((double) (fArr5[2] - fArr5[4]), 2.0d))};
                f4 = centerX;
                f2 = (Math.max(rectF.width() / fArr6[0], rectF.height() / fArr6[1]) * f) - f;
                f3 = centerY;
            }
            if (z2) {
                RunnableC0122a aVar = new RunnableC0122a(this, this.F, f5, f6, f4, f3, f, f2, j);
                this.z = aVar;
                post(aVar);
                return;
            }
            g(f4, f3);
            if (!j) {
                l(f + f2, this.u.centerX(), this.u.centerY());
            }
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(long j) {
        if (j > 0) {
            this.F = j;
            return;
        }
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxResultImageSizeX(int i) {
        this.D = i;
    }

    public void setMaxResultImageSizeY(int i) {
        this.E = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.x = f;
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.w = f;
            return;
        }
        if (f == 0.0f) {
            f = ((float) drawable.getIntrinsicWidth()) / ((float) drawable.getIntrinsicHeight());
        }
        this.w = f;
        o0.k.a.i.c cVar = this.y;
        if (cVar != null) {
            ((d) cVar).a.g.setTargetAspectRatio(f);
        }
    }
}
