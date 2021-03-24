package m0.g.b.a.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.karumi.dexter.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import m0.g.b.a.c.h;
import m0.g.b.a.d.d;
import m0.g.b.a.g.a.f;
import m0.g.b.a.i.g;
import m0.g.b.a.j.c;
import m0.g.b.a.j.e;

public class b extends c<d> {
    public boolean P;
    public float[] Q;
    public float[] R;
    public boolean S;
    public boolean T;
    public boolean U;
    public CharSequence V;
    public float W;
    public float a0;
    public boolean b0;
    public float c0;
    public float d0;

    @Override // m0.g.b.a.b.c, m0.g.b.a.b.a
    public void a() {
        super.a();
        if (this.g != null) {
            getDiameter();
            c centerOffsets = getCenterOffsets();
            ((d) this.g).f().D();
            float f = centerOffsets.b;
            throw null;
        }
    }

    @Override // m0.g.b.a.b.a
    public float[] d(m0.g.b.a.f.b bVar) {
        c centerCircleBox = getCenterCircleBox();
        float radius = getRadius();
        float f = (radius / 10.0f) * 3.6f;
        if (this.S) {
            f = (radius - (getHoleRadius() * (radius / 100.0f))) / 2.0f;
        }
        float f2 = radius - f;
        float rotationAngle = getRotationAngle();
        int i = (int) bVar.a;
        float f3 = this.Q[i] / 2.0f;
        double d = (double) f2;
        Objects.requireNonNull(this.z);
        float cos = (float) ((Math.cos(Math.toRadians((double) (((this.R[i] + rotationAngle) - f3) * 1.0f))) * d) + ((double) centerCircleBox.b));
        Objects.requireNonNull(this.z);
        float sin = (float) ((Math.sin(Math.toRadians((double) (((rotationAngle + this.R[i]) - f3) * 1.0f))) * d) + ((double) centerCircleBox.c));
        c.d.c(centerCircleBox);
        return new float[]{cos, sin};
    }

    @Override // m0.g.b.a.b.c, m0.g.b.a.b.a
    public void f() {
        super.f();
        this.w = new g(this, this.z, this.y);
        this.n = null;
        this.x = new m0.g.b.a.f.d(this);
    }

    public float[] getAbsoluteAngles() {
        return this.R;
    }

    public c getCenterCircleBox() {
        throw null;
    }

    public CharSequence getCenterText() {
        return this.V;
    }

    public c getCenterTextOffset() {
        throw null;
    }

    public float getCenterTextRadiusPercent() {
        return this.c0;
    }

    public RectF getCircleBox() {
        return null;
    }

    public float[] getDrawAngles() {
        return this.Q;
    }

    public float getHoleRadius() {
        return this.W;
    }

    public float getMaxAngle() {
        return this.d0;
    }

    @Override // m0.g.b.a.b.c
    public float getRadius() {
        return 0.0f;
    }

    @Override // m0.g.b.a.b.c
    public float getRequiredBaseOffset() {
        return 0.0f;
    }

    @Override // m0.g.b.a.b.c
    public float getRequiredLegendOffset() {
        return this.v.b.getTextSize() * 2.0f;
    }

    public float getTransparentCircleRadius() {
        return this.a0;
    }

    @Override // m0.g.b.a.b.a
    @Deprecated
    public h getXAxis() {
        throw new RuntimeException("PieChart has no XAxis");
    }

    @Override // m0.g.b.a.b.c
    public void j() {
        int c = ((d) this.g).c();
        if (this.Q.length != c) {
            this.Q = new float[c];
        } else {
            for (int i = 0; i < c; i++) {
                this.Q[i] = 0.0f;
            }
        }
        if (this.R.length != c) {
            this.R = new float[c];
        } else {
            for (int i2 = 0; i2 < c; i2++) {
                this.R[i2] = 0.0f;
            }
        }
        float g = ((d) this.g).g();
        List<T> list = ((d) this.g).a;
        int i3 = 0;
        for (int i4 = 0; i4 < ((d) this.g).b(); i4++) {
            f fVar = (f) list.get(i4);
            for (int i5 = 0; i5 < fVar.R(); i5++) {
                this.Q[i3] = (Math.abs(((m0.g.b.a.d.f) fVar.X(i5)).f) / g) * this.d0;
                float[] fArr = this.R;
                if (i3 == 0) {
                    fArr[i3] = this.Q[i3];
                } else {
                    fArr[i3] = fArr[i3 - 1] + this.Q[i3];
                }
                i3++;
            }
        }
    }

