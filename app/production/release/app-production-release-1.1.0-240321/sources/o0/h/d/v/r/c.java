package o0.h.d.v.r;

import o0.h.d.p;

public final class c {
    public final int a;
    public final int[] b;
    public final p[] c;

    public c(int i, int[] iArr, int i2, int i3, int i4) {
        this.a = i;
        this.b = iArr;
        float f = (float) i4;
        this.c = new p[]{new p((float) i2, f), new p((float) i3, f)};
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public int hashCode() {
        return this.a;
    }
}
