package o0.h.d.x.c;

import java.util.ArrayList;
import java.util.List;
import o0.h.d.q;

public final class b {
    public final o0.h.d.s.b a;
    public final List<a> b = new ArrayList(5);
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final float g;
    public final int[] h;
    public final q i;

    public b(o0.h.d.s.b bVar, int i2, int i3, int i4, int i5, float f2, q qVar) {
        this.a = bVar;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = f2;
        this.h = new int[3];
        this.i = qVar;
    }

    public static float a(int[] iArr, int i2) {
        return ((float) (i2 - iArr[2])) - (((float) iArr[1]) / 2.0f);
    }

    public final boolean b(int[] iArr) {
        float f2 = this.g;
        float f3 = f2 / 2.0f;
        for (int i2 = 0; i2 < 3; i2++) {
            if (Math.abs(f2 - ((float) iArr[i2])) >= f3) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:76:0x0100 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.d.x.c.a c(int[] r13, int r14, int r15) {
        /*
        // Method dump skipped, instructions count: 295
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.x.c.b.c(int[], int, int):o0.h.d.x.c.a");
    }
}
