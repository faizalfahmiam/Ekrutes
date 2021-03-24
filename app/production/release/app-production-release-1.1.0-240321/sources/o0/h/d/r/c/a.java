package o0.h.d.r.c;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.Arrays;
import o0.d.a.k.e;
import o0.h.d.f;
import o0.h.d.m;
import o0.h.d.s.b;
import o0.h.d.s.l.c;
import o0.h.d.s.l.d;

public final class a {
    public static final String[] b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] c = {"CTRL_PS", " ", "a", "b", "c", "d", e.u, "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    public static final String[] e = {BuildConfig.FLAVOR, "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    public static final String[] f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};
    public o0.h.d.r.a a;

    /* renamed from: o0.h.d.r.c.a$a  reason: collision with other inner class name */
    public enum EnumC0111a {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    public static int b(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    public o0.h.d.s.e a(o0.h.d.r.a aVar) {
        int i;
        o0.h.d.s.l.a aVar2;
        String str;
        this.a = aVar;
        b bVar = aVar.a;
        boolean z = aVar.c;
        int i2 = aVar.e;
        int i3 = (z ? 11 : 14) + (i2 << 2);
        int[] iArr = new int[i3];
        int i4 = ((z ? 88 : R.styleable.AppCompatTheme_tooltipForegroundColor) + (i2 << 4)) * i2;
        boolean[] zArr = new boolean[i4];
        int i5 = 2;
        if (z) {
            for (int i6 = 0; i6 < i3; i6++) {
                iArr[i6] = i6;
            }
        } else {
            int i7 = i3 / 2;
            int i8 = ((((i7 - 1) / 15) * 2) + (i3 + 1)) / 2;
            for (int i9 = 0; i9 < i7; i9++) {
                int i10 = (i9 / 15) + i9;
                iArr[(i7 - i9) - 1] = (i8 - i10) - 1;
                iArr[i7 + i9] = i10 + i8 + 1;
            }
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i = 12;
            if (i11 >= i2) {
                break;
            }
            int i13 = (i2 - i11) << i5;
            if (z) {
                i = 9;
            }
            int i14 = i13 + i;
            int i15 = i11 << 1;
            int i16 = (i3 - 1) - i15;
            int i17 = 0;
            while (i17 < i14) {
                int i18 = i17 << 1;
                int i19 = 0;
                while (i19 < i5) {
                    int i20 = i15 + i19;
                    int i21 = i15 + i17;
                    zArr[i12 + i18 + i19] = bVar.c(iArr[i20], iArr[i21]);
                    int i22 = i16 - i19;
                    zArr[(i14 * 2) + i12 + i18 + i19] = bVar.c(iArr[i21], iArr[i22]);
                    int i23 = i16 - i17;
                    zArr[(i14 * 4) + i12 + i18 + i19] = bVar.c(iArr[i22], iArr[i23]);
                    zArr[(i14 * 6) + i12 + i18 + i19] = bVar.c(iArr[i23], iArr[i20]);
                    i19++;
                    z = z;
                    i2 = i2;
                    i5 = 2;
                }
                i17++;
                i5 = 2;
            }
            i12 += i14 << 3;
            i11++;
            i2 = i2;
            i5 = 2;
        }
        o0.h.d.r.a aVar3 = this.a;
        int i24 = aVar3.e;
        int i25 = 8;
        if (i24 <= 2) {
            aVar2 = o0.h.d.s.l.a.j;
            i = 6;
        } else if (i24 <= 8) {
            aVar2 = o0.h.d.s.l.a.n;
            i = 8;
        } else if (i24 <= 22) {
            i = 10;
            aVar2 = o0.h.d.s.l.a.i;
        } else {
            aVar2 = o0.h.d.s.l.a.h;
        }
        int i26 = aVar3.d;
        int i27 = i4 / i;
        if (i27 >= i26) {
            int i28 = i4 % i;
            int[] iArr2 = new int[i27];
            int i29 = 0;
            while (i29 < i27) {
                iArr2[i29] = b(zArr, i28, i);
                i29++;
                i28 += i;
            }
            try {
                new c(aVar2).a(iArr2, i27 - i26);
                int i30 = 1;
                int i31 = (1 << i) - 1;
                int i32 = 0;
                int i33 = 0;
                while (i32 < i26) {
                    int i34 = iArr2[i32];
                    if (i34 == 0 || i34 == i31) {
                        throw f.a();
                    }
                    if (i34 == i30 || i34 == i31 - 1) {
                        i33++;
                    }
                    i32++;
                    i30 = 1;
                }
                int i35 = (i26 * i) - i33;
                boolean[] zArr2 = new boolean[i35];
                int i36 = 0;
                for (int i37 = 0; i37 < i26; i37++) {
                    int i38 = iArr2[i37];
                    int i39 = 1;
                    if (i38 == 1 || i38 == i31 - 1) {
                        Arrays.fill(zArr2, i36, (i36 + i) - 1, i38 > 1);
                        i36 = (i - 1) + i36;
                    } else {
                        int i40 = i - 1;
                        while (i40 >= 0) {
                            int i41 = i36 + 1;
                            zArr2[i36] = ((i39 << i40) & i38) != 0;
                            i40--;
                            i36 = i41;
                            i39 = 1;
                        }
                    }
                }
                int i42 = (i35 + 7) / 8;
                byte[] bArr = new byte[i42];
                for (int i43 = 0; i43 < i42; i43++) {
                    int i44 = i43 << 3;
                    int i45 = i35 - i44;
                    bArr[i43] = (byte) (i45 >= 8 ? b(zArr2, i44, 8) : b(zArr2, i44, i45) << (8 - i45));
                }
                EnumC0111a aVar4 = EnumC0111a.UPPER;
                StringBuilder sb = new StringBuilder(20);
                EnumC0111a aVar5 = aVar4;
                EnumC0111a aVar6 = aVar5;
                int i46 = 0;
                while (i46 < i35) {
                    EnumC0111a aVar7 = EnumC0111a.BINARY;
                    if (aVar5 == aVar7) {
                        if (i35 - i46 < 5) {
                            break;
                        }
                        int b2 = b(zArr2, i46, 5);
                        i46 += 5;
                        if (b2 == 0) {
                            if (i35 - i46 < 11) {
                                break;
                            }
                            b2 = b(zArr2, i46, 11) + 31;
                            i46 += 11;
                        }
                        int i47 = 0;
                        while (true) {
                            if (i47 >= b2) {
                                break;
                            } else if (i35 - i46 < i25) {
                                i46 = i35;
                                break;
                            } else {
                                sb.append((char) b(zArr2, i46, i25));
                                i46 += 8;
                                i47++;
                            }
                        }
                        aVar5 = aVar6;
                    } else {
                        EnumC0111a aVar8 = EnumC0111a.DIGIT;
                        int i48 = aVar5 == aVar8 ? 4 : 5;
                        if (i35 - i46 < i48) {
                            break;
                        }
                        int b3 = b(zArr2, i46, i48);
                        i46 += i48;
                        int ordinal = aVar5.ordinal();
                        if (ordinal == 0) {
                            str = b[b3];
                        } else if (ordinal == 1) {
                            str = c[b3];
                        } else if (ordinal == 2) {
                            str = d[b3];
                        } else if (ordinal == 3) {
                            str = f[b3];
                        } else if (ordinal == 4) {
                            str = e[b3];
                        } else {
                            throw new IllegalStateException("Bad table");
                        }
                        if (str.startsWith("CTRL_")) {
                            char charAt = str.charAt(5);
                            if (charAt != 'B') {
                                if (charAt != 'D') {
                                    aVar7 = charAt != 'P' ? charAt != 'L' ? charAt != 'M' ? aVar4 : EnumC0111a.MIXED : EnumC0111a.LOWER : EnumC0111a.PUNCT;
                                } else {
                                    aVar7 = aVar8;
                                }
                            }
                            if (str.charAt(6) == 'L') {
                                aVar5 = aVar7;
                            } else {
                                aVar6 = aVar5;
                                aVar5 = aVar7;
                                i25 = 8;
                            }
                        } else {
                            sb.append(str);
                            aVar5 = aVar6;
                        }
                    }
                    aVar6 = aVar5;
                    i25 = 8;
                }
                o0.h.d.s.e eVar = new o0.h.d.s.e(bArr, sb.toString(), null, null);
                eVar.b = i35;
                return eVar;
            } catch (d e2) {
                if (m.f) {
                    throw new f(e2);
                }
                throw f.h;
            }
        } else {
            throw f.a();
        }
    }
}
