package o0.h.d.v;

import o0.h.d.s.a;

public final class f extends p {
    public final int[] h = new int[4];

    @Override // o0.h.d.v.p
    public int k(a aVar, int[] iArr, StringBuilder sb) {
        int[][] iArr2 = p.f;
        int[] iArr3 = this.h;
        iArr3[0] = 0;
        iArr3[1] = 0;
        iArr3[2] = 0;
        iArr3[3] = 0;
        int i = aVar.g;
        int i2 = iArr[1];
        for (int i3 = 0; i3 < 4 && i2 < i; i3++) {
            sb.append((char) (p.i(aVar, iArr3, i2, iArr2) + 48));
            for (int i4 : iArr3) {
                i2 += i4;
            }
        }
        int[] iArr4 = p.e;
        int i5 = p.m(aVar, i2, true, iArr4, new int[iArr4.length])[1];
        for (int i6 = 0; i6 < 4 && i5 < i; i6++) {
            sb.append((char) (p.i(aVar, iArr3, i5, iArr2) + 48));
            for (int i7 : iArr3) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // o0.h.d.v.p
    public o0.h.d.a o() {
        return o0.h.d.a.EAN_8;
    }
}
