package m0.h.d.w.d;

import m0.h.d.p;
import m0.h.d.s.b;
import m0.h.d.w.d.k.a;

public final class j {
    public static final a a = new a();

    /* JADX WARNING: Removed duplicated region for block: B:75:0x00f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static m0.h.d.w.d.c a(m0.h.d.w.d.h r15) {
        /*
        // Method dump skipped, instructions count: 285
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.d.w.d.j.a(m0.h.d.w.d.h):m0.h.d.w.d.c");
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0293  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0302  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0378 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x045d  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x038f A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0182  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x024c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static m0.h.d.s.e b(int[] r25, int r26, int[] r27) {
        /*
        // Method dump skipped, instructions count: 1224
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.d.w.d.j.b(int[], int, int[]):m0.h.d.s.e");
    }

    public static d c(b bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int i8 = i;
        int i9 = z ? -1 : 1;
        boolean z2 = z;
        int i10 = i3;
        int i11 = 0;
        loop0:
        while (true) {
            if (i11 >= 2) {
                break;
            }
            while (true) {
                if (z2) {
                    if (i10 < i8) {
                        continue;
                        break;
                    }
                } else if (i10 >= i2) {
                    continue;
                    break;
                }
                if (z2 != bVar.c(i10, i4)) {
                    continue;
                    break;
                } else if (Math.abs(i3 - i10) > 2) {
                    i10 = i3;
                    break loop0;
                } else {
                    i10 += i9;
                }
            }
            i9 = -i9;
            z2 = !z2;
            i11++;
        }
        int[] iArr = new int[8];
        int i12 = z ? 1 : -1;
        boolean z3 = z;
        int i13 = i10;
        int i14 = 0;
        while (true) {
            if (z) {
                if (i13 >= i2) {
                    break;
                }
            } else if (i13 < i8) {
                break;
            }
            if (i14 >= 8) {
                break;
            } else if (bVar.c(i13, i4) == z3) {
                iArr[i14] = iArr[i14] + 1;
                i13 += i12;
            } else {
                i14++;
                z3 = !z3;
            }
        }
        if (i14 != 8) {
            if (z) {
                i8 = i2;
            }
            if (!(i13 == i8 && i14 == 7)) {
                iArr = null;
            }
        }
        if (iArr == null) {
            return null;
        }
        int B = m0.h.a.c.a.B(iArr);
        if (z) {
            i7 = i10 + B;
        } else {
            for (int i15 = 0; i15 < iArr.length / 2; i15++) {
                int i16 = iArr[i15];
                iArr[i15] = iArr[(iArr.length - 1) - i15];
                iArr[(iArr.length - 1) - i15] = i16;
            }
            i10 -= B;
            i7 = i10;
        }
        if (!(i5 + -2 <= B && B <= i6 + 2)) {
            return null;
        }
        float[][] fArr = i.a;
        float B2 = (float) m0.h.a.c.a.B(iArr);
        int[] iArr2 = new int[8];
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < 17; i19++) {
            if (((float) (iArr[i17] + i18)) <= ((((float) i19) * B2) / 17.0f) + (B2 / 34.0f)) {
                i18 += iArr[i17];
                i17++;
            }
            iArr2[i17] = iArr2[i17] + 1;
        }
        long j = 0;
        for (int i20 = 0; i20 < 8; i20++) {
            for (int i21 = 0; i21 < iArr2[i20]; i21++) {
                j = (j << 1) | ((long) (i20 % 2 == 0 ? 1 : 0));
            }
        }
        int i22 = (int) j;
        if (m0.h.d.w.a.a(i22) == -1) {
            i22 = -1;
        }
        if (i22 == -1) {
            int B3 = m0.h.a.c.a.B(iArr);
            float[] fArr2 = new float[8];
            if (B3 > 1) {
                for (int i23 = 0; i23 < 8; i23++) {
                    fArr2[i23] = ((float) iArr[i23]) / ((float) B3);
                }
            }
            float f = Float.MAX_VALUE;
            int i24 = -1;
            int i25 = 0;
            while (true) {
                float[][] fArr3 = i.a;
                if (i25 >= fArr3.length) {
                    break;
                }
                float f2 = 0.0f;
                float[] fArr4 = fArr3[i25];
                for (int i26 = 0; i26 < 8; i26++) {
                    float f3 = fArr4[i26] - fArr2[i26];
                    f2 += f3 * f3;
                    if (f2 >= f) {
                        break;
                    }
                }
                if (f2 < f) {
                    i24 = m0.h.d.w.a.b[i25];
                    f = f2;
                }
                i25++;
            }
            i22 = i24;
        }
        int a2 = m0.h.d.w.a.a(i22);
        if (a2 == -1) {
            return null;
        }
        int[] iArr3 = new int[8];
        int i27 = i22;
        int i28 = 7;
        int i29 = 0;
        while (true) {
            int i30 = i27 & 1;
            if (i30 != i29) {
                i28--;
                if (i28 < 0) {
                    return new d(i10, i7, ((((iArr3[0] - iArr3[2]) + iArr3[4]) - iArr3[6]) + 9) % 9, a2);
                }
                i29 = i30;
            }
            iArr3[i28] = iArr3[i28] + 1;
            i27 >>= 1;
        }
    }

    public static h d(b bVar, c cVar, p pVar, boolean z, int i, int i2) {
        int i3;
        h hVar = new h(cVar, z);
        int i4 = 0;
        while (i4 < 2) {
            int i5 = i4 == 0 ? 1 : -1;
            int i6 = (int) pVar.a;
            int i7 = (int) pVar.b;
            while (i7 <= cVar.i && i7 >= cVar.h) {
                d c = c(bVar, 0, bVar.f, z, i6, i7, i, i2);
                if (c != null) {
                    hVar.b[i7 - hVar.a.h] = c;
                    if (z) {
                        i3 = c.a;
                    } else {
                        i3 = c.b;
                    }
                    i6 = i3;
                }
                i7 += i5;
            }
            i4++;
        }
        return hVar;
    }

    public static boolean e(f fVar, int i) {
        return i >= 0 && i <= fVar.d + 1;
    }
}
