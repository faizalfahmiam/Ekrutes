package m0.g.b.a.f;

import com.github.mikephil.charting.charts.RadarChart;
import java.util.List;
import java.util.Objects;
import m0.g.b.a.d.g;
import m0.g.b.a.g.a.d;
import m0.g.b.a.j.c;
import m0.g.b.a.j.e;

public class f extends e<RadarChart> {
    public f(RadarChart radarChart) {
        super(radarChart);
    }

    @Override // m0.g.b.a.f.e
    public b a(int i, float f, float f2) {
        this.b.clear();
        Objects.requireNonNull(((RadarChart) this.a).getAnimator());
        Objects.requireNonNull(((RadarChart) this.a).getAnimator());
        float sliceAngle = ((RadarChart) this.a).getSliceAngle();
        float factor = ((RadarChart) this.a).getFactor();
        c b = c.b(0.0f, 0.0f);
        for (int i2 = 0; i2 < ((g) ((RadarChart) this.a).getData()).b(); i2++) {
            d a = ((g) ((RadarChart) this.a).getData()).a(i2);
            m0.g.b.a.d.c X = a.X(i);
            float f3 = (float) i;
            e.f(((RadarChart) this.a).getCenterOffsets(), (X.f - ((RadarChart) this.a).getYChartMin()) * factor * 1.0f, ((RadarChart) this.a).getRotationAngle() + (sliceAngle * f3 * 1.0f), b);
            this.b.add(new b(f3, X.f, b.b, b.c, i2, a.O()));
        }
        List<b> list = this.b;
        float k = ((RadarChart) this.a).k(f, f2) / ((RadarChart) this.a).getFactor();
        b bVar = null;
        float f4 = Float.MAX_VALUE;
        for (int i3 = 0; i3 < list.size(); i3++) {
            b bVar2 = list.get(i3);
            float abs = Math.abs(bVar2.b - k);
            if (abs < f4) {
                bVar = bVar2;
                f4 = abs;
            }
        }
        return bVar;
    }
}
