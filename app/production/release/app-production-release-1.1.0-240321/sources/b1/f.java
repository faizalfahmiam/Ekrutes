package b1;

import androidx.recyclerview.widget.RecyclerView;
import b1.b0.b;
import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;
import p0.a.a.a.u0.m.o1.c;
import p0.z.c.i;

public final class f implements i, h, Cloneable, ByteChannel {
    public u f;
    public long g;

    @Override // b1.h
    public /* bridge */ /* synthetic */ h C(byte[] bArr) {
        j0(bArr);
        return this;
    }

    @Override // b1.h
    public /* bridge */ /* synthetic */ h E(j jVar) {
        i0(jVar);
        return this;
    }

    @Override // b1.h
    public h F() {
        return this;
    }

    @Override // b1.z
    public long H(f fVar, long j) {
        if (fVar != null) {
            if (j >= 0) {
                long j2 = this.g;
                if (j2 == 0) {
                    return -1;
                }
                if (j > j2) {
                    j = j2;
                }
                fVar.k(this, j);
                return j;
            }
            throw new IllegalArgumentException(o0.b.a.a.a.e("byteCount < 0: ", j).toString());
        }
        i.f("sink");
        throw null;
    }

    @Override // b1.i
    public String I(long j) {
        if (j >= 0) {
            long j2 = RecyclerView.FOREVER_NS;
            if (j != RecyclerView.FOREVER_NS) {
                j2 = j + 1;
            }
            byte b = (byte) 10;
            long Y = Y(b, 0, j2);
            if (Y != -1) {
                return b1.b0.a.a(this, Y);
            }
            if (j2 < this.g && X(j2 - 1) == ((byte) 13) && X(j2) == b) {
                return b1.b0.a.a(this, j2);
            }
            f fVar = new f();
            W(fVar, 0, Math.min((long) 32, this.g));
            throw new EOFException("\\n not found: limit=" + Math.min(this.g, j) + " content=" + fVar.b0().n() + (char) 8230);
        }
        throw new IllegalArgumentException(o0.b.a.a.a.e("limit < 0: ", j).toString());
    }

    @Override // b1.i
    public long J(x xVar) {
        long j = this.g;
        if (j > 0) {
            xVar.k(this, j);
        }
        return j;
    }

    @Override // b1.i
    public void M(long j) {
        if (this.g < j) {
            throw new EOFException();
        }
    }

