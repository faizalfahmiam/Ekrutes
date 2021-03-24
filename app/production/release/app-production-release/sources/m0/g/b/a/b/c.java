package m0.g.b.a.b;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import m0.g.b.a.d.b;
import m0.g.b.a.g.a.d;
import m0.g.b.a.h.a;
import m0.g.b.a.j.e;

public abstract class c<T extends b<? extends d<? extends m0.g.b.a.d.c>>> extends a<T> {
    public float L = 270.0f;
    public float M = 270.0f;
    public boolean N = true;
    public float O = 0.0f;

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0145, code lost:
        if (r2 != 2) goto L_0x0147;
     */
    @Override // m0.g.b.a.b.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a() {
        /*
        // Method dump skipped, instructions count: 508
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.g.b.a.b.c.a():void");
    }

    public void computeScroll() {
        a aVar = this.s;
        if (aVar instanceof m0.g.b.a.h.d) {
            m0.g.b.a.h.d dVar = (m0.g.b.a.h.d) aVar;
            if (dVar.o != 0.0f) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                dVar.o = ((c) dVar.j).getDragDecelerationFrictionCoef() * dVar.o;
                c cVar = (c) dVar.j;
                cVar.setRotationAngle((dVar.o * (((float) (currentAnimationTimeMillis - dVar.n)) / 1000.0f)) + cVar.getRotationAngle());
                dVar.n = currentAnimationTimeMillis;
                if (((double) Math.abs(dVar.o)) >= 0.001d) {
                    T t = dVar.j;
                    DisplayMetrics displayMetrics = e.a;
                    t.postInvalidateOnAnimation();
                    return;
                }
                dVar.o = 0.0f;
            }
        }
    }

    @Override // m0.g.b.a.b.a
    public void f() {
        super.f();
        this.s = new m0.g.b.a.h.d(this);
    }

    @Override // m0.g.b.a.b.a
    public void g() {
        if (this.g != null) {
            j();
            if (this.q != null) {
                this.v.a(this.g);
            }
            a();
        }
    }

    public float getDiameter() {
        RectF rectF = this.y.a;
        rectF.left = getExtraLeftOffset() + rectF.left;
        rectF.top = getExtraTopOffset() + rectF.top;
        rectF.right -= getExtraRightOffset();
        rectF.bottom -= getExtraBottomOffset();
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // m0.g.b.a.b.a
    public int getMaxVisibleCount() {
        return this.g.c();
    }

    public float getMinOffset() {
        return this.O;
    }

    public abstract float getRadius();

    public float getRawRotationAngle() {
        return this.M;
    }

    public abstract float getRequiredBaseOffset();

    public abstract float getRequiredLegendOffset();

    public float getRotationAngle() {
        return this.L;
    }

    @Override // m0.g.b.a.b.a
    public float getYChartMax() {
        return 0.0f;
    }

    @Override // m0.g.b.a.b.a
    public float getYChartMin() {
        return 0.0f;
    }

    public void j() {
    }

    public float k(float f, float f2) {
        m0.g.b.a.j.c centerOffsets = getCenterOffsets();
        float f3 = centerOffsets.b;
        float f4 = f > f3 ? f - f3 : f3 - f;
        float f5 = centerOffsets.c;
        float sqrt = (float) Math.sqrt(Math.pow((double) (f2 > f5 ? f2 - f5 : f5 - f2), 2.0d) + Math.pow((double) f4, 2.0d));
        m0.g.b.a.j.c.d.c(centerOffsets);
        return sqrt;
    }

    public float l(float f, float f2) {
        m0.g.b.a.j.c centerOffsets = getCenterOffsets();
        double d = (double) (f - centerOffsets.b);
        double d2 = (double) (f2 - centerOffsets.c);
        float degrees = (float) Math.toDegrees(Math.acos(d2 / Math.sqrt((d2 * d2) + (d * d))));
        if (f > centerOffsets.b) {
            degrees = 360.0f - degrees;
        }
        float f3 = degrees + 90.0f;
        if (f3 > 360.0f) {
            f3 -= 360.0f;
        }
        m0.g.b.a.j.c.d.c(centerOffsets);
        return f3;
    }

    public abstract int m(float f);

    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        return (!this.o || (aVar = this.s) == null) ? super.onTouchEvent(motionEvent) : ((m0.g.b.a.h.d) aVar).onTouch(this, motionEvent);
    }

    public void setMinOffset(float f) {
        this.O = f;
    }

    public void setRotationAngle(float f) {
        this.M = f;
        this.L = e.e(f);
    }

    public void setRotationEnabled(boolean z) {
        this.N = z;
    }
}
