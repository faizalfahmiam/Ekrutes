package m0.h.d.v;

import m0.h.d.j;
import m0.h.d.s.a;

public final class e extends p {
    public static final int[] i = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public final int[] h = new int[4];

    @Override // m0.h.d.v.p
    public int k(a aVar, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int i2 = aVar.g;
        int i3 = iArr[1];
        int i4 = 0;
        for (int i5 = 0; i5 < 6 && i3 < i2; i5++) {
            int i6 = p.i(aVar, iArr2, i3, p.g);
            sb.append((char) ((i6 % 10) + 48));
            for (int i7 : iArr2) {
                i3 += i7;
            }
            if (i6 >= 10) {
                i4 |= 1 << (5 - i5);
            }
        }
        for (int i8 = 0; i8 < 10; i8++) {
            if (i4 == i[i8]) {
                sb.insert(0, (char) (i8 + 48));
                int[] iArr3 = p.e;
                int i9 = p.m(aVar, i3, true, iArr3, new int[iArr3.length])[1];
                for (int i10 = 0; i10 < 6 && i9 < i2; i10++) {
                    sb.append((char) (p.i(aVar, iArr2, i9, p.f) + 48));
                    for (int i11 : iArr2) {
                        i9 += i11;
                    }
                }
                return i9;
            }
        }
        throw j.h;
    }

    @Override // m0.h.d.v.p
    public m0.h.d.a o() {
        return m0.h.d.a.EAN_13;
    }
}
