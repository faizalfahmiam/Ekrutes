package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import com.karumi.dexter.R;
import o0.k.a.a;
import o0.k.a.i.d;
import o0.k.a.m.e;

public class OverlayView extends View {
    public int A = -1;
    public int B = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
    public int C = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_min_size);
    public int D = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
    public d E;
    public boolean F;
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public int h;
    public int i;
    public float[] j;
    public int k;
    public int l;
    public float m;
    public float[] n = null;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public Path s = new Path();
    public Paint t = new Paint(1);
    public Paint u = new Paint(1);
    public Paint v = new Paint(1);
    public Paint w = new Paint(1);
    public int x = 0;
    public float y = -1.0f;
    public float z = -1.0f;

    public OverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public final void a() {
        this.j = a.A0(this.f);
        a.w0(this.f);
        this.n = null;
        this.s.reset();
        this.s.addCircle(this.f.centerX(), this.f.centerY(), Math.min(this.f.width(), this.f.height()) / 2.0f, Path.Direction.CW);
    }

    public RectF getCropViewRect() {
        return this.f;
    }

    public int getFreestyleCropMode() {
        return this.x;
    }

    public d getOverlayViewChangeListener() {
        return this.E;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        if (this.q) {
            canvas.clipPath(this.s, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.r);
        canvas.restore();
        if (this.q) {
            canvas.drawCircle(this.f.centerX(), this.f.centerY(), Math.min(this.f.width(), this.f.height()) / 2.0f, this.t);
        }
        if (this.p) {
            if (this.n == null && !this.f.isEmpty()) {
                this.n = new float[((this.l * 4) + (this.k * 4))];
                int i2 = 0;
                for (int i3 = 0; i3 < this.k; i3++) {
                    float[] fArr = this.n;
                    int i4 = i2 + 1;
                    RectF rectF = this.f;
                    fArr[i2] = rectF.left;
                    int i5 = i4 + 1;
                    float f2 = ((float) i3) + 1.0f;
                    float height = (f2 / ((float) (this.k + 1))) * rectF.height();
                    RectF rectF2 = this.f;
                    fArr[i4] = height + rectF2.top;
                    float[] fArr2 = this.n;
                    int i6 = i5 + 1;
                    fArr2[i5] = rectF2.right;
                    i2 = i6 + 1;
                    fArr2[i6] = ((f2 / ((float) (this.k + 1))) * rectF2.height()) + this.f.top;
                }
                for (int i7 = 0; i7 < this.l; i7++) {
                    float[] fArr3 = this.n;
                    int i8 = i2 + 1;
                    float f3 = ((float) i7) + 1.0f;
                    float width = (f3 / ((float) (this.l + 1))) * this.f.width();
                    RectF rectF3 = this.f;
                    fArr3[i2] = width + rectF3.left;
                    float[] fArr4 = this.n;
                    int i9 = i8 + 1;
                    fArr4[i8] = rectF3.top;
                    int i10 = i9 + 1;
                    float width2 = (f3 / ((float) (this.l + 1))) * rectF3.width();
                    RectF rectF4 = this.f;
                    fArr4[i9] = width2 + rectF4.left;
                    i2 = i10 + 1;
                    this.n[i10] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.n;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.u);
            }
        }
        if (this.o) {
            canvas.drawRect(this.f, this.v);
        }
        if (this.x != 0) {
            canvas.save();
            this.g.set(this.f);
            RectF rectF5 = this.g;
            int i11 = this.D;
            rectF5.inset((float) i11, (float) (-i11));
            canvas.clipRect(this.g, Region.Op.DIFFERENCE);
            this.g.set(this.f);
            RectF rectF6 = this.g;
            int i12 = this.D;
            rectF6.inset((float) (-i12), (float) i12);
            canvas.clipRect(this.g, Region.Op.DIFFERENCE);
            canvas.drawRect(this.f, this.w);
            canvas.restore();
        }
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        if (z2) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.h = (getWidth() - getPaddingRight()) - paddingLeft;
            this.i = (getHeight() - getPaddingBottom()) - paddingTop;
            if (this.F) {
                this.F = false;
                setTargetAspectRatio(this.m);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:80:0x019f, code lost:
        if (r16 == false) goto L_0x01a7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
        // Method dump skipped, instructions count: 463
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis.ucrop.view.OverlayView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCircleDimmedLayer(boolean z2) {
        this.q = z2;
    }

    public void setCropFrameColor(int i2) {
        this.v.setColor(i2);
    }

    public void setCropFrameStrokeWidth(int i2) {
        this.v.setStrokeWidth((float) i2);
    }

    public void setCropGridColor(int i2) {
        this.u.setColor(i2);
    }

    public void setCropGridColumnCount(int i2) {
        this.l = i2;
        this.n = null;
    }

    public void setCropGridRowCount(int i2) {
        this.k = i2;
        this.n = null;
    }

    public void setCropGridStrokeWidth(int i2) {
        this.u.setStrokeWidth((float) i2);
    }

    public void setDimmedColor(int i2) {
        this.r = i2;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z2) {
        this.x = z2 ? 1 : 0;
    }

    public void setFreestyleCropMode(int i2) {
        this.x = i2;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(d dVar) {
        this.E = dVar;
    }

    public void setShowCropFrame(boolean z2) {
        this.o = z2;
    }

    public void setShowCropGrid(boolean z2) {
        this.p = z2;
    }

    public void setTargetAspectRatio(float f2) {
        this.m = f2;
        int i2 = this.h;
        if (i2 > 0) {
            int i3 = (int) (((float) i2) / f2);
            int i4 = this.i;
            if (i3 > i4) {
                int i5 = (int) (((float) i4) * f2);
                int i6 = (i2 - i5) / 2;
                this.f.set((float) (getPaddingLeft() + i6), (float) getPaddingTop(), (float) (getPaddingLeft() + i5 + i6), (float) (getPaddingTop() + this.i));
            } else {
                int i7 = (i4 - i3) / 2;
                this.f.set((float) getPaddingLeft(), (float) (getPaddingTop() + i7), (float) (getPaddingLeft() + this.h), (float) (getPaddingTop() + i3 + i7));
            }
            d dVar = this.E;
            if (dVar != null) {
                ((e) dVar).a.f.setCropRect(this.f);
            }
            a();
            postInvalidate();
            return;
        }
        this.F = true;
    }
}
