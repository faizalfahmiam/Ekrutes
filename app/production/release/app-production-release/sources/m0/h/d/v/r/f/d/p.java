package m0.h.d.v.r.f.d;

import m0.h.d.f;

public final class p extends q {
    public final int b;
    public final int c;

    public p(int i, int i2, int i3) {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw f.a();
        }
        this.b = i2;
        this.c = i3;
    }
}
