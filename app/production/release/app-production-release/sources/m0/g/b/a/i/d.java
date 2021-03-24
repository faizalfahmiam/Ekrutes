package m0.g.b.a.i;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import m0.g.b.a.c.e;
import m0.g.b.a.c.f;
import m0.g.b.a.d.b;
import m0.g.b.a.g.a.a;
import m0.g.b.a.g.a.c;

public class d extends i {
    public Paint b;
    public Paint c;
    public e d;
    public List<f> e = new ArrayList(16);
    public Paint.FontMetrics f = new Paint.FontMetrics();
    public Path g = new Path();

    public d(m0.g.b.a.j.f fVar, e eVar) {
        super(fVar);
        this.d = eVar;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setTextSize(m0.g.b.a.j.e.d(9.0f));
        this.b.setTextAlign(Paint.Align.LEFT);
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint2.setStyle(Paint.Style.FILL);
    }

    public void a(b<?> bVar) {
        Paint paint;
        float f2;
        List<f> list;
        f fVar;
        e.b bVar2 = e.b.NONE;
        Objects.requireNonNull(this.d);
        this.e.clear();
        for (int i = 0; i < bVar.b(); i++) {
            m0.g.b.a.g.a.d a = bVar.a(i);
            List<Integer> s = a.s();
            int R = a.R();
            if (a instanceof a) {
                a aVar = (a) a;
                if (aVar.I()) {
                    String[] K = aVar.K();
                    int i2 = 0;
                    while (i2 < s.size() && i2 < aVar.u()) {
                        this.e.add(new f(K[i2 % K.length], a.A(), a.b0(), a.W(), a.w(), s.get(i2).intValue()));
                        i2++;
                    }
                    if (aVar.C() != null) {
                        list = this.e;
                        fVar = new f(a.C(), bVar2, Float.NaN, Float.NaN, null, 1122867);
                        list.add(fVar);
                    }
                }
            }
            if (a instanceof m0.g.b.a.g.a.f) {
                m0.g.b.a.g.a.f fVar2 = (m0.g.b.a.g.a.f) a;
                int i3 = 0;
                while (i3 < s.size() && i3 < R) {
                    List<f> list2 = this.e;
                    Objects.requireNonNull((m0.g.b.a.d.f) fVar2.X(i3));
                    list2.add(new f(null, a.A(), a.b0(), a.W(), a.w(), s.get(i3).intValue()));
                    i3++;
                }
                if (fVar2.C() != null) {
                    list = this.e;
                    fVar = new f(a.C(), bVar2, Float.NaN, Float.NaN, null, 1122867);
                    list.add(fVar);
                }
            } else {
                if (a instanceof c) {
                    c cVar = (c) a;
                    if (cVar.c0() != 1122867) {
                        int c0 = cVar.c0();
                        int L = cVar.L();
                        this.e.add(new f(null, a.A(), a.b0(), a.W(), a.w(), c0));
                        this.e.add(new f(a.C(), a.A(), a.b0(), a.W(), a.w(), L));
                    }
                }
                int i4 = 0;
                while (i4 < s.size() && i4 < R) {
                    this.e.add(new f((i4 >= s.size() - 1 || i4 >= R + -1) ? bVar.a(i).C() : null, a.A(), a.b0(), a.W(), a.w(), s.get(i4).intValue()));
                    i4++;
                }
            }
        }
        Objects.requireNonNull(this.d);
        e eVar = this.d;
        List<f> list3 = this.e;
        Objects.requireNonNull(eVar);
        eVar.e = (f[]) list3.toArray(new f[list3.size()]);
        Objects.requireNonNull(this.d);
        this.b.setTextSize(this.d.c);
        this.b.setColor(this.d.d);
        e eVar2 = this.d;
        Paint paint2 = this.b;
        m0.g.b.a.j.f fVar3 = this.a;
        float d2 = m0.g.b.a.j.e.d(eVar2.k);
        float d3 = m0.g.b.a.j.e.d(eVar2.o);
        float d4 = m0.g.b.a.j.e.d(eVar2.n);
        float d5 = m0.g.b.a.j.e.d(eVar2.m);
        float d6 = m0.g.b.a.j.e.d(0.0f);
        f[] fVarArr = eVar2.e;
        int length = fVarArr.length;
        m0.g.b.a.j.e.d(eVar2.n);
        f[] fVarArr2 = eVar2.e;
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (f fVar4 : fVarArr2) {
            float d7 = m0.g.b.a.j.e.d(Float.isNaN(fVar4.c) ? eVar2.k : fVar4.c);
            if (d7 > f3) {
                f3 = d7;
            }
            String str = fVar4.a;
            if (str != null) {
                float measureText = (float) ((int) paint2.measureText(str));
                if (measureText > f4) {
                    f4 = measureText;
                }
            }
        }
        float f5 = 0.0f;
        for (f fVar5 : eVar2.e) {
            String str2 = fVar5.a;
            if (str2 != null) {
                float a2 = (float) m0.g.b.a.j.e.a(paint2, str2);
                if (a2 > f5) {
                    f5 = a2;
                }
            }
        }
        eVar2.s = f5;
        int ordinal = eVar2.h.ordinal();
        if (ordinal == 0) {
            Paint.FontMetrics fontMetrics = m0.g.b.a.j.e.d;
            paint2.getFontMetrics(fontMetrics);
            float f6 = fontMetrics.descent - fontMetrics.ascent;
            Paint.FontMetrics fontMetrics2 = m0.g.b.a.j.e.d;
            paint2.getFontMetrics(fontMetrics2);
            float f7 = (fontMetrics2.ascent - fontMetrics2.top) + fontMetrics2.bottom + d6;
            fVar3.a();
            eVar2.u.clear();
            eVar2.t.clear();
            eVar2.v.clear();
            float f8 = 0.0f;
            int i5 = 0;
            float f9 = 0.0f;
            int i6 = -1;
            float f10 = 0.0f;
            while (i5 < length) {
                f fVar6 = fVarArr[i5];
                boolean z = fVar6.b != bVar2;
                float d8 = Float.isNaN(fVar6.c) ? d2 : m0.g.b.a.j.e.d(fVar6.c);
                String str3 = fVar6.a;
                eVar2.u.add(Boolean.FALSE);
                float f11 = i6 == -1 ? 0.0f : f8 + d3;
                List<m0.g.b.a.j.b> list4 = eVar2.t;
                if (str3 != null) {
                    list4.add(m0.g.b.a.j.e.b(paint2, str3));
                    f8 = f11 + (z ? d4 + d8 : 0.0f) + eVar2.t.get(i5).b;
                    paint = paint2;
                } else {
                    paint = paint2;
                    list4.add(m0.g.b.a.j.b.b(0.0f, 0.0f));
                    if (!z) {
                        d8 = 0.0f;
                    }
                    f8 = f11 + d8;
                    if (i6 == -1) {
                        i6 = i5;
                    }
                }
                if (str3 != null || i5 == length - 1) {
                    f10 += (f10 == 0.0f ? 0.0f : d5) + f8;
                    if (i5 == length - 1) {
                        eVar2.v.add(m0.g.b.a.j.b.b(f10, f6));
                        f9 = Math.max(f9, f10);
                    }
                }
                if (str3 != null) {
                    i6 = -1;
                }
                i5++;
                d5 = d5;
                fVarArr = fVarArr;
                f7 = f7;
                paint2 = paint;
            }
            eVar2.q = f9;
            eVar2.r = (f7 * ((float) (eVar2.v.size() == 0 ? 0 : eVar2.v.size() - 1))) + (f6 * ((float) eVar2.v.size()));
        } else if (ordinal == 1) {
            Paint.FontMetrics fontMetrics3 = m0.g.b.a.j.e.d;
            paint2.getFontMetrics(fontMetrics3);
            float f12 = fontMetrics3.descent - fontMetrics3.ascent;
            float f13 = 0.0f;
            float f14 = 0.0f;
            float f15 = 0.0f;
            int i7 = 0;
            boolean z2 = false;
            while (i7 < length) {
                f fVar7 = fVarArr[i7];
                float f16 = f15;
                boolean z3 = fVar7.b != bVar2;
                float d9 = Float.isNaN(fVar7.c) ? d2 : m0.g.b.a.j.e.d(fVar7.c);
                String str4 = fVar7.a;
                if (!z2) {
                    f16 = 0.0f;
                }
                if (z3) {
                    if (z2) {
                        f16 += d3;
                    }
                    f16 += d9;
                }
                if (str4 != null) {
                    if (z3 && !z2) {
                        f2 = f16 + d4;
                    } else if (z2) {
                        f13 = Math.max(f13, f16);
                        f14 += f12 + d6;
                        f2 = 0.0f;
                        z2 = false;
                    } else {
                        f2 = f16;
                    }
                    float measureText2 = f2 + ((float) ((int) paint2.measureText(str4)));
                    if (i7 < length - 1) {
                        f14 = f12 + d6 + f14;
                    }
                    f15 = measureText2;
                } else {
                    float f17 = f16 + d9;
                    if (i7 < length - 1) {
                        f17 += d3;
                    }
                    f15 = f17;
                    z2 = true;
                }
                f13 = Math.max(f13, f15);
                i7++;
                d2 = d2;
                bVar2 = bVar2;
            }
            eVar2.q = f13;
            eVar2.r = f14;
        }
        eVar2.r += eVar2.b;
        eVar2.q += eVar2.a;
    }

