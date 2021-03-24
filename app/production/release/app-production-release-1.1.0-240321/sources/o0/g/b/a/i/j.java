package o0.g.b.a.i;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.g.b.a.c.a;
import o0.g.b.a.c.h;
import o0.g.b.a.j.b;
import o0.g.b.a.j.e;
import o0.g.b.a.j.f;

public class j extends a {
    public h g;

    public j(f fVar, h hVar) {
        super(fVar, hVar);
        new Path();
        new RectF();
        new RectF();
        new Path();
        this.g = hVar;
        this.d.setColor(-16777216);
        this.d.setTextAlign(Paint.Align.CENTER);
        this.d.setTextSize(e.d(10.0f));
    }

    public void a(float f, float f2, boolean z) {
        if (this.a.a() > 10.0f) {
            f fVar = this.a;
            float f3 = fVar.f;
            float f4 = fVar.e;
            if (!(f3 <= f4 && f4 <= 1.0f)) {
                RectF rectF = fVar.a;
                float f5 = rectF.left;
                float f6 = rectF.top;
                throw null;
            }
        }
        b(f, f2);
    }

    public void b(float f, float f2) {
        int i;
        int i2 = this.b.j;
        double abs = (double) Math.abs(f2 - f);
        if (i2 == 0 || abs <= 0.0d || Double.isInfinite(abs)) {
            a aVar = this.b;
            aVar.f = new float[0];
            aVar.g = new float[0];
            aVar.h = 0;
        } else {
            double i3 = (double) e.i(abs / ((double) i2));
            Objects.requireNonNull(this.b);
            double i4 = (double) e.i(Math.pow(10.0d, (double) ((int) Math.log10(i3))));
            if (((int) (i3 / i4)) > 5) {
                i3 = Math.floor(i4 * 10.0d);
            }
            Objects.requireNonNull(this.b);
            Objects.requireNonNull(this.b);
            int i5 = (i3 > 0.0d ? 1 : (i3 == 0.0d ? 0 : -1));
            double ceil = i5 == 0 ? 0.0d : Math.ceil(((double) f) / i3) * i3;
            Objects.requireNonNull(this.b);
            double h = i5 == 0 ? 0.0d : e.h(Math.floor(((double) f2) / i3) * i3);
            if (i5 != 0) {
                i = 0;
                for (double d = ceil; d <= h; d += i3) {
                    i++;
                }
            } else {
                i = 0;
            }
            a aVar2 = this.b;
            aVar2.h = i;
            if (aVar2.f.length < i) {
                aVar2.f = new float[i];
            }
            for (int i6 = 0; i6 < i; i6++) {
                if (ceil == 0.0d) {
                    ceil = 0.0d;
                }
                this.b.f[i6] = (float) ceil;
                ceil += i3;
            }
            int i7 = (i3 > 1.0d ? 1 : (i3 == 1.0d ? 0 : -1));
            a aVar3 = this.b;
            if (i7 < 0) {
                aVar3.i = (int) Math.ceil(-Math.log10(i3));
            } else {
                aVar3.i = 0;
            }
            Objects.requireNonNull(this.b);
        }
        h hVar = this.g;
        String str = BuildConfig.FLAVOR;
        for (int i8 = 0; i8 < hVar.f.length; i8++) {
            String a = hVar.a(i8);
            if (a != null && str.length() < a.length()) {
                str = a;
            }
        }
        Paint paint = this.d;
        Objects.requireNonNull(this.g);
        paint.setTypeface(null);
        this.d.setTextSize(this.g.c);
        b b = e.b(this.d, str);
        float f3 = b.b;
        float a2 = (float) e.a(this.d, "Q");
        Objects.requireNonNull(this.g);
        b g2 = e.g(f3, a2, 0.0f);
        h hVar2 = this.g;
        Math.round(f3);
        Objects.requireNonNull(hVar2);
        h hVar3 = this.g;
        Math.round(a2);
        Objects.requireNonNull(hVar3);
        this.g.q = Math.round(g2.b);
        this.g.r = Math.round(g2.c);
        b.d.c(g2);
        b.d.c(b);
    }
}
