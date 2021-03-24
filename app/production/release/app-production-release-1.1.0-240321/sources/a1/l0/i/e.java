package a1.l0.i;

import a1.l0.c;
import b1.j;
import com.karumi.dexter.BuildConfig;
import o0.b.a.a.a;
import p0.d0.g;
import p0.z.c.i;

public final class e {
    public static final j a = j.j.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] c = new String[64];
    public static final String[] d;
    public static final e e = new e();

    static {
        String[] strArr = new String[256];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            i.b(binaryString, "Integer.toBinaryString(it)");
            strArr[i] = g.v(c.i("%8s", binaryString), ' ', '0', false, 4);
        }
        d = strArr;
        String[] strArr2 = c;
        strArr2[0] = BuildConfig.FLAVOR;
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i2 = 0; i2 < 1; i2++) {
            int i3 = iArr[i2];
            String[] strArr3 = c;
            int i4 = i3 | 8;
            String str = strArr3[i3];
            strArr3[i4] = str + ((Object) "|PADDED");
        }
        String[] strArr4 = c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 < 1; i7++) {
                int i8 = iArr[i7];
                String[] strArr5 = c;
                int i9 = i8 | i6;
                strArr5[i9] = strArr5[i8] + "|" + strArr5[i6];
                StringBuilder sb = new StringBuilder();
                sb.append(strArr5[i8]);
                sb.append("|");
                strArr5[i9 | 8] = a.l(sb, strArr5[i6], "|PADDED");
            }
        }
        int length = c.length;
        for (int i10 = 0; i10 < length; i10++) {
            String[] strArr6 = c;
            if (strArr6[i10] == null) {
                strArr6[i10] = d[i10];
            }
        }
    }

    public final String a(boolean z, int i, int i2, int i3, int i4) {
        String str;
        String str2;
        String str3;
        String str4;
        String[] strArr = b;
        String i5 = i3 < strArr.length ? strArr[i3] : c.i("0x%02x", Integer.valueOf(i3));
        if (i4 == 0) {
            str = BuildConfig.FLAVOR;
        } else {
            if (!(i3 == 2 || i3 == 3)) {
                if (i3 == 4 || i3 == 6) {
                    str = i4 == 1 ? "ACK" : d[i4];
                } else if (!(i3 == 7 || i3 == 8)) {
                    String[] strArr2 = c;
                    if (i4 < strArr2.length) {
                        str2 = strArr2[i4];
                        if (str2 == null) {
                            i.e();
                            throw null;
                        }
                    } else {
                        str2 = d[i4];
                    }
                    if (i3 == 5 && (i4 & 4) != 0) {
                        str4 = "HEADERS";
                        str3 = "PUSH_PROMISE";
                    } else if (i3 != 0 || (i4 & 32) == 0) {
                        str = str2;
                    } else {
                        str4 = "PRIORITY";
                        str3 = "COMPRESSED";
                    }
                    str = g.w(str2, str4, str3, false, 4);
                }
            }
            str = d[i4];
        }
        return c.i("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), i5, str);
    }
}
