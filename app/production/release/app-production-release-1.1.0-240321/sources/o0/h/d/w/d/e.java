package o0.h.d.w.d;

import java.math.BigInteger;
import o0.h.d.f;

public final class e {
    public static final char[] a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    public static final char[] b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    public static final BigInteger[] c;

    public enum a {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900);
        bigIntegerArr[1] = valueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i < bigIntegerArr2.length) {
                bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(valueOf);
                i++;
            } else {
                return;
            }
        }
    }

    public static String a(int[] iArr, int i) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigInteger = bigInteger.add(c[(i - i2) - 1].multiply(BigInteger.valueOf((long) iArr[i2])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw f.a();
    }

    public static int b(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i3 == iArr[0]) {
                z = true;
            }
            if (i4 < 900) {
                iArr2[i2] = i4;
                i2++;
            } else {
                if (!(i4 == 900 || i4 == 901 || i4 == 928)) {
                    switch (i4) {
                    }
                }
                i3--;
                z = true;
            }
            if ((i2 % 15 == 0 || i4 == 902 || z) && i2 > 0) {
                sb.append(a(iArr2, i2));
                i2 = 0;
            }
            i = i3;
        }
        return i;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00a6, code lost:
        if (r1 != 900) goto L_0x00a8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0153 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x010f A[PHI: r14 
      PHI: (r14v11 o0.h.d.w.d.e$a) = (r14v1 o0.h.d.w.d.e$a), (r14v1 o0.h.d.w.d.e$a), (r14v16 o0.h.d.w.d.e$a) binds: [B:74:0x00f8, B:62:0x00d5, B:46:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0114 A[PHI: r14 
      PHI: (r14v10 o0.h.d.w.d.e$a) = (r14v1 o0.h.d.w.d.e$a), (r14v1 o0.h.d.w.d.e$a), (r14v13 o0.h.d.w.d.e$a), (r14v1 o0.h.d.w.d.e$a), (r14v14 o0.h.d.w.d.e$a), (r14v1 o0.h.d.w.d.e$a) binds: [B:74:0x00f8, B:62:0x00d5, B:65:0x00e3, B:53:0x00be, B:45:0x00a8, B:28:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int c(int[] r16, int r17, java.lang.StringBuilder r18) {
        /*
        // Method dump skipped, instructions count: 406
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.w.d.e.c(int[], int, java.lang.StringBuilder):int");
    }
}
