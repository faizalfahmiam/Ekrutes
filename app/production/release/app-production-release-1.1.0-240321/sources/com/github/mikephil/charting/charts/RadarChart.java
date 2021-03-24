package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.g.b.a.b.c;
import o0.g.b.a.c.i;
import o0.g.b.a.d.g;
import o0.g.b.a.f.f;
import o0.g.b.a.i.h;
import o0.g.b.a.i.k;
import o0.g.b.a.i.m;
import o0.g.b.a.j.e;

public class RadarChart extends c<g> {
    public float P = 2.5f;
    public float Q = 1.5f;
    public int R = Color.rgb((int) R.styleable.AppCompatTheme_windowMinWidthMajor, (int) R.styleable.AppCompatTheme_windowMinWidthMajor, (int) R.styleable.AppCompatTheme_windowMinWidthMajor);
    public int S = Color.rgb((int) R.styleable.AppCompatTheme_windowMinWidthMajor, (int) R.styleable.AppCompatTheme_windowMinWidthMajor, (int) R.styleable.AppCompatTheme_windowMinWidthMajor);
    public int T = 150;
    public boolean U = true;
    public int V = 0;
    public i W;
    public m a0;
    public k b0;

    public RadarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // o0.g.b.a.b.a, o0.g.b.a.b.c
    public void f() {
        super.f();
        this.W = new i(i.a.LEFT);
        this.P = e.d(1.5f);
        this.Q = e.d(0.75f);
        this.w = new h(this, this.z, this.y);
        this.a0 = new m(this.y, this.W, this);
        this.b0 = new k(this.y, this.n, this);
        this.x = new f(this);
    }

    @Override // o0.g.b.a.b.a, o0.g.b.a.b.c
    public void g() {
        if (this.g != null) {
            j();
            m mVar = this.a0;
            i iVar = this.W;
            float f = iVar.o;
            float f2 = iVar.n;
            Objects.requireNonNull(iVar);
            o0.g.b.a.j.f fVar = mVar.a;
            if (fVar != null && fVar.a() > 10.0f) {
                o0.g.b.a.j.f fVar2 = mVar.a;
                float f3 = fVar2.g;
                float f4 = fVar2.d;
                if (!(f3 <= f4 && f4 <= 1.0f)) {
                    float f5 = fVar2.a.left;
                    throw null;
                }
            }
            mVar.a(f, f2);
            k kVar = this.b0;
            o0.g.b.a.c.h hVar = this.n;
            kVar.a(hVar.o, hVar.n, false);
            o0.g.b.a.c.e eVar = this.q;
            if (eVar != null) {
                Objects.requireNonNull(eVar);
                this.v.a(this.g);
            }
            a();
        }
    }

