package o0.g.b.a.c;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import o0.g.b.a.j.e;

public abstract class a extends b {
    public o0.g.b.a.e.a e;
    public float[] f = new float[0];
    public float[] g = new float[0];
    public int h;
    public int i;
    public int j = 6;
    public float k = 1.0f;
    public boolean l = true;
    public List<g> m;
    public float n = 0.0f;
    public float o = 0.0f;
    public float p = 0.0f;

    public a() {
        this.c = e.d(10.0f);
        this.a = e.d(5.0f);
        this.b = e.d(5.0f);
        this.m = new ArrayList();
    }

    public String a(int i2) {
        if (i2 < 0 || i2 >= this.f.length) {
            return BuildConfig.FLAVOR;
        }
        return b().a.format((double) this.f[i2]);
    }

    public o0.g.b.a.e.a b() {
        o0.g.b.a.e.a aVar = this.e;
        if (aVar == null || ((aVar instanceof o0.g.b.a.e.a) && aVar.b != this.i)) {
            this.e = new o0.g.b.a.e.a(this.i);
        }
        return this.e;
    }
}
