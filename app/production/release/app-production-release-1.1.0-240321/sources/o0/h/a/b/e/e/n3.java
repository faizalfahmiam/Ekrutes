package o0.h.a.b.e.e;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class n3 extends d3 {
    public static final Logger b = Logger.getLogger(n3.class.getName());
    public static final boolean c = z6.h;
    public p3 a;

    public static class a extends n3 {
        public final byte[] d;
        public final int e;
        public int f;

        public a(byte[] bArr, int i) {
            super(null);
            int i2 = i + 0;
            if ((i | 0 | (bArr.length - i2)) >= 0) {
                this.d = bArr;
                this.f = 0;
                this.e = i2;
                return;
            }
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
        }

        @Override // o0.h.a.b.e.e.n3
        public final void A(long j) {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                int i2 = i + 1;
                this.f = i2;
                bArr[i] = (byte) ((int) j);
                int i3 = i2 + 1;
                this.f = i3;
                bArr[i2] = (byte) ((int) (j >> 8));
                int i4 = i3 + 1;
                this.f = i4;
                bArr[i3] = (byte) ((int) (j >> 16));
                int i5 = i4 + 1;
                this.f = i5;
                bArr[i4] = (byte) ((int) (j >> 24));
                int i6 = i5 + 1;
                this.f = i6;
                bArr[i5] = (byte) ((int) (j >> 32));
                int i7 = i6 + 1;
                this.f = i7;
                bArr[i6] = (byte) ((int) (j >> 40));
                int i8 = i7 + 1;
                this.f = i8;
                bArr[i7] = (byte) ((int) (j >> 48));
                this.f = i8 + 1;
                bArr[i8] = (byte) ((int) (j >> 56));
            } catch (IndexOutOfBoundsException e2) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e2);
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final void C(int i) {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                int i3 = i2 + 1;
                this.f = i3;
                bArr[i2] = (byte) i;
                int i4 = i3 + 1;
                this.f = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i4 + 1;
                this.f = i5;
                bArr[i4] = (byte) (i >> 16);
                this.f = i5 + 1;
                bArr[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e2) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e2);
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final void G(int i, int i2) {
            r((i << 3) | 5);
            C(i2);
        }

        public final void W(g3 g3Var) {
            r(g3Var.g());
            g3Var.m(this);
        }

        public final void X(o5 o5Var) {
            r(o5Var.e());
            o5Var.d(this);
        }

        public final void Y(String str) {
            int i = this.f;
            try {
                int L = n3.L(str.length() * 3);
                int L2 = n3.L(str.length());
                if (L2 == L) {
                    int i2 = i + L2;
                    this.f = i2;
                    int b = a7.a.b(str, this.d, i2, a());
                    this.f = i;
                    r((b - i) - L2);
                    this.f = b;
                    return;
                }
                r(a7.a(str));
                this.f = a7.a.b(str, this.d, this.f, a());
            } catch (e7 e2) {
                this.f = i;
                n3.b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                byte[] bytes = str.getBytes(j4.a);
                try {
                    r(bytes.length);
                    Z(bytes, 0, bytes.length);
                } catch (IndexOutOfBoundsException e3) {
                    throw new b(e3);
                } catch (b e4) {
                    throw e4;
                }
            } catch (IndexOutOfBoundsException e5) {
                throw new b(e5);
            }
        }

        public final void Z(byte[] bArr, int i, int i2) {
            try {
                System.arraycopy(bArr, i, this.d, this.f, i2);
                this.f += i2;
            } catch (IndexOutOfBoundsException e2) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e2);
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final int a() {
            return this.e - this.f;
        }

        @Override // o0.h.a.b.e.e.n3
        public final void d(byte b) {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e2) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e2);
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final void e(int i) {
            if (i >= 0) {
                r(i);
            } else {
                m((long) i);
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final void f(int i, int i2) {
            r((i << 3) | i2);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void g(int i, long j) {
            r((i << 3) | 0);
            m(j);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void h(int i, g3 g3Var) {
            r((i << 3) | 2);
            W(g3Var);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void i(int i, o5 o5Var) {
            f(1, 3);
            y(2, i);
            f(3, 2);
            X(o5Var);
            f(1, 4);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void j(int i, o5 o5Var, f6 f6Var) {
            r((i << 3) | 2);
            x2 x2Var = (x2) o5Var;
            int h = x2Var.h();
            if (h == -1) {
                h = f6Var.f(x2Var);
                x2Var.i(h);
            }
            r(h);
            f6Var.h(o5Var, this.a);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void k(int i, String str) {
            r((i << 3) | 2);
            Y(str);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void l(int i, boolean z) {
            r((i << 3) | 0);
            d(z ? (byte) 1 : 0);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void m(long j) {
            if (!n3.c || a() < 10) {
                while ((j & -128) != 0) {
                    byte[] bArr = this.d;
                    int i = this.f;
                    this.f = i + 1;
                    bArr[i] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                }
                try {
                    byte[] bArr2 = this.d;
                    int i2 = this.f;
                    this.f = i2 + 1;
                    bArr2[i2] = (byte) ((int) j);
                } catch (IndexOutOfBoundsException e2) {
                    throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e2);
                }
            } else {
                while ((j & -128) != 0) {
                    byte[] bArr3 = this.d;
                    int i3 = this.f;
                    this.f = i3 + 1;
                    z6.g(bArr3, (long) i3, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr4 = this.d;
                int i4 = this.f;
                this.f = i4 + 1;
                z6.g(bArr4, (long) i4, (byte) ((int) j));
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final void r(int i) {
            if (!n3.c || a3.a() || a() < 5) {
                while ((i & -128) != 0) {
                    byte[] bArr = this.d;
                    int i2 = this.f;
                    this.f = i2 + 1;
                    bArr[i2] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                }
                try {
                    byte[] bArr2 = this.d;
                    int i3 = this.f;
                    this.f = i3 + 1;
                    bArr2[i3] = (byte) i;
                } catch (IndexOutOfBoundsException e2) {
                    throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e2);
                }
            } else if ((i & -128) == 0) {
                byte[] bArr3 = this.d;
                int i4 = this.f;
                this.f = i4 + 1;
                z6.g(bArr3, (long) i4, (byte) i);
            } else {
                byte[] bArr4 = this.d;
                int i5 = this.f;
                this.f = i5 + 1;
                z6.g(bArr4, (long) i5, (byte) (i | 128));
                int i6 = i >>> 7;
                if ((i6 & -128) == 0) {
                    byte[] bArr5 = this.d;
                    int i7 = this.f;
                    this.f = i7 + 1;
                    z6.g(bArr5, (long) i7, (byte) i6);
                    return;
                }
                byte[] bArr6 = this.d;
                int i8 = this.f;
                this.f = i8 + 1;
                z6.g(bArr6, (long) i8, (byte) (i6 | 128));
                int i9 = i6 >>> 7;
                if ((i9 & -128) == 0) {
                    byte[] bArr7 = this.d;
                    int i10 = this.f;
                    this.f = i10 + 1;
                    z6.g(bArr7, (long) i10, (byte) i9);
                    return;
                }
                byte[] bArr8 = this.d;
                int i11 = this.f;
                this.f = i11 + 1;
                z6.g(bArr8, (long) i11, (byte) (i9 | 128));
                int i12 = i9 >>> 7;
                if ((i12 & -128) == 0) {
                    byte[] bArr9 = this.d;
                    int i13 = this.f;
                    this.f = i13 + 1;
                    z6.g(bArr9, (long) i13, (byte) i12);
                    return;
                }
                byte[] bArr10 = this.d;
                int i14 = this.f;
                this.f = i14 + 1;
                z6.g(bArr10, (long) i14, (byte) (i12 | 128));
                byte[] bArr11 = this.d;
                int i15 = this.f;
                this.f = i15 + 1;
                z6.g(bArr11, (long) i15, (byte) (i12 >>> 7));
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final void s(int i, int i2) {
            r((i << 3) | 0);
            if (i2 >= 0) {
                r(i2);
            } else {
                m((long) i2);
            }
        }

        @Override // o0.h.a.b.e.e.n3
        public final void t(int i, g3 g3Var) {
            f(1, 3);
            y(2, i);
            h(3, g3Var);
            f(1, 4);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void y(int i, int i2) {
            r((i << 3) | 0);
            r(i2);
        }

        @Override // o0.h.a.b.e.e.n3
        public final void z(int i, long j) {
            r((i << 3) | 1);
            A(j);
        }
    }

    public static class b extends IOException {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(java.lang.String r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                java.lang.String r1 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                if (r0 == 0) goto L_0x0011
                java.lang.String r3 = r1.concat(r3)
                goto L_0x0016
            L_0x0011:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r1)
            L_0x0016:
                r2.<init>(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.n3.b.<init>(java.lang.String, java.lang.Throwable):void");
        }

        public b(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    public n3() {
    }

    public n3(o3 o3Var) {
    }

    public static int B(int i, long j) {
        return F(j) + D(i);
    }

    public static int D(int i) {
        return L(i << 3);
    }

    public static int E(int i, long j) {
        return F(j) + D(i);
    }

    public static int F(long j) {
        int i;
        if ((-128 & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if ((-34359738368L & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if ((-2097152 & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & -16384) != 0 ? i + 1 : i;
    }

    public static int H(int i) {
        if (i >= 0) {
            return L(i);
        }
        return 10;
    }

    public static int I(int i, int i2) {
        return H(i2) + D(i);
    }

    public static int J(int i, long j) {
        return F(R(j)) + D(i);
    }

    public static int K(long j) {
        return F(R(j));
    }

    public static int L(int i) {
        if ((i & -128) == 0) {
            return 1;
        }
        if ((i & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i) == 0) {
            return 3;
        }
        return (i & -268435456) == 0 ? 4 : 5;
    }

    public static int M(int i, int i2) {
        return L(i2) + D(i);
    }

    public static int N(int i) {
        return D(i) + 8;
    }

    public static int O(int i) {
        return L(V(i));
    }

    public static int P(int i, int i2) {
        return L(V(i2)) + D(i);
    }

    public static int Q(int i) {
        return D(i) + 8;
    }

    public static long R(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int S(int i) {
        return D(i) + 4;
    }

    public static int T(int i) {
        return D(i) + 4;
    }

    public static int U(int i, int i2) {
        return H(i2) + D(i);
    }

    public static int V(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static int b(x4 x4Var) {
        int a2 = x4Var.a();
        return L(a2) + a2;
    }

    public static int c(o5 o5Var, f6 f6Var) {
        x2 x2Var = (x2) o5Var;
        int h = x2Var.h();
        if (h == -1) {
            h = f6Var.f(x2Var);
            x2Var.i(h);
        }
        return L(h) + h;
    }

    public static int n(int i) {
        return D(i) + 4;
    }

    public static int o(int i, String str) {
        return q(str) + D(i);
    }

    public static int p(g3 g3Var) {
        int g = g3Var.g();
        return L(g) + g;
    }

    public static int q(String str) {
        int i;
        try {
            i = a7.a(str);
        } catch (e7 unused) {
            i = str.getBytes(j4.a).length;
        }
        return L(i) + i;
    }

    public static int u(int i) {
        return D(i) + 8;
    }

    public static int v(int i) {
        return D(i) + 1;
    }

    public static int w(int i, g3 g3Var) {
        int D = D(i);
        int g = g3Var.g();
        return L(g) + g + D;
    }

    @Deprecated
    public static int x(int i, o5 o5Var, f6 f6Var) {
        int D = D(i) << 1;
        x2 x2Var = (x2) o5Var;
        int h = x2Var.h();
        if (h == -1) {
            h = f6Var.f(x2Var);
            x2Var.i(h);
        }
        return D + h;
    }

    public abstract void A(long j);

    public abstract void C(int i);

    public abstract void G(int i, int i2);

    public abstract int a();

    public abstract void d(byte b2);

    public abstract void e(int i);

    public abstract void f(int i, int i2);

    public abstract void g(int i, long j);

    public abstract void h(int i, g3 g3Var);

    public abstract void i(int i, o5 o5Var);

    public abstract void j(int i, o5 o5Var, f6 f6Var);

    public abstract void k(int i, String str);

    public abstract void l(int i, boolean z);

    public abstract void m(long j);

    public abstract void r(int i);

    public abstract void s(int i, int i2);

    public abstract void t(int i, g3 g3Var);

    public abstract void y(int i, int i2);

    public abstract void z(int i, long j);
}
