package o0.h.d.v;

import java.util.EnumMap;
import o0.h.d.j;
import o0.h.d.m;
import o0.h.d.n;
import o0.h.d.p;
import o0.h.d.s.a;

public final class o {
    public static final int[] c = {1, 1, 2};
    public final m a = new m();
    public final n b = new n();

    public n a(int i, a aVar, int i2) {
        EnumMap enumMap;
        int[] iArr = c;
        int[] m = p.m(aVar, i2, false, iArr, new int[iArr.length]);
        try {
            return this.b.a(i, aVar, m);
        } catch (m unused) {
            m mVar = this.a;
            StringBuilder sb = mVar.b;
            sb.setLength(0);
            int[] iArr2 = mVar.a;
            iArr2[0] = 0;
            iArr2[1] = 0;
            iArr2[2] = 0;
            iArr2[3] = 0;
            int i3 = aVar.g;
            int i4 = m[1];
            int i5 = 0;
            for (int i6 = 0; i6 < 2 && i4 < i3; i6++) {
                int i7 = p.i(aVar, iArr2, i4, p.g);
                sb.append((char) ((i7 % 10) + 48));
                for (int i8 : iArr2) {
                    i4 += i8;
                }
                if (i7 >= 10) {
                    i5 |= 1 << (1 - i6);
                }
                if (i6 != 1) {
                    i4 = aVar.d(aVar.c(i4));
                }
            }
            if (sb.length() != 2) {
                throw j.h;
            } else if (Integer.parseInt(sb.toString()) % 4 == i5) {
                String sb2 = sb.toString();
                if (sb2.length() != 2) {
                    enumMap = null;
                } else {
                    enumMap = new EnumMap(o0.h.d.o.class);
                    enumMap.put((Object) o0.h.d.o.ISSUE_NUMBER, (Object) Integer.valueOf(sb2));
                }
                float f = (float) i;
                n nVar = new n(sb2, null, new p[]{new p(((float) (m[0] + m[1])) / 2.0f, f), new p((float) i4, f)}, o0.h.d.a.UPC_EAN_EXTENSION);
                if (enumMap != null) {
                    nVar.a(enumMap);
                }
                return nVar;
            } else {
                throw j.h;
            }
        }
    }
}
