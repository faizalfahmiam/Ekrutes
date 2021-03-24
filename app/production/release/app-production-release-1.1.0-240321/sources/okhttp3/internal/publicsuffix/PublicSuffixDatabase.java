package okhttp3.internal.publicsuffix;

import a1.l0.c;
import a1.l0.k.g;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import p0.d0.g;
import p0.q;
import p0.v.l;
import p0.z.c.f;
import p0.z.c.i;

public final class PublicSuffixDatabase {
    public static final byte[] e = {(byte) 42};
    public static final List<String> f = o0.k.a.a.c2("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public static final a h = new a(null);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static final class a {
        public a(f fVar) {
        }

        public static final String a(a aVar, byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int i3;
            int i4;
            int length = bArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = (i5 + length) / 2;
                while (i6 > -1 && bArr[i6] != ((byte) 10)) {
                    i6--;
                }
                int i7 = i6 + 1;
                int i8 = 1;
                while (true) {
                    i2 = i7 + i8;
                    if (bArr[i2] == ((byte) 10)) {
                        break;
                    }
                    i8++;
                }
                int i9 = i2 - i7;
                int i10 = i;
                boolean z2 = false;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (z2) {
                        i3 = 46;
                        z = false;
                    } else {
                        byte b = bArr2[i10][i11];
                        byte[] bArr3 = c.a;
                        int i13 = b & 255;
                        z = z2;
                        i3 = i13;
                    }
                    byte b2 = bArr[i7 + i12];
                    byte[] bArr4 = c.a;
                    i4 = i3 - (b2 & 255);
                    if (i4 != 0) {
                        break;
                    }
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    } else if (bArr2[i10].length != i11) {
                        z2 = z;
                    } else if (i10 == bArr2.length - 1) {
                        break;
                    } else {
                        i10++;
                        z2 = true;
                        i11 = -1;
                    }
                }
                if (i4 >= 0) {
                    if (i4 <= 0) {
                        int i14 = i9 - i12;
                        int length2 = bArr2[i10].length - i11;
                        int length3 = bArr2.length;
                        for (int i15 = i10 + 1; i15 < length3; i15++) {
                            length2 += bArr2[i15].length;
                        }
                        if (length2 >= i14) {
                            if (length2 <= i14) {
                                Charset charset = StandardCharsets.UTF_8;
                                i.b(charset, "UTF_8");
                                return new String(bArr, i7, i9, charset);
                            }
                        }
                    }
                    i5 = i2 + 1;
                }
                length = i7 - 1;
            }
            return null;
        }
    }

    public final String a(String str) {
        String str2;
        String str3;
        String str4;
        List<String> list;
        int i;
        int i2;
        int i3;
        if (str != null) {
            String unicode = IDN.toUnicode(str);
            i.b(unicode, "unicodeDomain");
            List y = g.y(unicode, new char[]{'.'}, false, 0, 6);
            List<String> list2 = l.f;
            a aVar = h;
            if (!this.a.get() && this.a.compareAndSet(false, true)) {
                boolean z = false;
                while (true) {
                    b();
                    if (!z) {
                        break;
                    }
                    try {
                        Thread.currentThread().interrupt();
                        break;
                    } catch (InterruptedIOException unused) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        g.a aVar2 = a1.l0.k.g.c;
                        a1.l0.k.g.a.k("Failed to read public suffix list", 5, e2);
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
            } else {
                try {
                    this.b.await();
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
            }
            if (this.c != null) {
                int size = y.size();
                byte[][] bArr = new byte[size][];
                for (int i4 = 0; i4 < size; i4++) {
                    String str5 = (String) y.get(i4);
                    Charset charset = StandardCharsets.UTF_8;
                    i.b(charset, "UTF_8");
                    if (str5 != null) {
                        byte[] bytes = str5.getBytes(charset);
                        i.b(bytes, "(this as java.lang.String).getBytes(charset)");
                        bArr[i4] = bytes;
                    } else {
                        throw new q("null cannot be cast to non-null type java.lang.String");
                    }
                }
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        str2 = null;
                        break;
                    }
                    byte[] bArr2 = this.c;
                    if (bArr2 != null) {
                        str2 = a.a(aVar, bArr2, bArr, i5);
                        if (str2 != null) {
                            break;
                        }
                        i5++;
                    } else {
                        i.g("publicSuffixListBytes");
                        throw null;
                    }
                }
                if (size > 1) {
                    byte[][] bArr3 = (byte[][]) bArr.clone();
                    int length = bArr3.length - 1;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        bArr3[i6] = e;
                        byte[] bArr4 = this.c;
                        if (bArr4 != null) {
                            str3 = a.a(aVar, bArr4, bArr3, i6);
                            if (str3 != null) {
                                break;
                            }
                            i6++;
                        } else {
                            i.g("publicSuffixListBytes");
                            throw null;
                        }
                    }
                }
                str3 = null;
                if (str3 != null) {
                    int i7 = size - 1;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i7) {
                            break;
                        }
                        byte[] bArr5 = this.d;
                        if (bArr5 != null) {
                            str4 = a.a(aVar, bArr5, bArr, i8);
                            if (str4 != null) {
                                break;
                            }
                            i8++;
                        } else {
                            i.g("publicSuffixExceptionListBytes");
                            throw null;
                        }
                    }
                }
                str4 = null;
                if (str4 != null) {
                    list = p0.d0.g.y('!' + str4, new char[]{'.'}, false, 0, 6);
                } else if (str2 == null && str3 == null) {
                    list = f;
                } else {
                    List<String> y2 = str2 != null ? p0.d0.g.y(str2, new char[]{'.'}, false, 0, 6) : list2;
                    if (str3 != null) {
                        list2 = p0.d0.g.y(str3, new char[]{'.'}, false, 0, 6);
                    }
                    list = y2.size() > list2.size() ? y2 : list2;
                }
                if (y.size() == list.size()) {
                    i = 0;
                    if (list.get(0).charAt(0) != '!') {
                        return null;
                    }
                } else {
                    i = 0;
                }
                if (list.get(i).charAt(i) == '!') {
                    i3 = y.size();
                    i2 = list.size();
                } else {
                    i3 = y.size();
                    i2 = list.size() + 1;
                }
                return p0.c0.q.f(p0.c0.q.b(p0.v.f.d(p0.d0.g.y(str, new char[]{'.'}, false, 0, 6)), i3 - i2), ".", null, null, 0, null, null, 62);
            }
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        i.f("domain");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004b, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004c, code lost:
        o0.k.a.a.y(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004f, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r4 = this;
            java.lang.Class<okhttp3.internal.publicsuffix.PublicSuffixDatabase> r0 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.class
            java.lang.String r1 = "publicsuffixes.gz"
            java.io.InputStream r0 = r0.getResourceAsStream(r1)
            if (r0 == 0) goto L_0x0050
            b1.n r1 = new b1.n
            b1.z r0 = p0.a.a.a.u0.m.o1.c.l0(r0)
            r1.<init>(r0)
            b1.i r0 = p0.a.a.a.u0.m.o1.c.l(r1)
            int r1 = r0.readInt()     // Catch:{ all -> 0x0049 }
            long r1 = (long) r1     // Catch:{ all -> 0x0049 }
            byte[] r1 = r0.z(r1)     // Catch:{ all -> 0x0049 }
            int r2 = r0.readInt()     // Catch:{ all -> 0x0049 }
            long r2 = (long) r2     // Catch:{ all -> 0x0049 }
            byte[] r2 = r0.z(r2)     // Catch:{ all -> 0x0049 }
            r3 = 0
            o0.k.a.a.y(r0, r3)
            monitor-enter(r4)
            if (r1 == 0) goto L_0x0043
            r4.c = r1     // Catch:{ all -> 0x0041 }
            if (r2 == 0) goto L_0x003d
            r4.d = r2     // Catch:{ all -> 0x0041 }
            monitor-exit(r4)
            java.util.concurrent.CountDownLatch r0 = r4.b
            r0.countDown()
            return
        L_0x003d:
            p0.z.c.i.e()
            throw r3
        L_0x0041:
            r0 = move-exception
            goto L_0x0047
        L_0x0043:
            p0.z.c.i.e()
            throw r3
        L_0x0047:
            monitor-exit(r4)
            throw r0
        L_0x0049:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x004b }
        L_0x004b:
            r2 = move-exception
            o0.k.a.a.y(r0, r1)
            throw r2
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.b():void");
    }
}
