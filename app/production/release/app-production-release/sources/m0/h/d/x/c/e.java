package m0.h.d.x.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import m0.h.d.q;

public class e {
    public final m0.h.d.s.b a;
    public final List<d> b = new ArrayList();
    public boolean c;
    public final int[] d = new int[5];
    public final q e;

    public static final class b implements Serializable, Comparator<d> {
        public final float f;

        public b(float f2, a aVar) {
            this.f = f2;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            int compare = Integer.compare(dVar4.d, dVar3.d);
            return compare == 0 ? Float.compare(Math.abs(dVar3.c - this.f), Math.abs(dVar4.c - this.f)) : compare;
        }
    }

    public static final class c implements Serializable, Comparator<d> {
        public final float f;

        public c(float f2, a aVar) {
            this.f = f2;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            return Float.compare(Math.abs(dVar2.c - this.f), Math.abs(dVar.c - this.f));
        }
    }

    public e(m0.h.d.s.b bVar, q qVar) {
        this.a = bVar;
        this.e = qVar;
    }

    public static float a(int[] iArr, int i) {
        return ((float) ((i - iArr[4]) - iArr[3])) - (((float) iArr[2]) / 2.0f);
    }

    public static boolean c(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = ((float) i) / 7.0f;
        float f2 = f / 2.0f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    public final void b(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    public final int[] d() {
        b(this.d);
        return this.d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:109:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0346 A[LOOP:19: B:178:0x02e1->B:192:0x0346, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0322 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:254:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(int[] r18, int r19, int r20) {
        /*
        // Method dump skipped, instructions count: 864
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.d.x.c.e.e(int[], int, int):boolean");
    }

    public final boolean f() {
        int size = this.b.size();
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        for (d dVar : this.b) {
            if (dVar.d >= 2) {
                i++;
                f2 += dVar.c;
            }
        }
        if (i < 3) {
            return false;
        }
        float f3 = f2 / ((float) size);
        for (d dVar2 : this.b) {
            f += Math.abs(dVar2.c - f3);
        }
        if (f <= f2 * 0.05f) {
            return true;
        }
        return false;
    }

    public final void g(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }
}
