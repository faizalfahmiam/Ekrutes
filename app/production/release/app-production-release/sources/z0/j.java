package z0;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import n0.a.a.a.u0.m.o1.c;
import n0.z.c.f;
import n0.z.c.i;
import z0.b0.b;

public class j implements Serializable, Comparable<j> {
    public static final j i = new j(new byte[0]);
    public static final a j = new a(null);
    public transient int f;
    public transient String g;
    public final byte[] h;

    public static final class a {
        public a(f fVar) {
        }

        public static j d(a aVar, byte[] bArr, int i, int i2, int i3) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = bArr.length;
            }
            c.o((long) bArr.length, (long) i, (long) i2);
            return new j(n0.v.f.h(bArr, i, i2 + i));
        }

        public final j a(String str) {
            int i;
            int i2;
            if (str != null) {
                byte[] bArr = a.a;
                int length = str.length();
                while (length > 0 && ((r8 = str.charAt(length - 1)) == '=' || r8 == '\n' || r8 == '\r' || r8 == ' ' || r8 == '\t')) {
                    length = i2;
                }
                int i3 = (int) ((((long) length) * 6) / 8);
                byte[] bArr2 = new byte[i3];
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i4 >= length) {
                        int i8 = i5 % 4;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                bArr2[i7] = (byte) ((i6 << 12) >> 16);
                                i7++;
                            } else if (i8 == 3) {
                                int i9 = i6 << 6;
                                int i10 = i7 + 1;
                                bArr2[i7] = (byte) (i9 >> 16);
                                i7 = i10 + 1;
                                bArr2[i10] = (byte) (i9 >> 8);
                            }
                            if (i7 != i3) {
                                bArr2 = Arrays.copyOf(bArr2, i7);
                                i.b(bArr2, "java.util.Arrays.copyOf(this, newSize)");
                            }
                        }
                    } else {
                        char charAt = str.charAt(i4);
                        if ('A' <= charAt && 'Z' >= charAt) {
                            i = charAt - 'A';
                        } else if ('a' <= charAt && 'z' >= charAt) {
                            i = charAt - 'G';
                        } else if ('0' <= charAt && '9' >= charAt) {
                            i = charAt + 4;
                        } else if (charAt == '+' || charAt == '-') {
                            i = 62;
                        } else if (charAt == '/' || charAt == '_') {
                            i = 63;
                        } else {
                            if (!(charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
                                break;
                            }
                            i4++;
                        }
                        i6 = (i6 << 6) | i;
                        i5++;
                        if (i5 % 4 == 0) {
                            int i11 = i7 + 1;
                            bArr2[i7] = (byte) (i6 >> 16);
                            int i12 = i11 + 1;
                            bArr2[i11] = (byte) (i6 >> 8);
                            bArr2[i12] = (byte) i6;
                            i7 = i12 + 1;
                        }
                        i4++;
                    }
                }
                bArr2 = null;
                if (bArr2 != null) {
                    return new j(bArr2);
                }
                return null;
            }
            i.f("$this$decodeBase64");
            throw null;
        }

        public final j b(String str) {
            if (str.length() % 2 == 0) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    bArr[i] = (byte) (b.a(str.charAt(i2 + 1)) + (b.a(str.charAt(i2)) << 4));
                }
                return new j(bArr);
            }
            throw new IllegalArgumentException(m0.b.a.a.a.h("Unexpected hex string: ", str).toString());
        }

        public final j c(String str) {
            if (str != null) {
                j jVar = new j(c.j(str));
                jVar.g = str;
                return jVar;
            }
            i.f("$this$encodeUtf8");
            throw null;
        }
    }

    public j(byte[] bArr) {
        if (bArr != null) {
            this.h = bArr;
        } else {
            i.f("data");
            throw null;
        }
    }

    public static final j l(String str) {
        j jVar = new j(c.j(str));
        jVar.g = str;
        return jVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002f A[ORIG_RETURN, RETURN, SYNTHETIC] */
    @Override // java.lang.Comparable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int compareTo(z0.j r8) {
        /*
            r7 = this;
            z0.j r8 = (z0.j) r8
            if (r8 == 0) goto L_0x0031
            int r0 = r7.m()
            int r1 = r8.m()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0012:
            if (r4 >= r2) goto L_0x0028
            byte r5 = r7.t(r4)
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r6 = r8.t(r4)
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r5 != r6) goto L_0x0025
            int r4 = r4 + 1
            goto L_0x0012
        L_0x0025:
            if (r5 >= r6) goto L_0x002f
            goto L_0x002d
        L_0x0028:
            if (r0 != r1) goto L_0x002b
            goto L_0x0030
        L_0x002b:
            if (r0 >= r1) goto L_0x002f
        L_0x002d:
            r3 = -1
            goto L_0x0030
        L_0x002f:
            r3 = 1
        L_0x0030:
            return r3
        L_0x0031:
            java.lang.String r8 = "other"
            n0.z.c.i.f(r8)
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.j.compareTo(java.lang.Object):int");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            int m = jVar.m();
            byte[] bArr = this.h;
            if (m != bArr.length || !jVar.v(0, bArr, 0, bArr.length)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public String f() {
        byte[] bArr = this.h;
        byte[] bArr2 = a.a;
        byte[] bArr3 = a.a;
        if (bArr == null) {
            i.f("$this$encodeBase64");
            throw null;
        } else if (bArr3 != null) {
            byte[] bArr4 = new byte[(((bArr.length + 2) / 3) * 4)];
            int length = bArr.length - (bArr.length % 3);
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                int i4 = i2 + 1;
                byte b = bArr[i2];
                int i5 = i4 + 1;
                byte b2 = bArr[i4];
                int i6 = i5 + 1;
                byte b3 = bArr[i5];
                int i7 = i3 + 1;
                bArr4[i3] = bArr3[(b & 255) >> 2];
                int i8 = i7 + 1;
                bArr4[i7] = bArr3[((b & 3) << 4) | ((b2 & 255) >> 4)];
                int i9 = i8 + 1;
                bArr4[i8] = bArr3[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
                i3 = i9 + 1;
                bArr4[i9] = bArr3[b3 & 63];
                i2 = i6;
            }
            int length2 = bArr.length - length;
            if (length2 == 1) {
                byte b4 = bArr[i2];
                int i10 = i3 + 1;
                bArr4[i3] = bArr3[(b4 & 255) >> 2];
                int i11 = i10 + 1;
                bArr4[i10] = bArr3[(b4 & 3) << 4];
                byte b5 = (byte) 61;
                bArr4[i11] = b5;
                bArr4[i11 + 1] = b5;
            } else if (length2 == 2) {
                int i12 = i2 + 1;
                byte b6 = bArr[i2];
                byte b7 = bArr[i12];
                int i13 = i3 + 1;
                bArr4[i3] = bArr3[(b6 & 255) >> 2];
                int i14 = i13 + 1;
                bArr4[i13] = bArr3[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
                bArr4[i14] = bArr3[(b7 & 15) << 2];
                bArr4[i14 + 1] = (byte) 61;
            }
            return new String(bArr4, n0.d0.a.a);
        } else {
            i.f("map");
            throw null;
        }
    }

    public int hashCode() {
        int i2 = this.f;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = Arrays.hashCode(this.h);
        this.f = hashCode;
        return hashCode;
    }

    public j j(String str) {
        byte[] digest = MessageDigest.getInstance(str).digest(this.h);
        i.b(digest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new j(digest);
    }

    public int m() {
        return this.h.length;
    }

    public String n() {
        byte[] bArr = this.h;
        char[] cArr = new char[(bArr.length * 2)];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = b.a;
            cArr[i2] = cArr2[(b >> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public byte[] p() {
        return this.h;
    }

    public byte t(int i2) {
        return this.h[i2];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0120, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x015e, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0171, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0182, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0191, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x01a7, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x01af, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x01b6, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x01eb, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x01ee, code lost:
        r5 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0089, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x009a, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00a5, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x00e3, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x00f6, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0105, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0117, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
        // Method dump skipped, instructions count: 688
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.j.toString():java.lang.String");
    }

    public boolean u(int i2, j jVar, int i3, int i4) {
        return jVar.v(i3, this.h, i2, i4);
    }

    public boolean v(int i2, byte[] bArr, int i3, int i4) {
        if (bArr != null) {
            if (i2 >= 0) {
                byte[] bArr2 = this.h;
                return i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && c.h(bArr2, i2, bArr, i3, i4);
            }
        }
        i.f("other");
        throw null;
    }

    public final boolean w(j jVar) {
        if (jVar != null) {
            return u(0, jVar, 0, jVar.m());
        }
        i.f("prefix");
        throw null;
    }

    public j x() {
        byte b;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.h;
            if (i2 >= bArr.length) {
                return this;
            }
            byte b2 = bArr[i2];
            byte b3 = (byte) 65;
            if (b2 < b3 || b2 > (b = (byte) 90)) {
                i2++;
            } else {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                i.b(copyOf, "java.util.Arrays.copyOf(this, size)");
                copyOf[i2] = (byte) (b2 + 32);
                for (int i3 = i2 + 1; i3 < copyOf.length; i3++) {
                    byte b4 = copyOf[i3];
                    if (b4 >= b3 && b4 <= b) {
                        copyOf[i3] = (byte) (b4 + 32);
                    }
                }
                return new j(copyOf);
            }
        }
    }

    public String y() {
        String str = this.g;
        if (str != null) {
            return str;
        }
        byte[] p = p();
        if (p != null) {
            String str2 = new String(p, n0.d0.a.a);
            this.g = str2;
            return str2;
        }
        i.f("$this$toUtf8String");
        throw null;
    }

    public void z(f fVar, int i2, int i3) {
        fVar.k0(this.h, i2, i3);
    }
}