    public float getFactor() {
        RectF rectF = this.y.a;
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) / this.W.p;
    }

    @Override // o0.g.b.a.b.c
    public float getRadius() {
        RectF rectF = this.y.a;
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // o0.g.b.a.b.c
    public float getRequiredBaseOffset() {
        Objects.requireNonNull(this.n);
        o0.g.b.a.c.h hVar = this.n;
        return hVar.l ? (float) hVar.q : e.d(10.0f);
    }

    @Override // o0.g.b.a.b.c
    public float getRequiredLegendOffset() {
        return this.v.b.getTextSize() * 4.0f;
    }

    public int getSkipWebLineCount() {
        return this.V;
    }

    public float getSliceAngle() {
        return 360.0f / ((float) ((o0.g.b.a.g.a.g) ((g) this.g).e()).R());
    }

    public int getWebAlpha() {
        return this.T;
    }

    public int getWebColor() {
        return this.R;
    }

    public int getWebColorInner() {
        return this.S;
    }

    public float getWebLineWidth() {
        return this.P;
    }

    public float getWebLineWidthInner() {
        return this.Q;
    }

    public i getYAxis() {
        return this.W;
    }

    @Override // o0.g.b.a.b.a, o0.g.b.a.b.c
    public float getYChartMax() {
        return this.W.n;
    }

    @Override // o0.g.b.a.b.a, o0.g.b.a.b.c
    public float getYChartMin() {
        return this.W.o;
    }

    public float getYRange() {
        return this.W.p;
    }

    @Override // o0.g.b.a.b.c
    public void j() {
        i iVar = this.W;
        Objects.requireNonNull((g) this.g);
        Objects.requireNonNull((g) this.g);
        iVar.c(Float.MAX_VALUE, -3.4028235E38f);
        o0.g.b.a.c.h hVar = this.n;
        Objects.requireNonNull(hVar);
        float f = 0.0f;
        float R2 = ((float) ((o0.g.b.a.g.a.g) ((g) this.g).e()).R()) + 0.0f;
        if (Math.abs(R2 - 0.0f) == 0.0f) {
            R2 += 1.0f;
            f = -1.0f;
        }
        hVar.o = f;
        hVar.n = R2;
        hVar.p = Math.abs(R2 - f);
    }

    @Override // o0.g.b.a.b.c
    public int m(float f) {
        float e = e.e(f - getRotationAngle());
        float sliceAngle = getSliceAngle();
        int R2 = ((o0.g.b.a.g.a.g) ((g) this.g).e()).R();
        int i = 0;
        while (i < R2) {
            int i2 = i + 1;
            if ((((float) i2) * sliceAngle) - (sliceAngle / 2.0f) > e) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    @Override // o0.g.b.a.b.a
    public void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.g != null) {
            Objects.requireNonNull(this.n);
            k kVar = this.b0;
            o0.g.b.a.c.h hVar = this.n;
            int i = 0;
            kVar.a(hVar.o, hVar.n, false);
            k kVar2 = this.b0;
            Objects.requireNonNull(kVar2.g);
            if (kVar2.g.l) {
                o0.g.b.a.j.c b = o0.g.b.a.j.c.b(0.5f, 0.25f);
                Paint paint = kVar2.d;
                Objects.requireNonNull(kVar2.g);
                paint.setTypeface(null);
                kVar2.d.setTextSize(kVar2.g.c);
                kVar2.d.setColor(kVar2.g.d);
                float sliceAngle = kVar2.h.getSliceAngle();
                float factor = kVar2.h.getFactor();
                o0.g.b.a.j.c centerOffsets = kVar2.h.getCenterOffsets();
                o0.g.b.a.j.c b2 = o0.g.b.a.j.c.b(0.0f, 0.0f);
                int i2 = 0;
                while (i2 < ((o0.g.b.a.g.a.g) ((g) kVar2.h.getData()).e()).R()) {
                    float f2 = (float) i2;
                    String format = kVar2.g.b().a.format((double) f2);
                    e.f(centerOffsets, (((float) kVar2.g.q) / 2.0f) + (kVar2.h.getYRange() * factor), (kVar2.h.getRotationAngle() + (f2 * sliceAngle)) % 360.0f, b2);
                    float f3 = b2.b;
                    float f4 = b2.c - (((float) kVar2.g.r) / 2.0f);
                    Paint paint2 = kVar2.d;
                    float fontMetrics = paint2.getFontMetrics(e.h);
                    paint2.getTextBounds(format, i, format.length(), e.g);
                    float f5 = 0.0f - ((float) e.g.left);
                    float f6 = (-e.h.ascent) + 0.0f;
                    Paint.Align textAlign = paint2.getTextAlign();
                    paint2.setTextAlign(Paint.Align.LEFT);
                    if (b.b == 0.0f && b.c == 0.0f) {
                        f = factor;
                    } else {
                        f = factor;
                        f5 -= ((float) e.g.width()) * b.b;
                        f6 -= fontMetrics * b.c;
                    }
                    canvas.drawText(format, f5 + f3, f6 + f4, paint2);
                    paint2.setTextAlign(textAlign);
                    i2++;
                    kVar2 = kVar2;
                    sliceAngle = sliceAngle;
                    factor = f;
                    i = 0;
                }
                o0.g.b.a.j.c.d.c(centerOffsets);
                o0.g.b.a.j.c.d.c(b2);
                o0.g.b.a.j.c.d.c(b);
            }
            if (this.U) {
                this.w.b(canvas);
            }
            Objects.requireNonNull(this.W);
            Objects.requireNonNull(this.W);
            this.w.a(canvas);
            if (i()) {
                this.w.c(canvas, this.F);
            }
            Objects.requireNonNull(this.W);
            Objects.requireNonNull(this.W);
            this.a0.b(canvas);
            m mVar = this.a0;
            Objects.requireNonNull(mVar.g);
            if (mVar.g.l) {
                mVar.d.setTypeface(null);
                mVar.d.setTextSize(mVar.g.c);
                mVar.d.setColor(mVar.g.d);
                o0.g.b.a.j.c centerOffsets2 = mVar.i.getCenterOffsets();
                o0.g.b.a.j.c b3 = o0.g.b.a.j.c.b(0.0f, 0.0f);
                float factor2 = mVar.i.getFactor();
                i iVar = mVar.g;
                boolean z = iVar.r;
                int i3 = iVar.h;
                if (!z) {
                    i3--;
                }
                for (int i4 = !iVar.q ? 1 : 0; i4 < i3; i4++) {
                    i iVar2 = mVar.g;
                    e.f(centerOffsets2, (iVar2.f[i4] - iVar2.o) * factor2, mVar.i.getRotationAngle(), b3);
                    canvas.drawText(mVar.g.a(i4), b3.b + 10.0f, b3.c, mVar.d);
                }
                o0.g.b.a.j.c.d.c(centerOffsets2);
                o0.g.b.a.j.c.d.c(b3);
            }
            this.w.e(canvas);
            this.v.c(canvas);
            b(canvas);
            c(canvas);
        }
    }

    public void setDrawWeb(boolean z) {
        this.U = z;
    }

    public void setSkipWebLineCount(int i) {
        this.V = Math.max(0, i);
    }

    public void setWebAlpha(int i) {
        this.T = i;
    }

    public void setWebColor(int i) {
        this.R = i;
    }

    public void setWebColorInner(int i) {
        this.S = i;
    }

    public void setWebLineWidth(float f) {
        this.P = e.d(f);
    }

    public void setWebLineWidthInner(float f) {
        this.Q = e.d(f);
    }
}