    public void b(Canvas canvas, float f2, float f3, f fVar, e eVar) {
        float f4;
        float f5;
        int i = fVar.f;
        if (i != 1122868 && i != 1122867 && i != 0) {
            int save = canvas.save();
            e.b bVar = fVar.b;
            if (bVar == e.b.DEFAULT) {
                bVar = eVar.j;
            }
            this.c.setColor(fVar.f);
            if (Float.isNaN(fVar.c)) {
                f4 = eVar.k;
            } else {
                f4 = fVar.c;
            }
            float d2 = m0.g.b.a.j.e.d(f4);
            float f6 = d2 / 2.0f;
            int ordinal = bVar.ordinal();
            if (ordinal != 2) {
                if (ordinal == 3) {
                    this.c.setStyle(Paint.Style.FILL);
                    canvas.drawRect(f2, f3 - f6, f2 + d2, f3 + f6, this.c);
                } else if (ordinal != 4) {
                    if (ordinal == 5) {
                        if (Float.isNaN(fVar.d)) {
                            f5 = eVar.l;
                        } else {
                            f5 = fVar.d;
                        }
                        float d3 = m0.g.b.a.j.e.d(f5);
                        DashPathEffect dashPathEffect = fVar.e;
                        if (dashPathEffect == null) {
                            Objects.requireNonNull(eVar);
                            dashPathEffect = null;
                        }
                        this.c.setStyle(Paint.Style.STROKE);
                        this.c.setStrokeWidth(d3);
                        this.c.setPathEffect(dashPathEffect);
                        this.g.reset();
                        this.g.moveTo(f2, f3);
                        this.g.lineTo(f2 + d2, f3);
                        canvas.drawPath(this.g, this.c);
                    }
                }
                canvas.restoreToCount(save);
            }
            this.c.setStyle(Paint.Style.FILL);
            canvas.drawCircle(f2 + f6, f3, f6, this.c);
            canvas.restoreToCount(save);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0238  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(android.graphics.Canvas r39) {
        /*
        // Method dump skipped, instructions count: 924
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.g.b.a.i.d.c(android.graphics.Canvas):void");
    }
}
