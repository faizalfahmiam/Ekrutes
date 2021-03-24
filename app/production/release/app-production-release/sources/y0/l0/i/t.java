package y0.l0.i;

import n0.z.c.i;

public final class t {
    public int a;
    public final int[] b = new int[10];

    public final int a() {
        if ((this.a & 128) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    public final void b(t tVar) {
        if (tVar != null) {
            for (int i = 0; i < 10; i++) {
                boolean z = true;
                if (((1 << i) & tVar.a) == 0) {
                    z = false;
                }
                if (z) {
                    c(i, tVar.b[i]);
                }
            }
            return;
        }
        i.f("other");
        throw null;
    }

    public final t c(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                this.a = (1 << i) | this.a;
                iArr[i] = i2;
            }
        }
        return this;
    }
}
