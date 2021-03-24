package o0.g.b.a.i;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.karumi.dexter.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import o0.g.b.a.a.a;
import o0.g.b.a.b.b;
import o0.g.b.a.d.d;
import o0.g.b.a.j.c;
import o0.g.b.a.j.e;
import o0.g.b.a.j.f;

public class g extends c {
    public b f;
    public Paint g;
    public Paint h;
    public Paint i;
    public TextPaint j;
    public Paint k;
    public StaticLayout l;
    public CharSequence m;
    public RectF n = new RectF();
    public RectF[] o = {new RectF(), new RectF(), new RectF()};
    public WeakReference<Bitmap> p;
    public Canvas q;
    public Path r = new Path();
    public RectF s = new RectF();
    public Path t = new Path();
    public Path u = new Path();
    public RectF v = new RectF();

    public g(b bVar, a aVar, f fVar) {
        super(aVar, fVar);
        this.f = bVar;
        Paint paint = new Paint(1);
        this.g = paint;
        paint.setColor(-1);
        this.g.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.h = paint2;
        paint2.setColor(-1);
        this.h.setStyle(Paint.Style.FILL);
        this.h.setAlpha(R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle);
        TextPaint textPaint = new TextPaint(1);
        this.j = textPaint;
        textPaint.setColor(-16777216);
        this.j.setTextSize(e.d(12.0f));
        this.e.setTextSize(e.d(13.0f));
        this.e.setColor(-1);
        this.e.setTextAlign(Paint.Align.CENTER);
        Paint paint3 = new Paint(1);
        this.k = paint3;
        paint3.setColor(-1);
        this.k.setTextAlign(Paint.Align.CENTER);
        this.k.setTextSize(e.d(13.0f));
        Paint paint4 = new Paint(1);
        this.i = paint4;
        paint4.setStyle(Paint.Style.STROKE);
    }

