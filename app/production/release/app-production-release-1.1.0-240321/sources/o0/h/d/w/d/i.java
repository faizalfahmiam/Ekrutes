package o0.h.d.w.d;

import java.lang.reflect.Array;
import o0.h.d.w.a;

public final class i {
    public static final float[][] a;

    static {
        int i;
        int[] iArr = a.b;
        int length = iArr.length;
        int[] iArr2 = new int[2];
        iArr2[1] = 8;
        iArr2[0] = length;
        a = (float[][]) Array.newInstance(float.class, iArr2);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 & 1;
            int i5 = 0;
            while (i5 < 8) {
                float f = 0.0f;
                while (true) {
                    i = i3 & 1;
                    if (i != i4) {
                        break;
                    }
                    f += 1.0f;
                    i3 >>= 1;
                }
                a[i2][(8 - i5) - 1] = f / 17.0f;
                i5++;
                i4 = i;
            }
        }
    }
}
