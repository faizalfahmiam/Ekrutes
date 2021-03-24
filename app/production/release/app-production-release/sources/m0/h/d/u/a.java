package m0.h.d.u;

import java.text.DecimalFormat;
import java.util.Map;
import java.util.Objects;
import m0.h.d.e;
import m0.h.d.f;
import m0.h.d.j;
import m0.h.d.l;
import m0.h.d.n;
import m0.h.d.o;
import m0.h.d.p;
import m0.h.d.s.b;
import m0.h.d.u.b.c;

public final class a implements l {
    public static final p[] b = new p[0];
    public final c a = new c();

    @Override // m0.h.d.l
    public n a(m0.h.d.c cVar, Map<e, ?> map) {
        int i;
        String str;
        StringBuilder sb;
        int i2;
        if (map == null || !map.containsKey(e.PURE_BARCODE)) {
            throw j.h;
        }
        b a2 = cVar.a();
        int i3 = a2.f;
        int i4 = a2.g;
        int i5 = -1;
        int i6 = 0;
        int i7 = -1;
        for (int i8 = 0; i8 < a2.g; i8++) {
            int i9 = 0;
            while (true) {
                int i10 = a2.h;
                if (i9 >= i10) {
                    break;
                }
                int i11 = a2.i[(i10 * i8) + i9];
                if (i11 != 0) {
                    if (i8 < i4) {
                        i4 = i8;
                    }
                    if (i8 > i7) {
                        i7 = i8;
                    }
                    int i12 = i9 << 5;
                    if (i12 < i3) {
                        int i13 = 0;
                        while ((i11 << (31 - i13)) == 0) {
                            i13++;
                        }
                        int i14 = i13 + i12;
                        if (i14 < i3) {
                            i3 = i14;
                        }
                    }
                    if (i12 + 31 > i5) {
                        int i15 = 31;
                        while ((i11 >>> i15) == 0) {
                            i15--;
                        }
                        int i16 = i12 + i15;
                        if (i16 > i5) {
                            i5 = i16;
                        }
                    }
                }
                i9++;
            }
        }
        int[] iArr = (i5 < i3 || i7 < i4) ? null : new int[]{i3, i4, (i5 - i3) + 1, (i7 - i4) + 1};
        if (iArr != null) {
            int i17 = iArr[0];
            int i18 = iArr[1];
            int i19 = iArr[2];
            int i20 = iArr[3];
            int i21 = (30 + 31) / 32;
            int[] iArr2 = new int[(i21 * 33)];
            for (int i22 = 0; i22 < 33; i22++) {
                int i23 = (((i20 / 2) + (i22 * i20)) / 33) + i18;
                for (int i24 = 0; i24 < 30; i24++) {
                    if (a2.c((((((i22 & 1) * i19) / 2) + ((i19 / 2) + (i24 * i19))) / 30) + i17, i23)) {
                        int i25 = (i24 / 32) + (i22 * i21);
                        iArr2[i25] = (1 << (i24 & 31)) | iArr2[i25];
                    }
                }
            }
            c cVar2 = this.a;
            Objects.requireNonNull(cVar2);
            byte[] bArr = new byte[144];
            for (int i26 = 0; i26 < 33; i26++) {
                int[] iArr3 = m0.h.d.u.b.a.a[i26];
                for (int i27 = 0; i27 < 30; i27++) {
                    int i28 = iArr3[i27];
                    if (i28 >= 0) {
                        if (((iArr2[(i27 / 32) + (i26 * i21)] >>> (i27 & 31)) & 1) != 0) {
                            int i29 = i28 / 6;
                            bArr[i29] = (byte) (((byte) (1 << (5 - (i28 % 6)))) | bArr[i29]);
                        }
                    }
                }
            }
            cVar2.a(bArr, 0, 10, 10, 0);
            int i30 = bArr[0] & 15;
            if (i30 == 2 || i30 == 3 || i30 == 4) {
                cVar2.a(bArr, 20, 84, 40, 1);
                cVar2.a(bArr, 20, 84, 40, 2);
                i = 94;
            } else if (i30 == 5) {
                cVar2.a(bArr, 20, 68, 56, 1);
                cVar2.a(bArr, 20, 68, 56, 2);
                i = 78;
            } else {
                throw f.a();
            }
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, 10);
            System.arraycopy(bArr, 20, bArr2, 10, i - 10);
            StringBuilder sb2 = new StringBuilder(144);
            if (i30 == 2 || i30 == 3) {
                if (i30 == 2) {
                    str = new DecimalFormat("0000000000".substring(0, m0.h.d.u.b.b.a(bArr2, new byte[]{39, 40, 41, 42, 31, 32}))).format((long) m0.h.d.u.b.b.a(bArr2, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2}));
                } else {
                    String[] strArr = m0.h.d.u.b.b.a;
                    str = String.valueOf(new char[]{strArr[0].charAt(m0.h.d.u.b.b.a(bArr2, new byte[]{39, 40, 41, 42, 31, 32})), strArr[0].charAt(m0.h.d.u.b.b.a(bArr2, new byte[]{33, 34, 35, 36, 25, 26})), strArr[0].charAt(m0.h.d.u.b.b.a(bArr2, new byte[]{27, 28, 29, 30, 19, 20})), strArr[0].charAt(m0.h.d.u.b.b.a(bArr2, new byte[]{21, 22, 23, 24, 13, 14})), strArr[0].charAt(m0.h.d.u.b.b.a(bArr2, new byte[]{15, 16, 17, 18, 7, 8})), strArr[0].charAt(m0.h.d.u.b.b.a(bArr2, new byte[]{9, 10, 11, 12, 1, 2}))});
                }
                DecimalFormat decimalFormat = new DecimalFormat("000");
                String format = decimalFormat.format((long) m0.h.d.u.b.b.a(bArr2, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38}));
                String format2 = decimalFormat.format((long) m0.h.d.u.b.b.a(bArr2, new byte[]{55, 56, 57, 58, 59, 60, 49, 50, 51, 52}));
                sb2.append(m0.h.d.u.b.b.b(bArr2, 10, 84));
                if (sb2.toString().startsWith("[)>\u001e01\u001d")) {
                    i6 = 9;
                    sb = new StringBuilder();
                } else {
                    sb = new StringBuilder();
                }
                sb.append(str);
                sb.append((char) 29);
                sb.append(format);
                sb.append((char) 29);
                sb.append(format2);
                sb.append((char) 29);
                sb2.insert(i6, sb.toString());
            } else {
                if (i30 == 4) {
                    i2 = 93;
                } else if (i30 == 5) {
                    i2 = 77;
                }
                sb2.append(m0.h.d.u.b.b.b(bArr2, 1, i2));
            }
            String sb3 = sb2.toString();
            String valueOf = String.valueOf(i30);
            n nVar = new n(sb3, bArr2, b, m0.h.d.a.MAXICODE);
            if (valueOf != null) {
                nVar.b(o.ERROR_CORRECTION_LEVEL, valueOf);
            }
            return nVar;
        }
        throw j.h;
    }

    @Override // m0.h.d.l
    public void b() {
    }
}
