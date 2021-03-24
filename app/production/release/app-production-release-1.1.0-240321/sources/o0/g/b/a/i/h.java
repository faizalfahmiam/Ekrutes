package o0.g.b.a.i;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import com.github.mikephil.charting.charts.RadarChart;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.g.b.a.a.a;
import o0.g.b.a.d.g;
import o0.g.b.a.j.c;
import o0.g.b.a.j.e;
import o0.g.b.a.j.f;

public class h extends e {
    public RadarChart g;
    public Paint h;
    public Paint i;
    public Path j = new Path();
    public Path k = new Path();

    public h(RadarChart radarChart, a aVar, f fVar) {
        super(aVar, fVar);
        this.g = radarChart;
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(2.0f);
        this.d.setColor(Color.rgb(255, 187, (int) R.styleable.AppCompatTheme_windowActionBar));
        Paint paint2 = new Paint(1);
        this.h = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.i = new Paint(1);
    }

    @Override // o0.g.b.a.i.c
    public void a(Canvas canvas) {
        g gVar = (g) this.g.getData();
        int R = ((o0.g.b.a.g.a.g) gVar.e()).R();
        for (T t : gVar.a) {
            if (t.isVisible()) {
                Objects.requireNonNull(this.b);
                Objects.requireNonNull(this.b);
                float sliceAngle = this.g.getSliceAngle();
                float factor = this.g.getFactor();
                c centerOffsets = this.g.getCenterOffsets();
                c b = c.b(0.0f, 0.0f);
                Path path = this.j;
                path.reset();
                boolean z = false;
                for (int i2 = 0; i2 < t.R(); i2++) {
                    this.c.setColor(t.d0(i2));
                    e.f(centerOffsets, (((o0.g.b.a.d.h) t.X(i2)).f - this.g.getYChartMin()) * factor * 1.0f, this.g.getRotationAngle() + (((float) i2) * sliceAngle * 1.0f), b);
                    if (!Float.isNaN(b.b)) {
                        if (!z) {
                            path.moveTo(b.b, b.c);
                            z = true;
                        } else {
                            path.lineTo(b.b, b.c);
                        }
                    }
                }
                if (t.R() > R) {
                    path.lineTo(centerOffsets.b, centerOffsets.c);
                }
                path.close();
                if (t.Y()) {
                    Drawable N = t.N();
                    if (N != null) {
                        DisplayMetrics displayMetrics = e.a;
                        int save = canvas.save();
                        canvas.clipPath(path);
                        RectF rectF = this.a.a;
                        N.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        N.draw(canvas);
                        canvas.restoreToCount(save);
                    } else {
                        int g2 = (t.g() & 16777215) | (t.k() << 24);
                        DisplayMetrics displayMetrics2 = e.a;
                        int save2 = canvas.save();
                        canvas.clipPath(path);
                        canvas.drawColor(g2);
                        canvas.restoreToCount(save2);
                    }
                }
                this.c.setStrokeWidth(t.v());
                this.c.setStyle(Paint.Style.STROKE);
                if (!t.Y() || t.k() < 255) {
                    canvas.drawPath(path, this.c);
                }
                c.d.c(centerOffsets);
                c.d.c(b);
            }
        }
    }