    @Override // b1.h
    public /* bridge */ /* synthetic */ h O(String str) {
        q0(str);
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008c, code lost:
        if (r8 != r9) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008e, code lost:
        r15.f = r6.a();
        b1.v.c.a(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009a, code lost:
        r6.b = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009c, code lost:
        if (r1 != false) goto L_0x00a2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0075 A[SYNTHETIC] */
    @Override // b1.i
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long Q() {
        /*
        // Method dump skipped, instructions count: 180
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.f.Q():long");
    }

    @Override // b1.i
    public String R(Charset charset) {
        return e0(this.g, charset);
    }

    @Override // b1.i
    public InputStream S() {
        return new a(this);
    }

    @Override // b1.i
    public int T(q qVar) {
        if (qVar != null) {
            int b = b1.b0.a.b(this, qVar, false);
            if (b == -1) {
                return -1;
            }
            b((long) qVar.f[b].m());
            return b;
        }
        i.f("options");
        throw null;
    }

    /* renamed from: U */
    public f clone() {
        f fVar = new f();
        if (this.g != 0) {
            u uVar = this.f;
            if (uVar != null) {
                u c = uVar.c();
                fVar.f = c;
                c.g = c;
                c.f = c;
                for (u uVar2 = uVar.f; uVar2 != uVar; uVar2 = uVar2.f) {
                    u uVar3 = c.g;
                    if (uVar3 == null) {
                        i.e();
                        throw null;
                    } else if (uVar2 != null) {
                        uVar3.b(uVar2.c());
                    } else {
                        i.e();
                        throw null;
                    }
                }
                fVar.g = this.g;
            } else {
                i.e();
                throw null;
            }
        }
        return fVar;
    }

    public final long V() {
        long j = this.g;
        if (j == 0) {
            return 0;
        }
        u uVar = this.f;
        if (uVar != null) {
            u uVar2 = uVar.g;
            if (uVar2 != null) {
                int i = uVar2.c;
                if (i < 8192 && uVar2.e) {
                    j -= (long) (i - uVar2.b);
                }
                return j;
            }
            i.e();
            throw null;
        }
        i.e();
        throw null;
    }

    public final f W(f fVar, long j, long j2) {
        if (fVar != null) {
            c.o(this.g, j, j2);
            if (j2 != 0) {
                fVar.g += j2;
                u uVar = this.f;
                while (uVar != null) {
                    int i = uVar.c;
                    int i2 = uVar.b;
                    if (j >= ((long) (i - i2))) {
                        j -= (long) (i - i2);
                        uVar = uVar.f;
                    } else {
                        while (j2 > 0) {
                            if (uVar != null) {
                                u c = uVar.c();
                                int i3 = c.b + ((int) j);
                                c.b = i3;
                                c.c = Math.min(i3 + ((int) j2), c.c);
                                u uVar2 = fVar.f;
                                if (uVar2 == null) {
                                    c.g = c;
                                    c.f = c;
                                    fVar.f = c;
                                } else if (uVar2 != null) {
                                    u uVar3 = uVar2.g;
                                    if (uVar3 != null) {
                                        uVar3.b(c);
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                } else {
                                    i.e();
                                    throw null;
                                }
                                j2 -= (long) (c.c - c.b);
                                uVar = uVar.f;
                                j = 0;
                            } else {
                                i.e();
                                throw null;
                            }
                        }
                    }
                }
                i.e();
                throw null;
            }
            return this;
        }
        i.f("out");
        throw null;
    }

    public final byte X(long j) {
        c.o(this.g, j, 1);
        u uVar = this.f;
        if (uVar != null) {
            long j2 = this.g;
            if (j2 - j < j) {
                while (j2 > j) {
                    uVar = uVar.g;
                    if (uVar != null) {
                        j2 -= (long) (uVar.c - uVar.b);
                    } else {
                        i.e();
                        throw null;
                    }
                }
                return uVar.a[(int) ((((long) uVar.b) + j) - j2)];
            }
            long j3 = 0;
            while (true) {
                int i = uVar.c;
                int i2 = uVar.b;
                long j4 = ((long) (i - i2)) + j3;
                if (j4 > j) {
                    return uVar.a[(int) ((((long) i2) + j) - j3)];
                }
                uVar = uVar.f;
                if (uVar != null) {
                    j3 = j4;
                } else {
                    i.e();
                    throw null;
                }
            }
        } else {
            i.e();
            throw null;
        }
    }

    public long Y(byte b, long j, long j2) {
        u uVar;
        long j3 = 0;
        if (0 <= j && j2 >= j) {
            long j4 = this.g;
            if (j2 > j4) {
                j2 = j4;
            }
            if (!(j == j2 || (uVar = this.f) == null)) {
                if (j4 - j < j) {
                    while (j4 > j) {
                        uVar = uVar.g;
                        if (uVar != null) {
                            j4 -= (long) (uVar.c - uVar.b);
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                    while (j4 < j2) {
                        byte[] bArr = uVar.a;
                        int min = (int) Math.min((long) uVar.c, (((long) uVar.b) + j2) - j4);
                        for (int i = (int) ((((long) uVar.b) + j) - j4); i < min; i++) {
                            if (bArr[i] == b) {
                                return ((long) (i - uVar.b)) + j4;
                            }
                        }
                        j4 += (long) (uVar.c - uVar.b);
                        uVar = uVar.f;
                        if (uVar != null) {
                            j = j4;
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                } else {
                    while (true) {
                        long j5 = ((long) (uVar.c - uVar.b)) + j3;
                        if (j5 > j) {
                            while (j3 < j2) {
                                byte[] bArr2 = uVar.a;
                                int min2 = (int) Math.min((long) uVar.c, (((long) uVar.b) + j2) - j3);
                                for (int i2 = (int) ((((long) uVar.b) + j) - j3); i2 < min2; i2++) {
                                    if (bArr2[i2] == b) {
                                        return ((long) (i2 - uVar.b)) + j3;
                                    }
                                }
                                j3 += (long) (uVar.c - uVar.b);
                                uVar = uVar.f;
                                if (uVar != null) {
                                    j = j3;
                                } else {
                                    i.e();
                                    throw null;
                                }
                            }
                        } else {
                            uVar = uVar.f;
                            if (uVar != null) {
                                j3 = j5;
                            } else {
                                i.e();
                                throw null;
                            }
                        }
                    }
                }
            }
            return -1;
        }
        StringBuilder s = o0.b.a.a.a.s("size=");
        s.append(this.g);
        s.append(" fromIndex=");
        s.append(j);
        s.append(" toIndex=");
        s.append(j2);
        throw new IllegalArgumentException(s.toString().toString());
    }

    public int Z(byte[] bArr, int i, int i2) {
        c.o((long) bArr.length, (long) i, (long) i2);
        u uVar = this.f;
        if (uVar == null) {
            return -1;
        }
        int min = Math.min(i2, uVar.c - uVar.b);
        byte[] bArr2 = uVar.a;
        int i3 = uVar.b;
        p0.v.f.f(bArr2, bArr, i, i3, i3 + min);
        int i4 = uVar.b + min;
        uVar.b = i4;
        this.g -= (long) min;
        if (i4 != uVar.c) {
            return min;
        }
        this.f = uVar.a();
        v.c.a(uVar);
        return min;
    }

    public byte[] a0() {
        return z(this.g);
    }

    @Override // b1.i
    public void b(long j) {
        while (j > 0) {
            u uVar = this.f;
            if (uVar != null) {
                int min = (int) Math.min(j, (long) (uVar.c - uVar.b));
                long j2 = (long) min;
                this.g -= j2;
                j -= j2;
                int i = uVar.b + min;
                uVar.b = i;
                if (i == uVar.c) {
                    this.f = uVar.a();
                    v.c.a(uVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public j b0() {
        return new j(a0());
    }

    @Override // b1.h, b1.i
    public f c() {
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004b, code lost:
        if (r6 != false) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004d, code lost:
        r1.readByte();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0050, code lost:
        r3 = o0.b.a.a.a.s("Number too large: ");
        r3.append(r1.f0());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0066, code lost:
        throw new java.lang.NumberFormatException(r3.toString());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long c0() {
        /*
        // Method dump skipped, instructions count: 190
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.f.c0():long");
    }

    @Override // java.lang.AutoCloseable, b1.x, b1.z, java.io.Closeable, java.nio.channels.Channel
    public void close() {
    }

    @Override // b1.x, b1.z
    public a0 d() {
        return a0.d;
    }

    public short d0() {
        int readShort = readShort() & 65535;
        return (short) (((readShort & 255) << 8) | ((65280 & readShort) >>> 8));
    }

    @Override // b1.h
    public /* bridge */ /* synthetic */ h e(byte[] bArr, int i, int i2) {
        k0(bArr, i, i2);
        return this;
    }

    public String e0(long j, Charset charset) {
        if (charset != null) {
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (!(i >= 0 && j <= ((long) Integer.MAX_VALUE))) {
                throw new IllegalArgumentException(o0.b.a.a.a.e("byteCount: ", j).toString());
            } else if (this.g < j) {
                throw new EOFException();
            } else if (i == 0) {
                return BuildConfig.FLAVOR;
            } else {
                u uVar = this.f;
                if (uVar != null) {
                    int i2 = uVar.b;
                    if (((long) i2) + j > ((long) uVar.c)) {
                        return new String(z(j), charset);
                    }
                    int i3 = (int) j;
                    String str = new String(uVar.a, i2, i3, charset);
                    int i4 = uVar.b + i3;
                    uVar.b = i4;
                    this.g -= j;
                    if (i4 == uVar.c) {
                        this.f = uVar.a();
                        v.c.a(uVar);
                    }
                    return str;
                }
                i.e();
                throw null;
            }
        } else {
            i.f("charset");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f) {
                long j = this.g;
                f fVar = (f) obj;
                if (j == fVar.g) {
                    if (j != 0) {
                        u uVar = this.f;
                        if (uVar != null) {
                            u uVar2 = fVar.f;
                            if (uVar2 != null) {
                                int i = uVar.b;
                                int i2 = uVar2.b;
                                long j2 = 0;
                                while (j2 < this.g) {
                                    long min = (long) Math.min(uVar.c - i, uVar2.c - i2);
                                    long j3 = 0;
                                    while (j3 < min) {
                                        int i3 = i + 1;
                                        int i4 = i2 + 1;
                                        if (uVar.a[i] == uVar2.a[i2]) {
                                            j3++;
                                            i = i3;
                                            i2 = i4;
                                        }
                                    }
                                    if (i == uVar.c) {
                                        u uVar3 = uVar.f;
                                        if (uVar3 != null) {
                                            i = uVar3.b;
                                            uVar = uVar3;
                                        } else {
                                            i.e();
                                            throw null;
                                        }
                                    }
                                    if (i2 == uVar2.c) {
                                        uVar2 = uVar2.f;
                                        if (uVar2 != null) {
                                            i2 = uVar2.b;
                                        } else {
                                            i.e();
                                            throw null;
                                        }
                                    }
                                    j2 += min;
                                }
                            } else {
                                i.e();
                                throw null;
                            }
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public String f0() {
        return e0(this.g, p0.d0.a.a);
    }

    @Override // b1.h, b1.x, java.io.Flushable
    public void flush() {
    }

    public int g0() {
        int i;
        int i2;
        int i3;
        if (this.g != 0) {
            byte X = X(0);
            if ((X & 128) == 0) {
                i3 = X & Byte.MAX_VALUE;
                i2 = 1;
                i = 0;
            } else if ((X & 224) == 192) {
                i3 = X & 31;
                i2 = 2;
                i = 128;
            } else if ((X & 240) == 224) {
                i3 = X & 15;
                i2 = 3;
                i = 2048;
            } else if ((X & 248) == 240) {
                i3 = X & 7;
                i2 = 4;
                i = 65536;
            } else {
                b(1);
                return 65533;
            }
            long j = (long) i2;
            if (this.g >= j) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j2 = (long) i4;
                    byte X2 = X(j2);
                    if ((X2 & 192) == 128) {
                        i3 = (i3 << 6) | (X2 & 63);
                    } else {
                        b(j2);
                        return 65533;
                    }
                }
                b(j);
                if (i3 > 1114111) {
                    return 65533;
                }
                if ((55296 <= i3 && 57343 >= i3) || i3 < i) {
                    return 65533;
                }
                return i3;
            }
            StringBuilder t = o0.b.a.a.a.t("size < ", i2, ": ");
            t.append(this.g);
            t.append(" (to read code point prefixed 0x");
            t.append(c.p0(X));
            t.append(')');
            throw new EOFException(t.toString());
        }
        throw new EOFException();
    }

    public final u h0(int i) {
        v vVar = v.c;
        boolean z = true;
        if (i < 1 || i > 8192) {
            z = false;
        }
        if (z) {
            u uVar = this.f;
            if (uVar == null) {
                u b = vVar.b();
                this.f = b;
                b.g = b;
                b.f = b;
                return b;
            } else if (uVar != null) {
                u uVar2 = uVar.g;
                if (uVar2 == null) {
                    i.e();
                    throw null;
                } else if (uVar2.c + i <= 8192 && uVar2.e) {
                    return uVar2;
                } else {
                    u b2 = vVar.b();
                    uVar2.b(b2);
                    return b2;
                }
            } else {
                i.e();
                throw null;
            }
        } else {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
    }

    public int hashCode() {
        u uVar = this.f;
        if (uVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = uVar.c;
            for (int i3 = uVar.b; i3 < i2; i3++) {
                i = (i * 31) + uVar.a[i3];
            }
            uVar = uVar.f;
            if (uVar == null) {
                i.e();
                throw null;
            }
        } while (uVar != this.f);
        return i;
    }

    public f i0(j jVar) {
        if (jVar != null) {
            jVar.z(this, 0, jVar.m());
            return this;
        }
        i.f("byteString");
        throw null;
    }

    public boolean isOpen() {
        return true;
    }

    public f j0(byte[] bArr) {
        if (bArr != null) {
            k0(bArr, 0, bArr.length);
            return this;
        }
        i.f("source");
        throw null;
    }

    @Override // b1.x
    public void k(f fVar, long j) {
        u uVar;
        u uVar2;
        v vVar = v.c;
        if (fVar != null) {
            if (fVar != this) {
                c.o(fVar.g, 0, j);
                long j2 = j;
                while (j2 > 0) {
                    u uVar3 = fVar.f;
                    if (uVar3 != null) {
                        int i = uVar3.c;
                        if (uVar3 != null) {
                            if (j2 < ((long) (i - uVar3.b))) {
                                u uVar4 = this.f;
                                if (uVar4 == null) {
                                    uVar = null;
                                } else if (uVar4 != null) {
                                    uVar = uVar4.g;
                                } else {
                                    i.e();
                                    throw null;
                                }
                                if (uVar != null && uVar.e) {
                                    if ((((long) uVar.c) + j2) - ((long) (uVar.d ? 0 : uVar.b)) <= ((long) 8192)) {
                                        if (uVar3 != null) {
                                            uVar3.d(uVar, (int) j2);
                                            fVar.g -= j2;
                                            this.g += j2;
                                            return;
                                        }
                                        i.e();
                                        throw null;
                                    }
                                }
                                if (uVar3 != null) {
                                    int i2 = (int) j2;
                                    Objects.requireNonNull(uVar3);
                                    if (i2 > 0 && i2 <= uVar3.c - uVar3.b) {
                                        if (i2 >= 1024) {
                                            uVar2 = uVar3.c();
                                        } else {
                                            uVar2 = vVar.b();
                                            byte[] bArr = uVar3.a;
                                            byte[] bArr2 = uVar2.a;
                                            int i3 = uVar3.b;
                                            p0.v.f.g(bArr, bArr2, 0, i3, i3 + i2, 2);
                                        }
                                        uVar2.c = uVar2.b + i2;
                                        uVar3.b += i2;
                                        u uVar5 = uVar3.g;
                                        if (uVar5 != null) {
                                            uVar5.b(uVar2);
                                            fVar.f = uVar2;
                                        } else {
                                            i.e();
                                            throw null;
                                        }
                                    } else {
                                        throw new IllegalArgumentException("byteCount out of range".toString());
                                    }
                                } else {
                                    i.e();
                                    throw null;
                                }
                            }
                            u uVar6 = fVar.f;
                            if (uVar6 != null) {
                                long j3 = (long) (uVar6.c - uVar6.b);
                                fVar.f = uVar6.a();
                                u uVar7 = this.f;
                                if (uVar7 == null) {
                                    this.f = uVar6;
                                    uVar6.g = uVar6;
                                    uVar6.f = uVar6;
                                } else if (uVar7 != null) {
                                    u uVar8 = uVar7.g;
                                    if (uVar8 != null) {
                                        uVar8.b(uVar6);
                                        u uVar9 = uVar6.g;
                                        if (!(uVar9 != uVar6)) {
                                            throw new IllegalStateException("cannot compact".toString());
                                        } else if (uVar9 == null) {
                                            i.e();
                                            throw null;
                                        } else if (uVar9.e) {
                                            int i4 = uVar6.c - uVar6.b;
                                            if (i4 <= (8192 - uVar9.c) + (uVar9.d ? 0 : uVar9.b)) {
                                                uVar6.d(uVar9, i4);
                                                uVar6.a();
                                                vVar.a(uVar6);
                                            }
                                        }
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                } else {
                                    i.e();
                                    throw null;
                                }
                                fVar.g -= j3;
                                this.g += j3;
                                j2 -= j3;
                            } else {
                                i.e();
                                throw null;
                            }
                        } else {
                            i.e();
                            throw null;
                        }
                    } else {
                        i.e();
                        throw null;
                    }
                }
                return;
            }
            throw new IllegalArgumentException("source == this".toString());
        }
        i.f("source");
        throw null;
    }

    public f k0(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = (long) i2;
            c.o((long) bArr.length, (long) i, j);
            int i3 = i2 + i;
            while (i < i3) {
                u h0 = h0(1);
                int min = Math.min(i3 - i, 8192 - h0.c);
                int i4 = i + min;
                p0.v.f.f(bArr, h0.a, h0.c, i, i4);
                h0.c += min;
                i = i4;
            }
            this.g += j;
            return this;
        }
        i.f("source");
        throw null;
    }

    public f l0(int i) {
        u h0 = h0(1);
        byte[] bArr = h0.a;
        int i2 = h0.c;
        h0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.g++;
        return this;
    }

    /* renamed from: m0 */
    public f P(long j) {
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i == 0) {
            l0(48);
        } else {
            boolean z = false;
            int i2 = 1;
            if (i < 0) {
                j = -j;
                if (j < 0) {
                    q0("-9223372036854775808");
                } else {
                    z = true;
                }
            }
            if (j >= 100000000) {
                i2 = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
            } else if (j >= 10000) {
                i2 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
            } else if (j >= 100) {
                i2 = j < 1000 ? 3 : 4;
            } else if (j >= 10) {
                i2 = 2;
            }
            if (z) {
                i2++;
            }
            u h0 = h0(i2);
            byte[] bArr = h0.a;
            int i3 = h0.c + i2;
            while (j != 0) {
                long j2 = (long) 10;
                i3--;
                bArr[i3] = b1.b0.a.a[(int) (j % j2)];
                j /= j2;
            }
            if (z) {
                bArr[i3 - 1] = (byte) 45;
            }
            h0.c += i2;
            this.g += (long) i2;
        }
        return this;
    }

    @Override // b1.h
    public long n(z zVar) {
        if (zVar != null) {
            long j = 0;
            while (true) {
                long H = zVar.H(this, (long) 8192);
                if (H == -1) {
                    return j;
                }
                j += H;
            }
        } else {
            i.f("source");
            throw null;
        }
    }

    /* renamed from: n0 */
    public f o(long j) {
        if (j == 0) {
            l0(48);
        } else {
            long j2 = (j >>> 1) | j;
            long j3 = j2 | (j2 >>> 2);
            long j4 = j3 | (j3 >>> 4);
            long j5 = j4 | (j4 >>> 8);
            long j6 = j5 | (j5 >>> 16);
            long j7 = j6 | (j6 >>> 32);
            long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
            long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
            long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
            long j11 = j10 + (j10 >>> 8);
            long j12 = j11 + (j11 >>> 16);
            int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
            u h0 = h0(i);
            byte[] bArr = h0.a;
            int i2 = h0.c;
            for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
                bArr[i3] = b1.b0.a.a[(int) (15 & j)];
                j >>>= 4;
            }
            h0.c += i;
            this.g += (long) i;
        }
        return this;
    }

    public f o0(int i) {
        u h0 = h0(4);
        byte[] bArr = h0.a;
        int i2 = h0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        h0.c = i5 + 1;
        this.g += 4;
        return this;
    }

    @Override // b1.i
    public j p(long j) {
        return new j(z(j));
    }

    public f p0(int i) {
        u h0 = h0(2);
        byte[] bArr = h0.a;
        int i2 = h0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        h0.c = i3 + 1;
        this.g += 2;
        return this;
    }

    @Override // b1.h
    public /* bridge */ /* synthetic */ h q(int i) {
        p0(i);
        return this;
    }

    public f q0(String str) {
        if (str != null) {
            r0(str, 0, str.length());
            return this;
        }
        i.f("string");
        throw null;
    }

    @Override // b1.i
    public boolean r(long j) {
        return this.g >= j;
    }

    public f r0(String str, int i, int i2) {
        long j;
        long j2;
        char charAt;
        if (i >= 0) {
            if (i2 >= i) {
                if (i2 <= str.length()) {
                    while (i < i2) {
                        char charAt2 = str.charAt(i);
                        if (charAt2 < 128) {
                            u h0 = h0(1);
                            byte[] bArr = h0.a;
                            int i3 = h0.c - i;
                            int min = Math.min(i2, 8192 - i3);
                            int i4 = i + 1;
                            bArr[i + i3] = (byte) charAt2;
                            while (true) {
                                i = i4;
                                if (i >= min || (charAt = str.charAt(i)) >= 128) {
                                    int i5 = h0.c;
                                    int i6 = (i3 + i) - i5;
                                    h0.c = i5 + i6;
                                    this.g += (long) i6;
                                } else {
                                    i4 = i + 1;
                                    bArr[i + i3] = (byte) charAt;
                                }
                            }
                            int i52 = h0.c;
                            int i62 = (i3 + i) - i52;
                            h0.c = i52 + i62;
                            this.g += (long) i62;
                        } else {
                            if (charAt2 < 2048) {
                                u h02 = h0(2);
                                byte[] bArr2 = h02.a;
                                int i7 = h02.c;
                                bArr2[i7] = (byte) ((charAt2 >> 6) | 192);
                                bArr2[i7 + 1] = (byte) ((charAt2 & '?') | 128);
                                h02.c = i7 + 2;
                                j2 = this.g;
                                j = 2;
                            } else if (charAt2 < 55296 || charAt2 > 57343) {
                                u h03 = h0(3);
                                byte[] bArr3 = h03.a;
                                int i8 = h03.c;
                                bArr3[i8] = (byte) ((charAt2 >> '\f') | 224);
                                bArr3[i8 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr3[i8 + 2] = (byte) ((charAt2 & '?') | 128);
                                h03.c = i8 + 3;
                                j2 = this.g;
                                j = 3;
                            } else {
                                int i9 = i + 1;
                                char charAt3 = i9 < i2 ? str.charAt(i9) : 0;
                                if (charAt2 > 56319 || 56320 > charAt3 || 57343 < charAt3) {
                                    l0(63);
                                    i = i9;
                                } else {
                                    int i10 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                                    u h04 = h0(4);
                                    byte[] bArr4 = h04.a;
                                    int i11 = h04.c;
                                    bArr4[i11] = (byte) ((i10 >> 18) | 240);
                                    bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                                    bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                                    bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                                    h04.c = i11 + 4;
                                    this.g += 4;
                                    i += 2;
                                }
                            }
                            this.g = j2 + j;
                            i++;
                        }
                    }
                    return this;
                }
                StringBuilder t = o0.b.a.a.a.t("endIndex > string.length: ", i2, " > ");
                t.append(str.length());
                throw new IllegalArgumentException(t.toString().toString());
            }
            throw new IllegalArgumentException(o0.b.a.a.a.d("endIndex < beginIndex: ", i2, " < ", i).toString());
        }
        throw new IllegalArgumentException(o0.b.a.a.a.c("beginIndex < 0: ", i).toString());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            u uVar = this.f;
            if (uVar == null) {
                return -1;
            }
            int min = Math.min(byteBuffer.remaining(), uVar.c - uVar.b);
            byteBuffer.put(uVar.a, uVar.b, min);
            int i = uVar.b + min;
            uVar.b = i;
            this.g -= (long) min;
            if (i == uVar.c) {
                this.f = uVar.a();
                v.c.a(uVar);
            }
            return min;
        }
        i.f("sink");
        throw null;
    }

    @Override // b1.i
    public byte readByte() {
        long j = this.g;
        if (j != 0) {
            u uVar = this.f;
            if (uVar != null) {
                int i = uVar.b;
                int i2 = uVar.c;
                int i3 = i + 1;
                byte b = uVar.a[i];
                this.g = j - 1;
                if (i3 == i2) {
                    this.f = uVar.a();
                    v.c.a(uVar);
                } else {
                    uVar.b = i3;
                }
                return b;
            }
            i.e();
            throw null;
        }
        throw new EOFException();
    }

    @Override // b1.i
    public int readInt() {
        long j = this.g;
        if (j >= 4) {
            u uVar = this.f;
            if (uVar != null) {
                int i = uVar.b;
                int i2 = uVar.c;
                if (((long) (i2 - i)) < 4) {
                    return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
                }
                byte[] bArr = uVar.a;
                int i3 = i + 1;
                int i4 = i3 + 1;
                int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
                int i6 = i4 + 1;
                int i7 = i5 | ((bArr[i4] & 255) << 8);
                int i8 = i6 + 1;
                int i9 = i7 | (bArr[i6] & 255);
                this.g = j - 4;
                if (i8 == i2) {
                    this.f = uVar.a();
                    v.c.a(uVar);
                } else {
                    uVar.b = i8;
                }
                return i9;
            }
            i.e();
            throw null;
        }
        throw new EOFException();
    }

    @Override // b1.i
    public short readShort() {
        long j = this.g;
        if (j >= 2) {
            u uVar = this.f;
            if (uVar != null) {
                int i = uVar.b;
                int i2 = uVar.c;
                if (i2 - i < 2) {
                    return (short) (((readByte() & 255) << 8) | (readByte() & 255));
                }
                byte[] bArr = uVar.a;
                int i3 = i + 1;
                int i4 = i3 + 1;
                int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
                this.g = j - 2;
                if (i4 == i2) {
                    this.f = uVar.a();
                    v.c.a(uVar);
                } else {
                    uVar.b = i4;
                }
                return (short) i5;
            }
            i.e();
            throw null;
        }
        throw new EOFException();
    }

    @Override // b1.h
    public /* bridge */ /* synthetic */ h s(int i) {
        o0(i);
        return this;
    }

    public f s0(int i) {
        long j;
        long j2;
        String str;
        if (i < 128) {
            l0(i);
        } else {
            if (i < 2048) {
                u h0 = h0(2);
                byte[] bArr = h0.a;
                int i2 = h0.c;
                bArr[i2] = (byte) ((i >> 6) | 192);
                bArr[i2 + 1] = (byte) ((i & 63) | 128);
                h0.c = i2 + 2;
                j2 = this.g;
                j = 2;
            } else if (55296 <= i && 57343 >= i) {
                l0(63);
            } else if (i < 65536) {
                u h02 = h0(3);
                byte[] bArr2 = h02.a;
                int i3 = h02.c;
                bArr2[i3] = (byte) ((i >> 12) | 224);
                bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i3 + 2] = (byte) ((i & 63) | 128);
                h02.c = i3 + 3;
                j2 = this.g;
                j = 3;
            } else if (i <= 1114111) {
                u h03 = h0(4);
                byte[] bArr3 = h03.a;
                int i4 = h03.c;
                bArr3[i4] = (byte) ((i >> 18) | 240);
                bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i4 + 3] = (byte) ((i & 63) | 128);
                h03.c = i4 + 4;
                j2 = this.g;
                j = 4;
            } else {
                StringBuilder s = o0.b.a.a.a.s("Unexpected code point: 0x");
                if (i != 0) {
                    char[] cArr = b.a;
                    int i5 = 0;
                    char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
                    while (i5 < 8 && cArr2[i5] == '0') {
                        i5++;
                    }
                    str = new String(cArr2, i5, 8 - i5);
                } else {
                    str = "0";
                }
                s.append(str);
                throw new IllegalArgumentException(s.toString());
            }
            this.g = j2 + j;
        }
        return this;
    }

    public String toString() {
        j jVar;
        long j = this.g;
        int i = 0;
        if (j <= ((long) Integer.MAX_VALUE)) {
            int i2 = (int) j;
            if (i2 == 0) {
                jVar = j.i;
            } else {
                c.o(j, 0, (long) i2);
                u uVar = this.f;
                int i3 = 0;
                int i4 = 0;
                while (i3 < i2) {
                    if (uVar != null) {
                        int i5 = uVar.c;
                        int i6 = uVar.b;
                        if (i5 != i6) {
                            i3 += i5 - i6;
                            i4++;
                            uVar = uVar.f;
                        } else {
                            throw new AssertionError("s.limit == s.pos");
                        }
                    } else {
                        i.e();
                        throw null;
                    }
                }
                byte[][] bArr = new byte[i4][];
                int[] iArr = new int[(i4 * 2)];
                u uVar2 = this.f;
                int i7 = 0;
                while (i < i2) {
                    if (uVar2 != null) {
                        bArr[i7] = uVar2.a;
                        i += uVar2.c - uVar2.b;
                        iArr[i7] = Math.min(i, i2);
                        iArr[i7 + i4] = uVar2.b;
                        uVar2.d = true;
                        i7++;
                        uVar2 = uVar2.f;
                    } else {
                        i.e();
                        throw null;
                    }
                }
                jVar = new w(bArr, iArr);
            }
            return jVar.toString();
        }
        StringBuilder s = o0.b.a.a.a.s("size > Int.MAX_VALUE: ");
        s.append(this.g);
        throw new IllegalStateException(s.toString().toString());
    }

    @Override // b1.i
    public String v() {
        return I(RecyclerView.FOREVER_NS);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                u h0 = h0(1);
                int min = Math.min(i, 8192 - h0.c);
                byteBuffer.get(h0.a, h0.c, min);
                i -= min;
                h0.c += min;
            }
            this.g += (long) remaining;
            return remaining;
        }
        i.f("source");
        throw null;
    }

    @Override // b1.i
    public boolean x() {
        return this.g == 0;
    }

    @Override // b1.h
    public /* bridge */ /* synthetic */ h y(int i) {
        l0(i);
        return this;
    }

    @Override // b1.i
    public byte[] z(long j) {
        int i = 0;
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(o0.b.a.a.a.e("byteCount: ", j).toString());
        } else if (this.g >= j) {
            int i2 = (int) j;
            byte[] bArr = new byte[i2];
            while (i < i2) {
                int Z = Z(bArr, i, i2 - i);
                if (Z != -1) {
                    i += Z;
                } else {
                    throw new EOFException();
                }
            }
            return bArr;
        } else {
            throw new EOFException();
        }
    }

    public static final class a extends InputStream {
        public final /* synthetic */ f f;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(f fVar) {
            this.f = fVar;
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(this.f.g, (long) Integer.MAX_VALUE);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            f fVar = this.f;
            if (fVar.g > 0) {
                return fVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return this.f + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (bArr != null) {
                return this.f.Z(bArr, i, i2);
            }
            i.f("sink");
            throw null;
        }
    }
}
