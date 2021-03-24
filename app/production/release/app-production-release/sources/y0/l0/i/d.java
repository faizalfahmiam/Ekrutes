package y0.l0.i;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.m.o1.c;
import n0.v.f;
import y0.l0.i.q;
import z0.i;
import z0.j;
import z0.z;

public final class d {
    public static final c[] a;
    public static final Map<j, Integer> b;
    public static final d c = new d();

    public static final class a {
        public final List<c> a;
        public final i b;
        public c[] c;
        public int d;
        public int e;
        public int f;
        public int g;

        public a(z zVar, int i, int i2, int i3) {
            this.g = (i3 & 4) == 0 ? i2 : i;
            this.a = new ArrayList();
            this.b = c.l(zVar);
            this.c = new c[8];
            this.d = 7;
        }

        public final void a() {
            f.l(this.c, null, 0, 0, 6);
            this.d = this.c.length - 1;
            this.e = 0;
            this.f = 0;
        }

        public final int b(int i) {
            return this.d + 1 + i;
        }

        public final int c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    i2 = this.d;
                    if (length < i2 || i <= 0) {
                        c[] cVarArr = this.c;
                        System.arraycopy(cVarArr, i2 + 1, cVarArr, i2 + 1 + i3, this.e);
                        this.d += i3;
                    } else {
                        c cVar = this.c[length];
                        if (cVar != null) {
                            int i4 = cVar.a;
                            i -= i4;
                            this.f -= i4;
                            this.e--;
                            i3++;
                        } else {
                            n0.z.c.i.e();
                            throw null;
                        }
                    }
                }
                c[] cVarArr2 = this.c;
                System.arraycopy(cVarArr2, i2 + 1, cVarArr2, i2 + 1 + i3, this.e);
                this.d += i3;
            }
            return i3;
        }

        /* JADX WARNING: Removed duplicated region for block: B:6:0x0010  */
        /* JADX WARNING: Removed duplicated region for block: B:7:0x0017  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final z0.j d(int r4) {
            /*
                r3 = this;
                if (r4 < 0) goto L_0x000d
                y0.l0.i.d r0 = y0.l0.i.d.c
                y0.l0.i.c[] r0 = y0.l0.i.d.a
                int r0 = r0.length
                int r0 = r0 + -1
                if (r4 > r0) goto L_0x000d
                r0 = 1
                goto L_0x000e
            L_0x000d:
                r0 = 0
            L_0x000e:
                if (r0 == 0) goto L_0x0017
                y0.l0.i.d r0 = y0.l0.i.d.c
                y0.l0.i.c[] r0 = y0.l0.i.d.a
                r4 = r0[r4]
                goto L_0x002d
            L_0x0017:
                y0.l0.i.d r0 = y0.l0.i.d.c
                y0.l0.i.c[] r0 = y0.l0.i.d.a
                int r0 = r0.length
                int r0 = r4 - r0
                int r0 = r3.b(r0)
                if (r0 < 0) goto L_0x0035
                y0.l0.i.c[] r1 = r3.c
                int r2 = r1.length
                if (r0 >= r2) goto L_0x0035
                r4 = r1[r0]
                if (r4 == 0) goto L_0x0030
            L_0x002d:
                z0.j r4 = r4.b
                return r4
            L_0x0030:
                n0.z.c.i.e()
                r4 = 0
                throw r4
            L_0x0035:
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r1 = "Header index too large "
                java.lang.StringBuilder r1 = m0.b.a.a.a.s(r1)
                int r4 = r4 + 1
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: y0.l0.i.d.a.d(int):z0.j");
        }

        public final void e(int i, c cVar) {
            this.a.add(cVar);
            int i2 = cVar.a;
            if (i != -1) {
                c cVar2 = this.c[this.d + 1 + i];
                if (cVar2 != null) {
                    i2 -= cVar2.a;
                } else {
                    n0.z.c.i.e();
                    throw null;
                }
            }
            int i3 = this.g;
            if (i2 > i3) {
                a();
                return;
            }
            int c2 = c((this.f + i2) - i3);
            if (i == -1) {
                int i4 = this.e + 1;
                c[] cVarArr = this.c;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[(cVarArr.length * 2)];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.d = this.c.length - 1;
                    this.c = cVarArr2;
                }
                int i5 = this.d;
                this.d = i5 - 1;
                this.c[i5] = cVar;
                this.e++;
            } else {
                this.c[this.d + 1 + i + c2 + i] = cVar;
            }
            this.f += i2;
        }

        public final j f() {
            byte readByte = this.b.readByte();
            byte[] bArr = y0.l0.c.a;
            int i = readByte & 255;
            int i2 = 0;
            boolean z = (i & 128) == 128;
            long g2 = (long) g(i, 127);
            if (!z) {
                return this.b.p(g2);
            }
            z0.f fVar = new z0.f();
            q qVar = q.d;
            i iVar = this.b;
            q.a aVar = q.c;
            if (iVar != null) {
                q.a aVar2 = aVar;
                int i3 = 0;
                for (long j = 0; j < g2; j++) {
                    byte readByte2 = iVar.readByte();
                    byte[] bArr2 = y0.l0.c.a;
                    i2 = (i2 << 8) | (readByte2 & 255);
                    i3 += 8;
                    while (i3 >= 8) {
                        int i4 = i3 - 8;
                        int i5 = (i2 >>> i4) & 255;
                        q.a[] aVarArr = aVar2.a;
                        if (aVarArr != null) {
                            aVar2 = aVarArr[i5];
                            if (aVar2 == null) {
                                n0.z.c.i.e();
                                throw null;
                            } else if (aVar2.a == null) {
                                fVar.l0(aVar2.b);
                                i3 -= aVar2.c;
                                aVar2 = aVar;
                            } else {
                                i3 = i4;
                            }
                        } else {
                            n0.z.c.i.e();
                            throw null;
                        }
                    }
                }
                while (i3 > 0) {
                    int i6 = (i2 << (8 - i3)) & 255;
                    q.a[] aVarArr2 = aVar2.a;
                    if (aVarArr2 != null) {
                        q.a aVar3 = aVarArr2[i6];
                        if (aVar3 != null) {
                            if (aVar3.a != null || aVar3.c > i3) {
                                break;
                            }
                            fVar.l0(aVar3.b);
                            i3 -= aVar3.c;
                            aVar2 = aVar;
                        } else {
                            n0.z.c.i.e();
                            throw null;
                        }
                    } else {
                        n0.z.c.i.e();
                        throw null;
                    }
                }
                return fVar.b0();
            }
            n0.z.c.i.f("source");
            throw null;
        }

        public final int g(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte readByte = this.b.readByte();
                byte[] bArr = y0.l0.c.a;
                int i5 = readByte & 255;
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }
    }

    public static final class b {
        public int a;
        public boolean b;
        public int c;
        public c[] d;
        public int e;
        public int f;
        public int g;
        public int h;
        public final boolean i;
        public final z0.f j;

        public b(int i2, boolean z, z0.f fVar, int i3) {
            i2 = (i3 & 1) != 0 ? 4096 : i2;
            z = (i3 & 2) != 0 ? true : z;
            this.h = i2;
            this.i = z;
            this.j = fVar;
            this.a = Integer.MAX_VALUE;
            this.c = i2;
            this.d = new c[8];
            this.e = 7;
        }

        public final void a() {
            f.l(this.d, null, 0, 0, 6);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
        }

        public final int b(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.d.length;
                while (true) {
                    length--;
                    i3 = this.e;
                    if (length < i3 || i2 <= 0) {
                        c[] cVarArr = this.d;
                        System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i4, this.f);
                        c[] cVarArr2 = this.d;
                        int i5 = this.e;
                        Arrays.fill(cVarArr2, i5 + 1, i5 + 1 + i4, (Object) null);
                        this.e += i4;
                    } else {
                        c[] cVarArr3 = this.d;
                        c cVar = cVarArr3[length];
                        if (cVar != null) {
                            i2 -= cVar.a;
                            int i6 = this.g;
                            c cVar2 = cVarArr3[length];
                            if (cVar2 != null) {
                                this.g = i6 - cVar2.a;
                                this.f--;
                                i4++;
                            } else {
                                n0.z.c.i.e();
                                throw null;
                            }
                        } else {
                            n0.z.c.i.e();
                            throw null;
                        }
                    }
                }
                c[] cVarArr4 = this.d;
                System.arraycopy(cVarArr4, i3 + 1, cVarArr4, i3 + 1 + i4, this.f);
                c[] cVarArr22 = this.d;
                int i52 = this.e;
                Arrays.fill(cVarArr22, i52 + 1, i52 + 1 + i4, (Object) null);
                this.e += i4;
            }
            return i4;
        }

        public final void c(c cVar) {
            int i2 = cVar.a;
            int i3 = this.c;
            if (i2 > i3) {
                a();
                return;
            }
            b((this.g + i2) - i3);
            int i4 = this.f + 1;
            c[] cVarArr = this.d;
            if (i4 > cVarArr.length) {
                c[] cVarArr2 = new c[(cVarArr.length * 2)];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.e = this.d.length - 1;
                this.d = cVarArr2;
            }
            int i5 = this.e;
            this.e = i5 - 1;
            this.d[i5] = cVar;
            this.f++;
            this.g += i2;
        }

        public final void d(j jVar) {
            int i2;
            if (jVar != null) {
                int i3 = 0;
                if (this.i) {
                    q qVar = q.d;
                    int m = jVar.m();
                    long j2 = 0;
                    for (int i4 = 0; i4 < m; i4++) {
                        byte t = jVar.t(i4);
                        byte[] bArr = y0.l0.c.a;
                        j2 += (long) q.b[t & 255];
                    }
                    if (((int) ((j2 + ((long) 7)) >> 3)) < jVar.m()) {
                        z0.f fVar = new z0.f();
                        q qVar2 = q.d;
                        int m2 = jVar.m();
                        long j3 = 0;
                        byte b2 = 0;
                        while (i3 < m2) {
                            byte t2 = jVar.t(i3);
                            byte[] bArr2 = y0.l0.c.a;
                            int i5 = t2 & 255;
                            int i6 = q.a[i5];
                            byte b3 = q.b[i5];
                            j3 = (j3 << b3) | ((long) i6);
                            int i7 = b2 + b3;
                            while (i7 >= 8) {
                                i7 = (i7 == 1 ? 1 : 0) - 8;
                                fVar.y((int) (j3 >> i7));
                            }
                            i3++;
                            b2 = i7;
                        }
                        if (b2 > 0) {
                            fVar.y((int) ((255 >>> (b2 == 1 ? 1 : 0)) | (j3 << (8 - b2))));
                        }
                        jVar = fVar.b0();
                        i2 = jVar.m();
                        i3 = 128;
                        f(i2, 127, i3);
                        this.j.i0(jVar);
                        return;
                    }
                }
                i2 = jVar.m();
                f(i2, 127, i3);
                this.j.i0(jVar);
                return;
            }
            n0.z.c.i.f("data");
            throw null;
        }

        public final void e(List<c> list) {
            int i2;
            int i3;
            if (this.b) {
                int i4 = this.a;
                if (i4 < this.c) {
                    f(i4, 31, 32);
                }
                this.b = false;
                this.a = Integer.MAX_VALUE;
                f(this.c, 31, 32);
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                c cVar = list.get(i5);
                j x = cVar.b.x();
                j jVar = cVar.c;
                d dVar = d.c;
                Integer num = d.b.get(x);
                if (num != null) {
                    i3 = num.intValue() + 1;
                    if (2 <= i3 && 7 >= i3) {
                        c[] cVarArr = d.a;
                        if (n0.z.c.i.a(cVarArr[i3 - 1].c, jVar)) {
                            i2 = i3;
                        } else if (n0.z.c.i.a(cVarArr[i3].c, jVar)) {
                            i2 = i3;
                            i3++;
                        }
                    }
                    i2 = i3;
                    i3 = -1;
                } else {
                    i3 = -1;
                    i2 = -1;
                }
                if (i3 == -1) {
                    int i6 = this.e + 1;
                    int length = this.d.length;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        c cVar2 = this.d[i6];
                        if (cVar2 != null) {
                            if (n0.z.c.i.a(cVar2.b, x)) {
                                c cVar3 = this.d[i6];
                                if (cVar3 == null) {
                                    n0.z.c.i.e();
                                    throw null;
                                } else if (n0.z.c.i.a(cVar3.c, jVar)) {
                                    int i7 = i6 - this.e;
                                    d dVar2 = d.c;
                                    i3 = d.a.length + i7;
                                    break;
                                } else if (i2 == -1) {
                                    d dVar3 = d.c;
                                    i2 = (i6 - this.e) + d.a.length;
                                }
                            }
                            i6++;
                        } else {
                            n0.z.c.i.e();
                            throw null;
                        }
                    }
                }
                if (i3 != -1) {
                    f(i3, 127, 128);
                } else {
                    if (i2 == -1) {
                        this.j.l0(64);
                        d(x);
                    } else if (!x.w(c.d) || !(!n0.z.c.i.a(c.i, x))) {
                        f(i2, 63, 64);
                    } else {
                        f(i2, 15, 0);
                        d(jVar);
                    }
                    d(jVar);
                    c(cVar);
                }
            }
        }

        public final void f(int i2, int i3, int i4) {
            int i5;
            z0.f fVar;
            if (i2 < i3) {
                fVar = this.j;
                i5 = i2 | i4;
            } else {
                this.j.l0(i4 | i3);
                i5 = i2 - i3;
                while (i5 >= 128) {
                    this.j.l0(128 | (i5 & 127));
                    i5 >>>= 7;
                }
                fVar = this.j;
            }
            fVar.l0(i5);
        }
    }

    static {
        c cVar = new c(c.i, BuildConfig.FLAVOR);
        j jVar = c.f;
        j jVar2 = c.g;
        j jVar3 = c.h;
        j jVar4 = c.e;
        c[] cVarArr = {cVar, new c(jVar, "GET"), new c(jVar, "POST"), new c(jVar2, "/"), new c(jVar2, "/index.html"), new c(jVar3, "http"), new c(jVar3, "https"), new c(jVar4, "200"), new c(jVar4, "204"), new c(jVar4, "206"), new c(jVar4, "304"), new c(jVar4, "400"), new c(jVar4, "404"), new c(jVar4, "500"), new c("accept-charset", BuildConfig.FLAVOR), new c("accept-encoding", "gzip, deflate"), new c("accept-language", BuildConfig.FLAVOR), new c("accept-ranges", BuildConfig.FLAVOR), new c("accept", BuildConfig.FLAVOR), new c("access-control-allow-origin", BuildConfig.FLAVOR), new c("age", BuildConfig.FLAVOR), new c("allow", BuildConfig.FLAVOR), new c("authorization", BuildConfig.FLAVOR), new c("cache-control", BuildConfig.FLAVOR), new c("content-disposition", BuildConfig.FLAVOR), new c("content-encoding", BuildConfig.FLAVOR), new c("content-language", BuildConfig.FLAVOR), new c("content-length", BuildConfig.FLAVOR), new c("content-location", BuildConfig.FLAVOR), new c("content-range", BuildConfig.FLAVOR), new c("content-type", BuildConfig.FLAVOR), new c("cookie", BuildConfig.FLAVOR), new c("date", BuildConfig.FLAVOR), new c("etag", BuildConfig.FLAVOR), new c("expect", BuildConfig.FLAVOR), new c("expires", BuildConfig.FLAVOR), new c("from", BuildConfig.FLAVOR), new c("host", BuildConfig.FLAVOR), new c("if-match", BuildConfig.FLAVOR), new c("if-modified-since", BuildConfig.FLAVOR), new c("if-none-match", BuildConfig.FLAVOR), new c("if-range", BuildConfig.FLAVOR), new c("if-unmodified-since", BuildConfig.FLAVOR), new c("last-modified", BuildConfig.FLAVOR), new c("link", BuildConfig.FLAVOR), new c("location", BuildConfig.FLAVOR), new c("max-forwards", BuildConfig.FLAVOR), new c("proxy-authenticate", BuildConfig.FLAVOR), new c("proxy-authorization", BuildConfig.FLAVOR), new c("range", BuildConfig.FLAVOR), new c("referer", BuildConfig.FLAVOR), new c("refresh", BuildConfig.FLAVOR), new c("retry-after", BuildConfig.FLAVOR), new c("server", BuildConfig.FLAVOR), new c("set-cookie", BuildConfig.FLAVOR), new c("strict-transport-security", BuildConfig.FLAVOR), new c("transfer-encoding", BuildConfig.FLAVOR), new c("user-agent", BuildConfig.FLAVOR), new c("vary", BuildConfig.FLAVOR), new c("via", BuildConfig.FLAVOR), new c("www-authenticate", BuildConfig.FLAVOR)};
        a = cVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        int length = cVarArr.length;
        for (int i = 0; i < length; i++) {
            c[] cVarArr2 = a;
            if (!linkedHashMap.containsKey(cVarArr2[i].b)) {
                linkedHashMap.put(cVarArr2[i].b, Integer.valueOf(i));
            }
        }
        Map<j, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        n0.z.c.i.b(unmodifiableMap, "Collections.unmodifiableMap(result)");
        b = unmodifiableMap;
    }

    public final j a(j jVar) {
        if (jVar != null) {
            int m = jVar.m();
            for (int i = 0; i < m; i++) {
                byte b2 = (byte) 65;
                byte b3 = (byte) 90;
                byte t = jVar.t(i);
                if (b2 <= t && b3 >= t) {
                    StringBuilder s = m0.b.a.a.a.s("PROTOCOL_ERROR response malformed: mixed case name: ");
                    s.append(jVar.y());
                    throw new IOException(s.toString());
                }
            }
            return jVar;
        }
        n0.z.c.i.f("name");
        throw null;
    }
}
