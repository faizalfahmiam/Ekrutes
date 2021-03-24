package o0.h.d.r.d;

import o0.h.d.j;
import o0.h.d.p;
import o0.h.d.s.b;
import o0.h.d.s.f;
import o0.h.d.s.i;
import o0.h.d.s.l.c;
import o0.h.d.s.l.d;

public final class a {
    public static final int[] g = {3808, 476, 2107, 1799};
    public final b a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* renamed from: o0.h.d.r.d.a$a  reason: collision with other inner class name */
    public static final class C0112a {
        public final int a;
        public final int b;

        public C0112a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return "<" + this.a + ' ' + this.b + '>';
        }
    }

    public a(b bVar) {
        this.a = bVar;
    }

    public static p[] b(p[] pVarArr, int i, int i2) {
        float f2 = ((float) i2) / (((float) i) * 2.0f);
        float f3 = pVarArr[0].a - pVarArr[2].a;
        float f4 = pVarArr[0].b - pVarArr[2].b;
        float f5 = (pVarArr[0].a + pVarArr[2].a) / 2.0f;
        float f6 = (pVarArr[0].b + pVarArr[2].b) / 2.0f;
        float f7 = f3 * f2;
        float f8 = f4 * f2;
        p pVar = new p(f5 + f7, f6 + f8);
        p pVar2 = new p(f5 - f7, f6 - f8);
        float f9 = pVarArr[1].a - pVarArr[3].a;
        float f10 = pVarArr[1].b - pVarArr[3].b;
        float f11 = (pVarArr[1].a + pVarArr[3].a) / 2.0f;
        float f12 = (pVarArr[1].b + pVarArr[3].b) / 2.0f;
        float f13 = f9 * f2;
        float f14 = f2 * f10;
        return new p[]{pVar, new p(f11 + f13, f12 + f14), pVar2, new p(f11 - f13, f12 - f14)};
    }

    public o0.h.d.r.a a(boolean z) {
        p pVar;
        p pVar2;
        p pVar3;
        p pVar4;
        p pVar5;
        p pVar6;
        p pVar7;
        p pVar8;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        C0112a aVar;
        int i5 = 2;
        int i6 = -1;
        int i7 = 1;
        try {
            b bVar = this.a;
            p[] b2 = new o0.h.d.s.k.a(bVar, 10, bVar.f / 2, bVar.g / 2).b();
            pVar3 = b2[0];
            pVar2 = b2[1];
            pVar = b2[2];
            pVar4 = b2[3];
        } catch (j unused) {
            b bVar2 = this.a;
            int i8 = bVar2.f / 2;
            int i9 = bVar2.g / 2;
            int i10 = i9 - 7;
            int i11 = i8 + 7 + 1;
            int i12 = i11;
            int i13 = i10;
            while (true) {
                i13--;
                if (!f(i12, i13) || this.a.c(i12, i13)) {
                    int i14 = i12 - 1;
                    int i15 = i13 + 1;
                } else {
                    i12++;
                }
            }
            int i142 = i12 - 1;
            int i152 = i13 + 1;
            while (f(i142, i152) && !this.a.c(i142, i152)) {
                i142++;
            }
            int i16 = i142 - 1;
            while (f(i16, i152) && !this.a.c(i16, i152)) {
                i152--;
            }
            p pVar9 = new p((float) i16, (float) (i152 + 1));
            int i17 = i9 + 7;
            int i18 = i17;
            while (true) {
                i18++;
                if (!f(i11, i18) || this.a.c(i11, i18)) {
                    int i19 = i11 - 1;
                    int i20 = i18 - 1;
                } else {
                    i11++;
                }
            }
            int i192 = i11 - 1;
            int i202 = i18 - 1;
            while (f(i192, i202) && !this.a.c(i192, i202)) {
                i192++;
            }
            int i21 = i192 - 1;
            while (f(i21, i202) && !this.a.c(i21, i202)) {
                i202++;
            }
            p pVar10 = new p((float) i21, (float) (i202 - 1));
            int i22 = i8 - 7;
            int i23 = i22 - 1;
            while (true) {
                i17++;
                if (!f(i23, i17) || this.a.c(i23, i17)) {
                    int i24 = i23 + 1;
                    int i25 = i17 - 1;
                } else {
                    i23--;
                }
            }
            int i242 = i23 + 1;
            int i252 = i17 - 1;
            while (f(i242, i252) && !this.a.c(i242, i252)) {
                i242--;
            }
            int i26 = i242 + 1;
            while (f(i26, i252) && !this.a.c(i26, i252)) {
                i252++;
            }
            p pVar11 = new p((float) i26, (float) (i252 - 1));
            do {
                i22--;
                i10--;
                if (!f(i22, i10)) {
                    break;
                }
            } while (!this.a.c(i22, i10));
            int i27 = i22 + 1;
            int i28 = i10 + 1;
            while (f(i27, i28) && !this.a.c(i27, i28)) {
                i27--;
            }
            int i29 = i27 + 1;
            while (f(i29, i28) && !this.a.c(i29, i28)) {
                i28--;
            }
            pVar4 = new p((float) i29, (float) (i28 + 1));
            pVar = pVar11;
            pVar2 = pVar10;
            pVar3 = pVar9;
        }
        int y = o0.h.a.c.a.y((((pVar3.a + pVar4.a) + pVar2.a) + pVar.a) / 4.0f);
        int y2 = o0.h.a.c.a.y((((pVar3.b + pVar4.b) + pVar2.b) + pVar.b) / 4.0f);
        try {
            p[] b3 = new o0.h.d.s.k.a(this.a, 15, y, y2).b();
            pVar7 = b3[0];
            pVar6 = b3[1];
            pVar5 = b3[2];
            pVar8 = b3[3];
        } catch (j unused2) {
            int i30 = y2 - 7;
            int i31 = y + 7 + 1;
            int i32 = i31;
            int i33 = i30;
            while (true) {
                i33--;
                if (!f(i32, i33) || this.a.c(i32, i33)) {
                    int i34 = i32 - 1;
                    int i35 = i33 + 1;
                } else {
                    i32++;
                }
            }
            int i342 = i32 - 1;
            int i352 = i33 + 1;
            while (f(i342, i352) && !this.a.c(i342, i352)) {
                i342++;
            }
            int i36 = i342 - 1;
            while (f(i36, i352) && !this.a.c(i36, i352)) {
                i352--;
            }
            p pVar12 = new p((float) i36, (float) (i352 + 1));
            int i37 = y2 + 7;
            int i38 = i37;
            while (true) {
                i38++;
                if (!f(i31, i38) || this.a.c(i31, i38)) {
                    int i39 = i31 - 1;
                    int i40 = i38 - 1;
                } else {
                    i31++;
                }
            }
            int i392 = i31 - 1;
            int i402 = i38 - 1;
            while (f(i392, i402) && !this.a.c(i392, i402)) {
                i392++;
            }
            int i41 = i392 - 1;
            while (f(i41, i402) && !this.a.c(i41, i402)) {
                i402++;
            }
            p pVar13 = new p((float) i41, (float) (i402 - 1));
            int i42 = y - 7;
            int i43 = i42 - 1;
            while (true) {
                i37++;
                if (!f(i43, i37) || this.a.c(i43, i37)) {
                    int i44 = i43 + 1;
                    int i45 = i37 - 1;
                } else {
                    i43--;
                }
            }
            int i442 = i43 + 1;
            int i452 = i37 - 1;
            while (f(i442, i452) && !this.a.c(i442, i452)) {
                i442--;
            }
            int i46 = i442 + 1;
            while (f(i46, i452) && !this.a.c(i46, i452)) {
                i452++;
            }
            p pVar14 = new p((float) i46, (float) (i452 - 1));
            do {
                i42--;
                i30--;
                if (!f(i42, i30)) {
                    break;
                }
            } while (!this.a.c(i42, i30));
            int i47 = i42 + 1;
            int i48 = i30 + 1;
            while (f(i47, i48) && !this.a.c(i47, i48)) {
                i47--;
            }
            int i49 = i47 + 1;
            while (f(i49, i48) && !this.a.c(i49, i48)) {
                i48--;
            }
            pVar8 = new p((float) i49, (float) (i48 + 1));
            pVar7 = pVar12;
            pVar5 = pVar14;
            pVar6 = pVar13;
        }
        C0112a aVar2 = new C0112a(o0.h.a.c.a.y((((pVar7.a + pVar8.a) + pVar6.a) + pVar5.a) / 4.0f), o0.h.a.c.a.y((((pVar7.b + pVar8.b) + pVar6.b) + pVar5.b) / 4.0f));
        this.e = 1;
        C0112a aVar3 = aVar2;
        C0112a aVar4 = aVar3;
        C0112a aVar5 = aVar4;
        boolean z2 = true;
        while (this.e < 9) {
            C0112a e2 = e(aVar2, z2, i7, i6);
            C0112a e3 = e(aVar3, z2, i7, i7);
            C0112a e4 = e(aVar4, z2, i6, i7);
            C0112a e5 = e(aVar5, z2, i6, i6);
            if (this.e > i5) {
                double i50 = (double) ((o0.h.a.c.a.i(e5.a, e5.b, e2.a, e2.b) * ((float) this.e)) / (o0.h.a.c.a.i(aVar5.a, aVar5.b, aVar2.a, aVar2.b) * ((float) (this.e + i5))));
                if (i50 < 0.75d || i50 > 1.25d) {
                    break;
                }
                C0112a aVar6 = new C0112a(e2.a - 3, e2.b + 3);
                C0112a aVar7 = new C0112a(e3.a - 3, e3.b - 3);
                C0112a aVar8 = new C0112a(e4.a + 3, e4.b - 3);
                aVar = e2;
                C0112a aVar9 = new C0112a(e5.a + 3, e5.b + 3);
                int c2 = c(aVar9, aVar6);
                if (!(c2 != 0 && c(aVar6, aVar7) == c2 && c(aVar7, aVar8) == c2 && c(aVar8, aVar9) == c2)) {
                    break;
                }
            } else {
                aVar = e2;
            }
            z2 = !z2;
            this.e++;
            aVar5 = e5;
            aVar3 = e3;
            aVar4 = e4;
            aVar2 = aVar;
            i5 = 2;
            i6 = -1;
            i7 = 1;
        }
        int i51 = this.e;
        if (i51 == 5 || i51 == 7) {
            this.b = i51 == 5;
            int i52 = i51 * 2;
            p[] b4 = b(new p[]{new p(((float) aVar2.a) + 0.5f, ((float) aVar2.b) - 0.5f), new p(((float) aVar3.a) + 0.5f, ((float) aVar3.b) + 0.5f), new p(((float) aVar4.a) - 0.5f, ((float) aVar4.b) + 0.5f), new p(((float) aVar5.a) - 0.5f, ((float) aVar5.b) - 0.5f)}, i52 - 3, i52);
            if (z) {
                p pVar15 = b4[0];
                b4[0] = b4[2];
                b4[2] = pVar15;
            }
            if (!g(b4[0]) || !g(b4[1]) || !g(b4[2]) || !g(b4[3])) {
                throw j.h;
            }
            int i53 = this.e * 2;
            int[] iArr = {h(b4[0], b4[1], i53), h(b4[1], b4[2], i53), h(b4[2], b4[3], i53), h(b4[3], b4[0], i53)};
            int i54 = 0;
            for (int i55 = 0; i55 < 4; i55++) {
                int i56 = iArr[i55];
                i54 = (i54 << 3) + ((i56 >> (i53 - 2)) << 1) + (i56 & 1);
            }
            int i57 = ((i54 & 1) << 11) + (i54 >> 1);
            for (int i58 = 0; i58 < 4; i58++) {
                if (Integer.bitCount(g[i58] ^ i57) <= 2) {
                    this.f = i58;
                    long j2 = 0;
                    for (int i59 = 0; i59 < 4; i59++) {
                        int i60 = iArr[(this.f + i59) % 4];
                        if (this.b) {
                            j = j2 << 7;
                            i4 = (i60 >> 1) & 127;
                        } else {
                            j = j2 << 10;
                            i4 = ((i60 >> 1) & 31) + ((i60 >> 2) & 992);
                        }
                        j2 = j + ((long) i4);
                    }
                    int i61 = 7;
                    if (this.b) {
                        i = 2;
                    } else {
                        i = 4;
                        i61 = 10;
                    }
                    int i62 = i61 - i;
                    int[] iArr2 = new int[i61];
                    while (true) {
                        i61--;
                        if (i61 >= 0) {
                            iArr2[i61] = ((int) j2) & 15;
                            j2 >>= 4;
                        } else {
                            try {
                                break;
                            } catch (d unused3) {
                                throw j.h;
                            }
                        }
                    }
                    new c(o0.h.d.s.l.a.k).a(iArr2, i62);
                    int i63 = 0;
                    for (int i64 = 0; i64 < i; i64++) {
                        i63 = (i63 << 4) + iArr2[i64];
                    }
                    if (this.b) {
                        i2 = 1;
                        this.c = (i63 >> 6) + 1;
                        i3 = i63 & 63;
                    } else {
                        i2 = 1;
                        this.c = (i63 >> 11) + 1;
                        i3 = i63 & 2047;
                    }
                    this.d = i3 + i2;
                    b bVar3 = this.a;
                    int i65 = this.f;
                    p pVar16 = b4[i65 % 4];
                    p pVar17 = b4[(i65 + 1) % 4];
                    p pVar18 = b4[(i65 + 2) % 4];
                    p pVar19 = b4[(i65 + 3) % 4];
                    f fVar = f.a;
                    int d2 = d();
                    float f2 = ((float) d2) / 2.0f;
                    float f3 = (float) this.e;
                    float f4 = f2 - f3;
                    float f5 = f2 + f3;
                    return new o0.h.d.r.a(fVar.a(bVar3, d2, d2, i.a(f4, f4, f5, f4, f5, f5, f4, f5, pVar16.a, pVar16.b, pVar17.a, pVar17.b, pVar18.a, pVar18.b, pVar19.a, pVar19.b)), b(b4, this.e * 2, d()), this.b, this.d, this.c);
                }
            }
            throw j.h;
        }
        throw j.h;
    }

    public final int c(C0112a aVar, C0112a aVar2) {
        float i = o0.h.a.c.a.i(aVar.a, aVar.b, aVar2.a, aVar2.b);
        int i2 = aVar2.a;
        int i3 = aVar.a;
        float f2 = ((float) (i2 - i3)) / i;
        int i4 = aVar2.b;
        int i5 = aVar.b;
        float f3 = ((float) (i4 - i5)) / i;
        float f4 = (float) i3;
        float f5 = (float) i5;
        boolean c2 = this.a.c(i3, i5);
        int ceil = (int) Math.ceil((double) i);
        boolean z = false;
        int i6 = 0;
        for (int i7 = 0; i7 < ceil; i7++) {
            f4 += f2;
            f5 += f3;
            if (this.a.c(o0.h.a.c.a.y(f4), o0.h.a.c.a.y(f5)) != c2) {
                i6++;
            }
        }
        float f6 = ((float) i6) / i;
        if (f6 > 0.1f && f6 < 0.9f) {
            return 0;
        }
        if (f6 <= 0.1f) {
            z = true;
        }
        return z == c2 ? 1 : -1;
    }

    public final int d() {
        if (this.b) {
            return (this.c * 4) + 11;
        }
        int i = this.c;
        if (i <= 4) {
            return (i * 4) + 15;
        }
        return ((((i - 4) / 8) + 1) * 2) + (i * 4) + 15;
    }

    public final C0112a e(C0112a aVar, boolean z, int i, int i2) {
        int i3 = aVar.a + i;
        int i4 = aVar.b;
        while (true) {
            i4 += i2;
            if (!f(i3, i4) || this.a.c(i3, i4) != z) {
                int i5 = i3 - i;
                int i6 = i4 - i2;
            } else {
                i3 += i;
            }
        }
        int i52 = i3 - i;
        int i62 = i4 - i2;
        while (f(i52, i62) && this.a.c(i52, i62) == z) {
            i52 += i;
        }
        int i7 = i52 - i;
        while (f(i7, i62) && this.a.c(i7, i62) == z) {
            i62 += i2;
        }
        return new C0112a(i7, i62 - i2);
    }

    public final boolean f(int i, int i2) {
        if (i < 0) {
            return false;
        }
        b bVar = this.a;
        return i < bVar.f && i2 > 0 && i2 < bVar.g;
    }

    public final boolean g(p pVar) {
        return f(o0.h.a.c.a.y(pVar.a), o0.h.a.c.a.y(pVar.b));
    }

    public final int h(p pVar, p pVar2, int i) {
        float h = o0.h.a.c.a.h(pVar.a, pVar.b, pVar2.a, pVar2.b);
        float f2 = h / ((float) i);
        float f3 = pVar.a;
        float f4 = pVar.b;
        float f5 = ((pVar2.a - f3) * f2) / h;
        float f6 = ((pVar2.b - f4) * f2) / h;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f7 = (float) i3;
            if (this.a.c(o0.h.a.c.a.y((f7 * f5) + f3), o0.h.a.c.a.y((f7 * f6) + f4))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }
}
