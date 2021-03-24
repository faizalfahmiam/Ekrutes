package o0.h.d.v.r.f.d;

import o0.h.d.s.a;

public abstract class i extends h {
    public i(a aVar) {
        super(aVar);
    }

    public abstract void d(StringBuilder sb, int i);

    public abstract int e(int i);

    public final void f(StringBuilder sb, int i, int i2) {
        int d = s.d(this.b.a, i, i2);
        d(sb, d);
        int e = e(d);
        int i3 = 100000;
        for (int i4 = 0; i4 < 5; i4++) {
            if (e / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(e);
    }
}
