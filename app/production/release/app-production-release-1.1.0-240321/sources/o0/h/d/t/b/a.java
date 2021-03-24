package o0.h.d.t.b;

import o0.h.d.f;
import o0.h.d.s.b;

public final class a {
    public final b a;
    public final b b;
    public final e c;

    public a(b bVar) {
        int i;
        int i2 = bVar.g;
        if (i2 < 8 || i2 > 144 || (i2 & 1) != 0) {
            throw f.a();
        }
        int i3 = bVar.f;
        e[] eVarArr = e.h;
        if ((i2 & 1) == 0 && (i3 & 1) == 0) {
            e[] eVarArr2 = e.h;
            for (e eVar : eVarArr2) {
                int i4 = eVar.b;
                if (i4 == i2 && (i = eVar.c) == i3) {
                    this.c = eVar;
                    if (bVar.g == i4) {
                        int i5 = eVar.d;
                        int i6 = eVar.e;
                        int i7 = i4 / i5;
                        int i8 = i / i6;
                        b bVar2 = new b(i8 * i6, i7 * i5);
                        for (int i9 = 0; i9 < i7; i9++) {
                            int i10 = i9 * i5;
                            for (int i11 = 0; i11 < i8; i11++) {
                                int i12 = i11 * i6;
                                for (int i13 = 0; i13 < i5; i13++) {
                                    int i14 = ((i5 + 2) * i9) + 1 + i13;
                                    int i15 = i10 + i13;
                                    for (int i16 = 0; i16 < i6; i16++) {
                                        if (bVar.c(((i6 + 2) * i11) + 1 + i16, i14)) {
                                            bVar2.k(i12 + i16, i15);
                                        }
                                    }
                                }
                            }
                        }
                        this.a = bVar2;
                        this.b = new b(bVar2.f, bVar2.g);
                        return;
                    }
                    throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                }
            }
            throw f.a();
        }
        throw f.a();
    }

    public final boolean a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.b.k(i2, i);
        return this.a.c(i2, i);
    }

    public final int b(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (a(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (a(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (a(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (a(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (a(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (a(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return a(i, i2, i3, i4) ? i15 | 1 : i15;
    }
}
