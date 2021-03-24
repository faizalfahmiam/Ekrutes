package o0.h.d.x.b;

import java.io.UnsupportedEncodingException;
import o0.h.d.f;
import o0.h.d.s.c;

public final class d {
    public static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static void a(c cVar, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (cVar.a() >= 11) {
                int b = cVar.b(11);
                sb.append(f(b / 45));
                sb.append(f(b % 45));
                i -= 2;
            } else {
                throw f.a();
            }
        }
        if (i == 1) {
            if (cVar.a() >= 6) {
                sb.append(f(cVar.b(6)));
            } else {
                throw f.a();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, 29);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:116:0x013f, code lost:
        if (r1 == 2) goto L_0x014d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0143, code lost:
        if ((r17 * 10) >= r23) goto L_0x014d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(o0.h.d.s.c r21, java.lang.StringBuilder r22, int r23, o0.h.d.s.d r24, java.util.Collection<byte[]> r25, java.util.Map<o0.h.d.e, ?> r26) {
        /*
        // Method dump skipped, instructions count: 378
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.x.b.d.b(o0.h.d.s.c, java.lang.StringBuilder, int, o0.h.d.s.d, java.util.Collection, java.util.Map):void");
    }

    public static void c(c cVar, StringBuilder sb, int i) {
        if (i * 13 <= cVar.a()) {
            byte[] bArr = new byte[(i * 2)];
            int i2 = 0;
            while (i > 0) {
                int b = cVar.b(13);
                int i3 = (b % 96) | ((b / 96) << 8);
                int i4 = i3 + (i3 < 959 ? 41377 : 42657);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "GB2312"));
            } catch (UnsupportedEncodingException unused) {
                throw f.a();
            }
        } else {
            throw f.a();
        }
    }

    public static void d(c cVar, StringBuilder sb, int i) {
        if (i * 13 <= cVar.a()) {
            byte[] bArr = new byte[(i * 2)];
            int i2 = 0;
            while (i > 0) {
                int b = cVar.b(13);
                int i3 = (b % 192) | ((b / 192) << 8);
                int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "SJIS"));
            } catch (UnsupportedEncodingException unused) {
                throw f.a();
            }
        } else {
            throw f.a();
        }
    }

    public static void e(c cVar, StringBuilder sb, int i) {
        while (i >= 3) {
            if (cVar.a() >= 10) {
                int b = cVar.b(10);
                if (b < 1000) {
                    sb.append(f(b / 100));
                    sb.append(f((b / 10) % 10));
                    sb.append(f(b % 10));
                    i -= 3;
                } else {
                    throw f.a();
                }
            } else {
                throw f.a();
            }
        }
        if (i == 2) {
            if (cVar.a() >= 7) {
                int b2 = cVar.b(7);
                if (b2 < 100) {
                    sb.append(f(b2 / 10));
                    sb.append(f(b2 % 10));
                    return;
                }
                throw f.a();
            }
            throw f.a();
        } else if (i != 1) {
        } else {
            if (cVar.a() >= 4) {
                int b3 = cVar.b(4);
                if (b3 < 10) {
                    sb.append(f(b3));
                    return;
                }
                throw f.a();
            }
            throw f.a();
        }
    }

    public static char f(int i) {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw f.a();
    }
}