    @Override // o0.g.b.a.i.c
    public void b(Canvas canvas) {
        float sliceAngle = this.g.getSliceAngle();
        float factor = this.g.getFactor();
        float rotationAngle = this.g.getRotationAngle();
        c centerOffsets = this.g.getCenterOffsets();
        this.h.setStrokeWidth(this.g.getWebLineWidth());
        this.h.setColor(this.g.getWebColor());
        this.h.setAlpha(this.g.getWebAlpha());
        int skipWebLineCount = this.g.getSkipWebLineCount() + 1;
        int R = ((o0.g.b.a.g.a.g) ((g) this.g.getData()).e()).R();
        c b = c.b(0.0f, 0.0f);
        for (int i2 = 0; i2 < R; i2 += skipWebLineCount) {
            e.f(centerOffsets, this.g.getYRange() * factor, (((float) i2) * sliceAngle) + rotationAngle, b);
            canvas.drawLine(centerOffsets.b, centerOffsets.c, b.b, b.c, this.h);
        }
        c.d.c(b);
        this.h.setStrokeWidth(this.g.getWebLineWidthInner());
        this.h.setColor(this.g.getWebColorInner());
        this.h.setAlpha(this.g.getWebAlpha());
        int i3 = this.g.getYAxis().h;
        c b2 = c.b(0.0f, 0.0f);
        c b3 = c.b(0.0f, 0.0f);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            while (i5 < ((g) this.g.getData()).c()) {
                float yChartMin = (this.g.getYAxis().f[i4] - this.g.getYChartMin()) * factor;
                e.f(centerOffsets, yChartMin, (((float) i5) * sliceAngle) + rotationAngle, b2);
                i5++;
                e.f(centerOffsets, yChartMin, (((float) i5) * sliceAngle) + rotationAngle, b3);
                canvas.drawLine(b2.b, b2.c, b3.b, b3.c, this.h);
            }
        }
        c.d.c(b2);
        c.d.c(b3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0067  */
    @Override // o0.g.b.a.i.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(android.graphics.Canvas r19, o0.g.b.a.f.b[] r20) {
        /*
        // Method dump skipped, instructions count: 463
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.b.a.i.h.c(android.graphics.Canvas, o0.g.b.a.f.b[]):void");
    }

    @Override // o0.g.b.a.i.c
    public void e(Canvas canvas) {
        int i2;
        int i3;
        o0.g.b.a.g.a.g gVar;
        int i4;
        c cVar;
        h hVar = this;
        Objects.requireNonNull(hVar.b);
        Objects.requireNonNull(hVar.b);
        float sliceAngle = hVar.g.getSliceAngle();
        float factor = hVar.g.getFactor();
        c centerOffsets = hVar.g.getCenterOffsets();
        c b = c.b(0.0f, 0.0f);
        c b2 = c.b(0.0f, 0.0f);
        float d = e.d(5.0f);
        int i5 = 0;
        while (i5 < ((g) hVar.g.getData()).b()) {
            o0.g.b.a.g.a.g gVar2 = (o0.g.b.a.g.a.g) ((g) hVar.g.getData()).a(i5);
            if (!(gVar2.isVisible() && (gVar2.J() || gVar2.z()))) {
                i2 = i5;
            } else {
                hVar.e.setTypeface(gVar2.e());
                hVar.e.setTextSize(gVar2.P());
                c S = gVar2.S();
                c b3 = c.d.b();
                float f = S.b;
                b3.b = f;
                b3.c = S.c;
                b3.b = e.d(f);
                b3.c = e.d(b3.c);
                int i6 = 0;
                while (i6 < gVar2.R()) {
                    o0.g.b.a.d.h hVar2 = (o0.g.b.a.d.h) gVar2.X(i6);
                    e.f(centerOffsets, (hVar2.f - hVar.g.getYChartMin()) * factor * 1.0f, hVar.g.getRotationAngle() + (((float) i6) * sliceAngle * 1.0f), b);
                    if (gVar2.J()) {
                        i3 = i6;
                        cVar = b3;
                        gVar = gVar2;
                        i4 = i5;
                        d(canvas, gVar2.Q(), hVar2.f, hVar2, i5, b.b, b.c - d, gVar2.m(i6));
                    } else {
                        i3 = i6;
                        cVar = b3;
                        gVar = gVar2;
                        i4 = i5;
                    }
                    i6 = i3 + 1;
                    b3 = cVar;
                    i5 = i4;
                    gVar2 = gVar;
                    hVar = this;
                }
                i2 = i5;
                c.d.c(b3);
            }
            i5 = i2 + 1;
            hVar = this;
        }
        c.d.c(centerOffsets);
        c.d.c(b);
        c.d.c(b2);
    }
}