    @Override // o0.g.b.a.i.c
    public void a(Canvas canvas) {
        Iterator<T> it;
        int i2;
        int i3;
        o0.g.b.a.g.a.f fVar;
        Iterator<T> it2;
        float[] fArr;
        RectF rectF;
        float f2;
        float f3;
        int i4;
        c cVar;
        boolean z;
        float f4;
        float f5;
        int i5;
        float f6;
        f fVar2 = this.a;
        int i6 = (int) fVar2.b;
        int i7 = (int) fVar2.c;
        WeakReference<Bitmap> weakReference = this.p;
        Bitmap bitmap = weakReference == null ? null : weakReference.get();
        if (!(bitmap != null && bitmap.getWidth() == i6 && bitmap.getHeight() == i7)) {
            if (i6 > 0 && i7 > 0) {
                bitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_4444);
                this.p = new WeakReference<>(bitmap);
                this.q = new Canvas(bitmap);
            } else {
                return;
            }
        }
        bitmap.eraseColor(0);
        Iterator<T> it3 = ((d) this.f.getData()).a.iterator();
        while (it3.hasNext()) {
            o0.g.b.a.g.a.f fVar3 = (o0.g.b.a.g.a.f) it3.next();
            if (!fVar3.isVisible() || fVar3.R() <= 0) {
                it = it3;
            } else {
                float rotationAngle = this.f.getRotationAngle();
                Objects.requireNonNull(this.b);
                Objects.requireNonNull(this.b);
                RectF circleBox = this.f.getCircleBox();
                int R = fVar3.R();
                float[] drawAngles = this.f.getDrawAngles();
                c centerCircleBox = this.f.getCenterCircleBox();
                float radius = this.f.getRadius();
                b bVar = this.f;
                boolean z2 = bVar.S && !bVar.T;
                float holeRadius = z2 ? (bVar.getHoleRadius() / 100.0f) * radius : 0.0f;
                int i8 = 0;
                for (int i9 = 0; i9 < R; i9++) {
                    if (Math.abs(((o0.g.b.a.d.f) fVar3.X(i9)).f) > e.b) {
                        i8++;
                    }
                }
                float g2 = i8 <= 1 ? 0.0f : g(fVar3);
                int i10 = 0;
                float f7 = 0.0f;
                while (i10 < R) {
                    float f8 = drawAngles[i10];
                    if (Math.abs(fVar3.X(i10).f) > e.b) {
                        b bVar2 = this.f;
                        if (bVar2.i()) {
                            int i11 = 0;
                            while (true) {
                                o0.g.b.a.f.b[] bVarArr = bVar2.F;
                                if (i11 >= bVarArr.length) {
                                    break;
                                } else if (((int) bVarArr[i11].a) == i10) {
                                    z = true;
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                        }
                        z = false;
                        if (!z) {
                            boolean z3 = g2 > 0.0f && f8 <= 180.0f;
                            this.c.setColor(fVar3.d0(i10));
                            float f9 = i8 == 1 ? 0.0f : g2 / (radius * 0.017453292f);
                            float f10 = (((f9 / 2.0f) + f7) * 1.0f) + rotationAngle;
                            float f11 = (f8 - f9) * 1.0f;
                            if (f11 < 0.0f) {
                                f11 = 0.0f;
                            }
                            this.r.reset();
                            double d = (double) (f10 * 0.017453292f);
                            it2 = it3;
                            fVar = fVar3;
                            float cos = centerCircleBox.b + (((float) Math.cos(d)) * radius);
                            float sin = centerCircleBox.c + (((float) Math.sin(d)) * radius);
                            int i12 = (f11 > 360.0f ? 1 : (f11 == 360.0f ? 0 : -1));
                            if (i12 < 0 || f11 % 360.0f > e.b) {
                                i3 = R;
                                this.r.moveTo(cos, sin);
                                this.r.arcTo(circleBox, f10, f11);
                            } else {
                                i3 = R;
                                this.r.addCircle(centerCircleBox.b, centerCircleBox.c, radius, Path.Direction.CW);
                            }
                            RectF rectF2 = this.s;
                            float f12 = centerCircleBox.b;
                            float f13 = centerCircleBox.c;
                            rectF2.set(f12 - holeRadius, f13 - holeRadius, f12 + holeRadius, f13 + holeRadius);
                            if (!z2) {
                                f2 = radius;
                                f4 = f11;
                                i2 = i10;
                                rectF = circleBox;
                                i4 = i8;
                                fArr = drawAngles;
                                f3 = holeRadius;
                                f5 = 360.0f;
                            } else if (holeRadius > 0.0f || z3) {
                                if (z3) {
                                    f6 = f11;
                                    rectF = circleBox;
                                    i4 = i8;
                                    fArr = drawAngles;
                                    f3 = holeRadius;
                                    i2 = i10;
                                    i5 = 1;
                                    f2 = radius;
                                    cVar = centerCircleBox;
                                    float f14 = f(centerCircleBox, radius, f8 * 1.0f, cos, sin, f10, f6);
                                    if (f14 < 0.0f) {
                                        f14 = -f14;
                                    }
                                    holeRadius = Math.max(f3, f14);
                                } else {
                                    f2 = radius;
                                    cVar = centerCircleBox;
                                    f6 = f11;
                                    i5 = 1;
                                    i2 = i10;
                                    rectF = circleBox;
                                    i4 = i8;
                                    fArr = drawAngles;
                                    f3 = holeRadius;
                                }
                                float f15 = (i4 == i5 || holeRadius == 0.0f) ? 0.0f : g2 / (holeRadius * 0.017453292f);
                                float f16 = (((f15 / 2.0f) + f7) * 1.0f) + rotationAngle;
                                float f17 = (f8 - f15) * 1.0f;
                                if (f17 < 0.0f) {
                                    f17 = 0.0f;
                                }
                                float f18 = f16 + f17;
                                if (i12 < 0 || f6 % 360.0f > e.b) {
                                    double d2 = (double) (0.017453292f * f18);
                                    this.r.lineTo((((float) Math.cos(d2)) * holeRadius) + cVar.b, (holeRadius * ((float) Math.sin(d2))) + cVar.c);
                                    this.r.arcTo(this.s, f18, -f17);
                                } else {
                                    this.r.addCircle(cVar.b, cVar.c, holeRadius, Path.Direction.CCW);
                                }
                                this.r.close();
                                this.q.drawPath(this.r, this.c);
                                f7 = (f8 * 1.0f) + f7;
                                i10 = i2 + 1;
                                centerCircleBox = cVar;
                                i8 = i4;
                                holeRadius = f3;
                                radius = f2;
                                circleBox = rectF;
                                drawAngles = fArr;
                                it3 = it2;
                                fVar3 = fVar;
                                R = i3;
                            } else {
                                f2 = radius;
                                f4 = f11;
                                f5 = 360.0f;
                                i2 = i10;
                                rectF = circleBox;
                                i4 = i8;
                                fArr = drawAngles;
                                f3 = holeRadius;
                            }
                            if (f4 % f5 <= e.b) {
                                cVar = centerCircleBox;
                            } else if (z3) {
                                float f19 = (f4 / 2.0f) + f10;
                                cVar = centerCircleBox;
                                float f20 = f(centerCircleBox, f2, f8 * 1.0f, cos, sin, f10, f4);
                                double d3 = (double) (0.017453292f * f19);
                                this.r.lineTo((((float) Math.cos(d3)) * f20) + cVar.b, (f20 * ((float) Math.sin(d3))) + cVar.c);
                            } else {
                                cVar = centerCircleBox;
                                this.r.lineTo(cVar.b, cVar.c);
                            }
                            this.r.close();
                            this.q.drawPath(this.r, this.c);
                            f7 = (f8 * 1.0f) + f7;
                            i10 = i2 + 1;
                            centerCircleBox = cVar;
                            i8 = i4;
                            holeRadius = f3;
                            radius = f2;
                            circleBox = rectF;
                            drawAngles = fArr;
                            it3 = it2;
                            fVar3 = fVar;
                            R = i3;
                        }
                    }
                    i2 = i10;
                    f2 = radius;
                    cVar = centerCircleBox;
                    it2 = it3;
                    fVar = fVar3;
                    rectF = circleBox;
                    i3 = R;
                    fArr = drawAngles;
                    i4 = i8;
                    f3 = holeRadius;
                    f7 = (f8 * 1.0f) + f7;
                    i10 = i2 + 1;
                    centerCircleBox = cVar;
                    i8 = i4;
                    holeRadius = f3;
                    radius = f2;
                    circleBox = rectF;
                    drawAngles = fArr;
                    it3 = it2;
                    fVar3 = fVar;
                    R = i3;
                }
                it = it3;
                c.d.c(centerCircleBox);
            }
            it3 = it;
        }
    }

    @Override // o0.g.b.a.i.c
    public void b(Canvas canvas) {
        float f2;
        RectF rectF;
        b bVar = this.f;
        if (bVar.S && this.q != null) {
            float radius = bVar.getRadius();
            float holeRadius = (this.f.getHoleRadius() / 100.0f) * radius;
            c centerCircleBox = this.f.getCenterCircleBox();
            if (Color.alpha(this.g.getColor()) > 0) {
                this.q.drawCircle(centerCircleBox.b, centerCircleBox.c, holeRadius, this.g);
            }
            if (Color.alpha(this.h.getColor()) > 0 && this.f.getTransparentCircleRadius() > this.f.getHoleRadius()) {
                int alpha = this.h.getAlpha();
                float transparentCircleRadius = (this.f.getTransparentCircleRadius() / 100.0f) * radius;
                Paint paint = this.h;
                Objects.requireNonNull(this.b);
                Objects.requireNonNull(this.b);
                paint.setAlpha((int) (((float) alpha) * 1.0f * 1.0f));
                this.t.reset();
                this.t.addCircle(centerCircleBox.b, centerCircleBox.c, transparentCircleRadius, Path.Direction.CW);
                this.t.addCircle(centerCircleBox.b, centerCircleBox.c, holeRadius, Path.Direction.CCW);
                this.q.drawPath(this.t, this.h);
                this.h.setAlpha(alpha);
            }
            c.d.c(centerCircleBox);
        }
        canvas.drawBitmap(this.p.get(), 0.0f, 0.0f, (Paint) null);
        CharSequence centerText = this.f.getCenterText();
        b bVar2 = this.f;
        if (bVar2.b0 && centerText != null) {
            c centerCircleBox2 = bVar2.getCenterCircleBox();
            c centerTextOffset = this.f.getCenterTextOffset();
            float f3 = centerCircleBox2.b + centerTextOffset.b;
            float f4 = centerCircleBox2.c + centerTextOffset.c;
            b bVar3 = this.f;
            if (!bVar3.S || bVar3.T) {
                f2 = bVar3.getRadius();
            } else {
                f2 = (this.f.getHoleRadius() / 100.0f) * bVar3.getRadius();
            }
            RectF[] rectFArr = this.o;
            RectF rectF2 = rectFArr[0];
            rectF2.left = f3 - f2;
            rectF2.top = f4 - f2;
            rectF2.right = f3 + f2;
            rectF2.bottom = f4 + f2;
            RectF rectF3 = rectFArr[1];
            rectF3.set(rectF2);
            float centerTextRadiusPercent = this.f.getCenterTextRadiusPercent() / 100.0f;
            if (((double) centerTextRadiusPercent) > 0.0d) {
                rectF3.inset((rectF3.width() - (rectF3.width() * centerTextRadiusPercent)) / 2.0f, (rectF3.height() - (rectF3.height() * centerTextRadiusPercent)) / 2.0f);
            }
            if (!centerText.equals(this.m) || !rectF3.equals(this.n)) {
                this.n.set(rectF3);
                this.m = centerText;
                rectF = rectF3;
                this.l = new StaticLayout(centerText, 0, centerText.length(), this.j, (int) Math.max(Math.ceil((double) this.n.width()), 1.0d), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            } else {
                rectF = rectF3;
            }
            canvas.save();
            Path path = this.u;
            path.reset();
            path.addOval(rectF2, Path.Direction.CW);
            canvas.clipPath(path);
            canvas.translate(rectF.left, ((rectF.height() - ((float) this.l.getHeight())) / 2.0f) + rectF.top);
            this.l.draw(canvas);
            canvas.restore();
            c.d.c(centerCircleBox2);
            c.d.c(centerTextOffset);
        }
    }

    @Override // o0.g.b.a.i.c
    public void c(Canvas canvas, o0.g.b.a.f.b[] bVarArr) {
        float[] fArr;
        float[] fArr2;
        float f2;
        RectF rectF;
        int i2;
        float f3;
        float f4;
        int i3;
        int i4;
        float f5;
        int i5;
        int i6;
        int i7;
        float f6;
        float f7;
        o0.g.b.a.f.b[] bVarArr2 = bVarArr;
        Objects.requireNonNull(this.b);
        Objects.requireNonNull(this.b);
        float rotationAngle = this.f.getRotationAngle();
        float[] drawAngles = this.f.getDrawAngles();
        float[] absoluteAngles = this.f.getAbsoluteAngles();
        c centerCircleBox = this.f.getCenterCircleBox();
        float radius = this.f.getRadius();
        b bVar = this.f;
        boolean z = bVar.S && !bVar.T;
        float holeRadius = z ? (bVar.getHoleRadius() / 100.0f) * radius : 0.0f;
        RectF rectF2 = this.v;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        int i8 = 0;
        while (i8 < bVarArr2.length) {
            int i9 = (int) bVarArr2[i8].a;
            if (i9 < drawAngles.length) {
                d dVar = (d) this.f.getData();
                int i10 = bVarArr2[i8].c;
                Objects.requireNonNull(dVar);
                o0.g.b.a.g.a.f f8 = i10 == 0 ? dVar.f() : null;
                if (f8 != null && f8.U()) {
                    int R = f8.R();
                    int i11 = 0;
                    for (int i12 = 0; i12 < R; i12++) {
                        if (Math.abs(((o0.g.b.a.d.f) f8.X(i12)).f) > e.b) {
                            i11++;
                        }
                    }
                    if (i9 == 0) {
                        i3 = 1;
                        f4 = 0.0f;
                    } else {
                        f4 = absoluteAngles[i9 - 1] * 1.0f;
                        i3 = 1;
                    }
                    float i13 = i11 <= i3 ? 0.0f : f8.i();
                    float f9 = drawAngles[i9];
                    float D = f8.D();
                    float f10 = radius + D;
                    rectF2.set(this.f.getCircleBox());
                    float f11 = -D;
                    rectF2.inset(f11, f11);
                    boolean z2 = i13 > 0.0f && f9 <= 180.0f;
                    this.c.setColor(f8.d0(i9));
                    float f12 = i11 == 1 ? 0.0f : i13 / (radius * 0.017453292f);
                    float f13 = i11 == 1 ? 0.0f : i13 / (f10 * 0.017453292f);
                    float f14 = (((f12 / 2.0f) + f4) * 1.0f) + rotationAngle;
                    float f15 = (f9 - f12) * 1.0f;
                    float f16 = f15 < 0.0f ? 0.0f : f15;
                    float f17 = (((f13 / 2.0f) + f4) * 1.0f) + rotationAngle;
                    float f18 = (f9 - f13) * 1.0f;
                    if (f18 < 0.0f) {
                        f18 = 0.0f;
                    }
                    this.r.reset();
                    int i14 = (f16 > 360.0f ? 1 : (f16 == 360.0f ? 0 : -1));
                    if (i14 < 0 || f16 % 360.0f > e.b) {
                        i5 = i8;
                        f5 = holeRadius;
                        i4 = i11;
                        double d = (double) (f17 * 0.017453292f);
                        fArr2 = drawAngles;
                        fArr = absoluteAngles;
                        this.r.moveTo((((float) Math.cos(d)) * f10) + centerCircleBox.b, (f10 * ((float) Math.sin(d))) + centerCircleBox.c);
                        this.r.arcTo(rectF2, f17, f18);
                    } else {
                        i5 = i8;
                        this.r.addCircle(centerCircleBox.b, centerCircleBox.c, f10, Path.Direction.CW);
                        f5 = holeRadius;
                        i4 = i11;
                        fArr2 = drawAngles;
                        fArr = absoluteAngles;
                    }
                    if (z2) {
                        double d2 = (double) (f14 * 0.017453292f);
                        i2 = i5;
                        f3 = f5;
                        rectF = rectF2;
                        i7 = i4;
                        f2 = radius;
                        i6 = 1;
                        f6 = f(centerCircleBox, radius, f9 * 1.0f, (((float) Math.cos(d2)) * radius) + centerCircleBox.b, (((float) Math.sin(d2)) * radius) + centerCircleBox.c, f14, f16);
                    } else {
                        rectF = rectF2;
                        i2 = i5;
                        f3 = f5;
                        i7 = i4;
                        f2 = radius;
                        i6 = 1;
                        f6 = 0.0f;
                    }
                    RectF rectF3 = this.s;
                    float f19 = centerCircleBox.b;
                    float f20 = centerCircleBox.c;
                    rectF3.set(f19 - f3, f20 - f3, f19 + f3, f20 + f3);
                    if (z && (f3 > 0.0f || z2)) {
                        if (z2) {
                            if (f6 < 0.0f) {
                                f6 = -f6;
                            }
                            f7 = Math.max(f3, f6);
                        } else {
                            f7 = f3;
                        }
                        float f21 = (i7 == i6 || f7 == 0.0f) ? 0.0f : i13 / (f7 * 0.017453292f);
                        float f22 = (((f21 / 2.0f) + f4) * 1.0f) + rotationAngle;
                        float f23 = (f9 - f21) * 1.0f;
                        if (f23 < 0.0f) {
                            f23 = 0.0f;
                        }
                        float f24 = f22 + f23;
                        if (i14 < 0 || f16 % 360.0f > e.b) {
                            double d3 = (double) (f24 * 0.017453292f);
                            this.r.lineTo((((float) Math.cos(d3)) * f7) + centerCircleBox.b, (f7 * ((float) Math.sin(d3))) + centerCircleBox.c);
                            this.r.arcTo(this.s, f24, -f23);
                        } else {
                            this.r.addCircle(centerCircleBox.b, centerCircleBox.c, f7, Path.Direction.CCW);
                        }
                    } else if (f16 % 360.0f > e.b) {
                        if (z2) {
                            double d4 = (double) (((f16 / 2.0f) + f14) * 0.017453292f);
                            this.r.lineTo((((float) Math.cos(d4)) * f6) + centerCircleBox.b, (f6 * ((float) Math.sin(d4))) + centerCircleBox.c);
                        } else {
                            this.r.lineTo(centerCircleBox.b, centerCircleBox.c);
                        }
                    }
                    this.r.close();
                    this.q.drawPath(this.r, this.c);
                    i8 = i2 + 1;
                    holeRadius = f3;
                    rectF2 = rectF;
                    radius = f2;
                    drawAngles = fArr2;
                    absoluteAngles = fArr;
                    bVarArr2 = bVarArr;
                }
            }
            rectF = rectF2;
            f3 = holeRadius;
            fArr2 = drawAngles;
            fArr = absoluteAngles;
            f2 = radius;
            i2 = i8;
            i8 = i2 + 1;
            holeRadius = f3;
            rectF2 = rectF;
            radius = f2;
            drawAngles = fArr2;
            absoluteAngles = fArr;
            bVarArr2 = bVarArr;
        }
        c.d.c(centerCircleBox);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x02b5, code lost:
        if (r8 < r0) goto L_0x02d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x02d4, code lost:
        if (r8 < r8.c()) goto L_0x02d6;
     */
    @Override // o0.g.b.a.i.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(android.graphics.Canvas r58) {
        /*
        // Method dump skipped, instructions count: 928
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.b.a.i.g.e(android.graphics.Canvas):void");
    }

    public float f(c cVar, float f2, float f3, float f4, float f5, float f6, float f7) {
        double d = (double) ((f6 + f7) * 0.017453292f);
        float cos = (((float) Math.cos(d)) * f2) + cVar.b;
        float sin = (((float) Math.sin(d)) * f2) + cVar.c;
        double d2 = (double) (((f7 / 2.0f) + f6) * 0.017453292f);
        float cos2 = (((float) Math.cos(d2)) * f2) + cVar.b;
        float sin2 = (((float) Math.sin(d2)) * f2) + cVar.c;
        double pow = Math.pow((double) (cos - f4), 2.0d);
        return (float) (((double) (f2 - ((float) (Math.tan(((180.0d - ((double) f3)) / 2.0d) * 0.017453292519943295d) * (Math.sqrt(Math.pow((double) (sin - f5), 2.0d) + pow) / 2.0d))))) - Math.sqrt(Math.pow((double) (sin2 - ((sin + f5) / 2.0f)), 2.0d) + Math.pow((double) (cos2 - ((cos + f4) / 2.0f)), 2.0d)));
    }

    public float g(o0.g.b.a.g.a.f fVar) {
        if (!fVar.T()) {
            return fVar.i();
        }
        float i2 = fVar.i();
        f fVar2 = this.a;
        if (i2 / Math.min(fVar2.a.width(), fVar2.a.height()) > (fVar.F() / ((d) this.f.getData()).g()) * 2.0f) {
            return 0.0f;
        }
        return fVar.i();
    }
}
