package m0.g.b.a.i;

import android.graphics.Canvas;
import android.graphics.Path;
import com.github.mikephil.charting.charts.RadarChart;
import java.util.List;
import java.util.Objects;
import m0.g.b.a.c.a;
import m0.g.b.a.c.g;
import m0.g.b.a.c.i;
import m0.g.b.a.j.c;
import m0.g.b.a.j.e;
import m0.g.b.a.j.f;

public class m extends l {
    public RadarChart i;
    public Path j = new Path();

    public m(f fVar, i iVar, RadarChart radarChart) {
        super(fVar, iVar);
        this.i = radarChart;
    }

    public void a(float f, float f2) {
        int i2;
        int i3 = this.b.j;
        double abs = (double) Math.abs(f2 - f);
        if (i3 == 0 || abs <= 0.0d || Double.isInfinite(abs)) {
            a aVar = this.b;
            aVar.f = new float[0];
            aVar.g = new float[0];
            aVar.h = 0;
            return;
        }
        double i4 = (double) e.i(abs / ((double) i3));
        Objects.requireNonNull(this.b);
        double i5 = (double) e.i(Math.pow(10.0d, (double) ((int) Math.log10(i4))));
        if (((int) (i4 / i5)) > 5) {
            i4 = Math.floor(i5 * 10.0d);
        }
        Objects.requireNonNull(this.b);
        Objects.requireNonNull(this.b);
        int i6 = (i4 > 0.0d ? 1 : (i4 == 0.0d ? 0 : -1));
        double ceil = i6 == 0 ? 0.0d : Math.ceil(((double) f) / i4) * i4;
        double h = i6 == 0 ? 0.0d : e.h(Math.floor(((double) f2) / i4) * i4);
        if (i6 != 0) {
            i2 = 0;
            for (double d = ceil; d <= h; d += i4) {
                i2++;
            }
        } else {
            i2 = 0;
        }
        int i7 = i2 + 1;
        a aVar2 = this.b;
        aVar2.h = i7;
        if (aVar2.f.length < i7) {
            aVar2.f = new float[i7];
        }
        for (int i8 = 0; i8 < i7; i8++) {
            if (ceil == 0.0d) {
                ceil = 0.0d;
            }
            this.b.f[i8] = (float) ceil;
            ceil += i4;
        }
        int i9 = (i4 > 1.0d ? 1 : (i4 == 1.0d ? 0 : -1));
        a aVar3 = this.b;
        if (i9 < 0) {
            aVar3.i = (int) Math.ceil(-Math.log10(i4));
        } else {
            aVar3.i = 0;
        }
        a aVar4 = this.b;
        float[] fArr = aVar4.f;
        float f3 = fArr[0];
        aVar4.o = f3;
        float f4 = fArr[i7 - 1];
        aVar4.n = f4;
        aVar4.p = Math.abs(f4 - f3);
    }

    public void b(Canvas canvas) {
        List<g> list = this.g.m;
        if (list != null) {
            float sliceAngle = this.i.getSliceAngle();
            float factor = this.i.getFactor();
            c centerOffsets = this.i.getCenterOffsets();
            c b = c.b(0.0f, 0.0f);
            for (int i2 = 0; i2 < list.size(); i2++) {
                Objects.requireNonNull(list.get(i2));
                this.f.setColor(0);
                this.f.setPathEffect(null);
                this.f.setStrokeWidth(0.0f);
                float yChartMin = (0.0f - this.i.getYChartMin()) * factor;
                Path path = this.j;
                path.reset();
                for (int i3 = 0; i3 < ((m0.g.b.a.g.a.g) ((m0.g.b.a.d.g) this.i.getData()).e()).R(); i3++) {
                    e.f(centerOffsets, yChartMin, this.i.getRotationAngle() + (((float) i3) * sliceAngle), b);
                    float f = b.b;
                    float f2 = b.c;
                    if (i3 == 0) {
                        path.moveTo(f, f2);
                    } else {
                        path.lineTo(f, f2);
                    }
                }
                path.close();
                canvas.drawPath(path, this.f);
            }
            c.d.c(centerOffsets);
            c.d.c(b);
        }
    }
}
