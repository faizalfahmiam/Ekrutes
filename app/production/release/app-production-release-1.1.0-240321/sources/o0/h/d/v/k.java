package o0.h.d.v;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import o0.h.d.c;
import o0.h.d.e;
import o0.h.d.h;
import o0.h.d.j;
import o0.h.d.l;
import o0.h.d.n;
import o0.h.d.o;
import o0.h.d.p;
import o0.h.d.s.a;

public abstract class k implements l {
    public static float e(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = (float) i;
        float f3 = f2 / ((float) i2);
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f6 = ((float) iArr2[i4]) * f3;
            float f7 = (float) i5;
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    public static void f(a aVar, int i, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i3 = aVar.g;
        if (i < i3) {
            boolean z = !aVar.b(i);
            while (i < i3) {
                if (aVar.b(i) == z) {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    iArr[i2] = 1;
                    z = !z;
                } else {
                    iArr[i2] = iArr[i2] + 1;
                }
                i++;
            }
            if (i2 == length) {
                return;
            }
            if (i2 != length - 1 || i != i3) {
                throw j.h;
            }
            return;
        }
        throw j.h;
    }

    public static void g(a aVar, int i, int[] iArr) {
        int length = iArr.length;
        boolean b = aVar.b(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.b(i) != b) {
                length--;
                b = !b;
            }
        }
        if (length < 0) {
            f(aVar, i + 1, iArr);
            return;
        }
        throw j.h;
    }

    @Override // o0.h.d.l
    public n a(c cVar, Map<e, ?> map) {
        o oVar = o.ORIENTATION;
        try {
            return d(cVar, map);
        } catch (j e) {
            if (!(map != null && map.containsKey(e.TRY_HARDER)) || !cVar.a.a.c()) {
                throw e;
            }
            h d = cVar.a.a.d();
            Objects.requireNonNull((o0.h.d.s.h) cVar.a);
            c cVar2 = new c(new o0.h.d.s.h(d));
            n d2 = d(cVar2, map);
            Map<o, Object> map2 = d2.e;
            int i = 270;
            if (map2 != null && map2.containsKey(oVar)) {
                i = (((Integer) map2.get(oVar)).intValue() + 270) % 360;
            }
            d2.b(oVar, Integer.valueOf(i));
            p[] pVarArr = d2.c;
            if (pVarArr != null) {
                int i2 = cVar2.a.a.b;
                for (int i3 = 0; i3 < pVarArr.length; i3++) {
                    pVarArr[i3] = new p((((float) i2) - pVarArr[i3].b) - 1.0f, pVarArr[i3].a);
                }
            }
            return d2;
        }
    }

    @Override // o0.h.d.l
    public void b() {
    }

    public abstract n c(int i, a aVar, Map<e, ?> map);

    /* JADX WARNING: Removed duplicated region for block: B:39:0x007d A[Catch:{ m -> 0x00ba }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00b9 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.d.n d(o0.h.d.c r20, java.util.Map<o0.h.d.e, ?> r21) {
        /*
        // Method dump skipped, instructions count: 219
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.v.k.d(o0.h.d.c, java.util.Map):o0.h.d.n");
    }
}
