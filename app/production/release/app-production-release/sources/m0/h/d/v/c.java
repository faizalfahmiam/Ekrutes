package m0.h.d.v;

import com.karumi.dexter.R;
import java.util.Arrays;
import java.util.Map;
import m0.h.d.d;
import m0.h.d.e;
import m0.h.d.j;
import m0.h.d.n;
import m0.h.d.p;
import m0.h.d.s.a;

public final class c extends k {
    public static final int[] d = {52, 289, 97, 352, 49, 304, R.styleable.AppCompatTheme_tooltipForegroundColor, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};
    public final boolean a;
    public final StringBuilder b = new StringBuilder(20);
    public final int[] c = new int[9];

    public c(boolean z) {
        this.a = z;
    }

    public static int h(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        while (true) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 : iArr) {
                if (i3 < i2 && i3 > i) {
                    i2 = i3;
                }
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                int i8 = iArr[i7];
                if (i8 > i2) {
                    i5 |= 1 << ((length - 1) - i7);
                    i4++;
                    i6 += i8;
                }
            }
            if (i4 == 3) {
                for (int i9 = 0; i9 < length && i4 > 0; i9++) {
                    int i10 = iArr[i9];
                    if (i10 > i2) {
                        i4--;
                        if ((i10 << 1) >= i6) {
                            return -1;
                        }
                    }
                }
                return i5;
            } else if (i4 <= 3) {
                return -1;
            } else {
                i = i2;
            }
        }
    }

    @Override // m0.h.d.v.k
    public n c(int i, a aVar, Map<e, ?> map) {
        char c2;
        int[] iArr = this.c;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.b;
        sb.setLength(0);
        int i2 = aVar.g;
        int c3 = aVar.c(0);
        int length = iArr.length;
        int i3 = c3;
        boolean z = false;
        int i4 = 0;
        while (c3 < i2) {
            if (aVar.b(c3) != z) {
                iArr[i4] = iArr[i4] + 1;
            } else {
                if (i4 != length - 1) {
                    i4++;
                } else if (h(iArr) != 148 || !aVar.e(Math.max(0, i3 - ((c3 - i3) / 2)), i3, false)) {
                    i3 += iArr[0] + iArr[1];
                    int i5 = i4 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i5);
                    iArr[i5] = 0;
                    iArr[i4] = 0;
                    i4 = i5;
                } else {
                    int[] iArr2 = {i3, c3};
                    int c4 = aVar.c(iArr2[1]);
                    int i6 = aVar.g;
                    while (true) {
                        k.f(aVar, c4, iArr);
                        int h = h(iArr);
                        if (h >= 0) {
                            int i7 = 0;
                            while (true) {
                                int[] iArr3 = d;
                                if (i7 < iArr3.length) {
                                    if (iArr3[i7] == h) {
                                        c2 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i7);
                                        break;
                                    }
                                    i7++;
                                } else if (h == 148) {
                                    c2 = '*';
                                } else {
                                    throw j.h;
                                }
                            }
                            sb.append(c2);
                            int i8 = c4;
                            for (int i9 : iArr) {
                                i8 += i9;
                            }
                            int c5 = aVar.c(i8);
                            if (c2 == '*') {
                                sb.setLength(sb.length() - 1);
                                int i10 = 0;
                                for (int i11 : iArr) {
                                    i10 += i11;
                                }
                                int i12 = (c5 - c4) - i10;
                                if (c5 == i6 || (i12 << 1) >= i10) {
                                    if (this.a) {
                                        int length2 = sb.length() - 1;
                                        int i13 = 0;
                                        for (int i14 = 0; i14 < length2; i14++) {
                                            i13 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.b.charAt(i14));
                                        }
                                        if (sb.charAt(length2) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i13 % 43)) {
                                            sb.setLength(length2);
                                        } else {
                                            throw d.a();
                                        }
                                    }
                                    if (sb.length() != 0) {
                                        float f = (float) i;
                                        return new n(sb.toString(), null, new p[]{new p(((float) (iArr2[1] + iArr2[0])) / 2.0f, f), new p((((float) i10) / 2.0f) + ((float) c4), f)}, m0.h.d.a.CODE_39);
                                    }
                                    throw j.h;
                                }
                                throw j.h;
                            }
                            c4 = c5;
                        } else {
                            throw j.h;
                        }
                    }
                }
                iArr[i4] = 1;
                z = !z;
            }
            c3++;
        }
        throw j.h;
    }
}