    @Override // m0.g.b.a.b.c
    public int m(float f) {
        float e = e.e(f - getRotationAngle());
        int i = 0;
        while (true) {
            float[] fArr = this.R;
            if (i >= fArr.length) {
                return -1;
            }
            if (fArr[i] > e) {
                return i;
            }
            i++;
        }
    }

    @Override // m0.g.b.a.b.a
    public void onDetachedFromWindow() {
        m0.g.b.a.i.c cVar = this.w;
        if (cVar != null && (cVar instanceof g)) {
            g gVar = (g) cVar;
            Canvas canvas = gVar.q;
            if (canvas != null) {
                canvas.setBitmap(null);
                gVar.q = null;
            }
            WeakReference<Bitmap> weakReference = gVar.p;
            if (weakReference != null) {
                Bitmap bitmap = weakReference.get();
                if (bitmap != null) {
                    bitmap.recycle();
                }
                gVar.p.clear();
                gVar.p = null;
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // m0.g.b.a.b.a
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g != null) {
            this.w.a(canvas);
            if (i()) {
                this.w.c(canvas, this.F);
            }
            this.w.b(canvas);
            this.w.e(canvas);
            this.v.c(canvas);
            b(canvas);
            c(canvas);
        }
    }

    public void setCenterText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = BuildConfig.FLAVOR;
        }
        this.V = charSequence;
    }

    public void setCenterTextColor(int i) {
        ((g) this.w).j.setColor(i);
    }

    public void setCenterTextRadiusPercent(float f) {
        this.c0 = f;
    }

    public void setCenterTextSize(float f) {
        ((g) this.w).j.setTextSize(e.d(f));
    }

    public void setCenterTextSizePixels(float f) {
        ((g) this.w).j.setTextSize(f);
    }

    public void setCenterTextTypeface(Typeface typeface) {
        ((g) this.w).j.setTypeface(typeface);
    }

    public void setDrawCenterText(boolean z) {
        this.b0 = z;
    }

    public void setDrawEntryLabels(boolean z) {
        this.P = z;
    }

    public void setDrawHoleEnabled(boolean z) {
        this.S = z;
    }

    @Deprecated
    public void setDrawSliceText(boolean z) {
        this.P = z;
    }

    public void setDrawSlicesUnderHole(boolean z) {
        this.T = z;
    }

    public void setEntryLabelColor(int i) {
        ((g) this.w).k.setColor(i);
    }

    public void setEntryLabelTextSize(float f) {
        ((g) this.w).k.setTextSize(e.d(f));
    }

    public void setEntryLabelTypeface(Typeface typeface) {
        ((g) this.w).k.setTypeface(typeface);
    }

    public void setHoleColor(int i) {
        ((g) this.w).g.setColor(i);
    }

    public void setHoleRadius(float f) {
        this.W = f;
    }

    public void setMaxAngle(float f) {
        if (f > 360.0f) {
            f = 360.0f;
        }
        if (f < 90.0f) {
            f = 90.0f;
        }
        this.d0 = f;
    }

    public void setTransparentCircleAlpha(int i) {
        ((g) this.w).h.setAlpha(i);
    }

    public void setTransparentCircleColor(int i) {
        Paint paint = ((g) this.w).h;
        int alpha = paint.getAlpha();
        paint.setColor(i);
        paint.setAlpha(alpha);
    }

    public void setTransparentCircleRadius(float f) {
        this.a0 = f;
    }

    public void setUsePercentValues(boolean z) {
        this.U = z;
    }
}
