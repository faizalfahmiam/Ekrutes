package m0.h.d.v;

import java.util.Arrays;
import java.util.Map;
import m0.h.d.d;
import m0.h.d.e;
import m0.h.d.f;
import m0.h.d.j;
import m0.h.d.m;
import m0.h.d.n;
import m0.h.d.o;
import m0.h.d.q;
import m0.h.d.s.a;

public abstract class p extends k {
    public static final int[] d = {1, 1, 1};
    public static final int[] e = {1, 1, 1, 1, 1};
    public static final int[][] f;
    public static final int[][] g;
    public final StringBuilder a = new StringBuilder(20);
    public final o b = new o();
    public final g c = new g();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f = iArr;
        int[][] iArr2 = new int[20][];
        g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = f[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            g[i] = iArr4;
        }
    }

    public static int i(a aVar, int[] iArr, int i, int[][] iArr2) {
        k.f(aVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float e2 = k.e(iArr, iArr2[i3], 0.7f);
            if (e2 < f2) {
                i2 = i3;
                f2 = e2;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw j.h;
    }

    public static int[] m(a aVar, int i, boolean z, int[] iArr, int[] iArr2) {
        int i2 = aVar.g;
        int d2 = z ? aVar.d(i) : aVar.c(i);
        int length = iArr.length;
        boolean z2 = z;
        int i3 = 0;
        int i4 = d2;
        while (d2 < i2) {
            if (aVar.b(d2) != z2) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (k.e(iArr2, iArr, 0.7f) < 0.48f) {
                    return new int[]{i4, d2};
                } else {
                    i4 += iArr2[0] + iArr2[1];
                    int i5 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i3] = 0;
                    i3 = i5;
                }
                iArr2[i3] = 1;
                z2 = !z2;
            }
            d2++;
        }
        throw j.h;
    }

    public static int[] n(a aVar) {
        int[] iArr = d;
        int[] iArr2 = new int[iArr.length];
        int[] iArr3 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            Arrays.fill(iArr2, 0, iArr.length, 0);
            iArr3 = m(aVar, i, false, iArr, iArr2);
            int i2 = iArr3[0];
            int i3 = iArr3[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = aVar.e(i4, i2, false);
            }
            i = i3;
        }
        return iArr3;
    }

    @Override // m0.h.d.v.k
    public n c(int i, a aVar, Map<e, ?> map) {
        return l(i, aVar, n(aVar), map);
    }

    public boolean h(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        int digit = Character.digit(str.charAt(i), 10);
        CharSequence subSequence = str.subSequence(0, i);
        int length2 = subSequence.length();
        int i2 = 0;
        for (int i3 = length2 - 1; i3 >= 0; i3 -= 2) {
            int charAt = subSequence.charAt(i3) - '0';
            if (charAt < 0 || charAt > 9) {
                throw f.a();
            }
            i2 += charAt;
        }
        int i4 = i2 * 3;
        while (true) {
            length2 -= 2;
            if (length2 >= 0) {
                int charAt2 = subSequence.charAt(length2) - '0';
                if (charAt2 >= 0 && charAt2 <= 9) {
                    i4 += charAt2;
                }
            } else if ((1000 - i4) % 10 == digit) {
                return true;
            } else {
                return false;
            }
        }
        throw f.a();
    }

    public int[] j(a aVar, int i) {
        int[] iArr = d;
        return m(aVar, i, false, iArr, new int[iArr.length]);
    }

    public abstract int k(a aVar, int[] iArr, StringBuilder sb);

    public n l(int i, a aVar, int[] iArr, Map<e, ?> map) {
        int i2;
        boolean z;
        String str = null;
        q qVar = map == null ? null : (q) map.get(e.NEED_RESULT_POINT_CALLBACK);
        if (qVar != null) {
            qVar.a(new m0.h.d.p(((float) (iArr[0] + iArr[1])) / 2.0f, (float) i));
        }
        StringBuilder sb = this.a;
        sb.setLength(0);
        int k = k(aVar, iArr, sb);
        if (qVar != null) {
            qVar.a(new m0.h.d.p((float) k, (float) i));
        }
        int[] j = j(aVar, k);
        if (qVar != null) {
            qVar.a(new m0.h.d.p(((float) (j[0] + j[1])) / 2.0f, (float) i));
        }
        int i3 = j[1];
        int i4 = (i3 - j[0]) + i3;
        if (i4 >= aVar.g || !aVar.e(i3, i4, false)) {
            throw j.h;
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw f.a();
        } else if (h(sb2)) {
            m0.h.d.a o = o();
            float f2 = (float) i;
            n nVar = new n(sb2, null, new m0.h.d.p[]{new m0.h.d.p(((float) (iArr[1] + iArr[0])) / 2.0f, f2), new m0.h.d.p(((float) (j[1] + j[0])) / 2.0f, f2)}, o);
            try {
                n a2 = this.b.a(i, aVar, j[1]);
                nVar.b(o.UPC_EAN_EXTENSION, a2.a);
                nVar.a(a2.e);
                m0.h.d.p[] pVarArr = a2.c;
                m0.h.d.p[] pVarArr2 = nVar.c;
                if (pVarArr2 == null) {
                    nVar.c = pVarArr;
                } else if (pVarArr != null && pVarArr.length > 0) {
                    m0.h.d.p[] pVarArr3 = new m0.h.d.p[(pVarArr2.length + pVarArr.length)];
                    System.arraycopy(pVarArr2, 0, pVarArr3, 0, pVarArr2.length);
                    System.arraycopy(pVarArr, 0, pVarArr3, pVarArr2.length, pVarArr.length);
                    nVar.c = pVarArr3;
                }
                i2 = a2.a.length();
            } catch (m unused) {
                i2 = 0;
            }
            int[] iArr2 = map == null ? null : (int[]) map.get(e.ALLOWED_EAN_EXTENSIONS);
            if (iArr2 != null) {
                int length = iArr2.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        z = false;
                        break;
                    } else if (i2 == iArr2[i5]) {
                        z = true;
                        break;
                    } else {
                        i5++;
                    }
                }
                if (!z) {
                    throw j.h;
                }
            }
            if (o == m0.h.d.a.EAN_13 || o == m0.h.d.a.UPC_A) {
                g gVar = this.c;
                gVar.b();
                int parseInt = Integer.parseInt(sb2.substring(0, 3));
                int size = gVar.a.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size) {
                        int[] iArr3 = gVar.a.get(i6);
                        int i7 = iArr3[0];
                        if (parseInt < i7) {
                            break;
                        }
                        if (iArr3.length != 1) {
                            i7 = iArr3[1];
                        }
                        if (parseInt <= i7) {
                            str = gVar.b.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        break;
                    }
                }
                if (str != null) {
                    nVar.b(o.POSSIBLE_COUNTRY, str);
                }
            }
            return nVar;
        } else {
            throw d.a();
        }
    }

    public abstract m0.h.d.a o();
}
