package o0.h.b.h.e.p;

import java.io.ByteArrayInputStream;
import java.io.Flushable;
import java.io.IOException;
import java.io.OutputStream;

public final class c implements Flushable {
    public final byte[] f;
    public final int g;
    public int h = 0;
    public final OutputStream i;

    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public c(OutputStream outputStream, byte[] bArr) {
        this.i = outputStream;
        this.f = bArr;
        this.g = bArr.length;
    }

    public static int a(int i2, boolean z) {
        return h(i2) + 1;
    }

    public static int b(int i2, a aVar) {
        return h(i2) + g(aVar.a.length) + aVar.a.length;
    }

    public static int f(int i2, int i3) {
        return h(i2) + (i3 >= 0 ? g(i3) : 10);
    }

    public static int g(int i2) {
        if ((i2 & -128) == 0) {
            return 1;
        }
        if ((i2 & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i2) == 0) {
            return 3;
        }
        return (i2 & -268435456) == 0 ? 4 : 5;
    }

    public static int h(int i2) {
        return g((i2 << 3) | 0);
    }

    public static int i(int i2, int i3) {
        return h(i2) + g(i3);
    }

    public static int j(int i2, long j) {
        return h(i2) + ((-128 & j) == 0 ? 1 : (-16384 & j) == 0 ? 2 : (-2097152 & j) == 0 ? 3 : (-268435456 & j) == 0 ? 4 : (-34359738368L & j) == 0 ? 5 : (-4398046511104L & j) == 0 ? 6 : (-562949953421312L & j) == 0 ? 7 : (-72057594037927936L & j) == 0 ? 8 : (j & Long.MIN_VALUE) == 0 ? 9 : 10);
    }

    public static c l(OutputStream outputStream) {
        return new c(outputStream, new byte[4096]);
    }

    public void A(int i2, long j) {
        v((i2 << 3) | 0);
        w(j);
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.i != null) {
            m();
        }
    }

    public final void m() {
        OutputStream outputStream = this.i;
        if (outputStream != null) {
            outputStream.write(this.f, 0, this.h);
            this.h = 0;
            return;
        }
        throw new a();
    }

    public void p(int i2, boolean z) {
        v((i2 << 3) | 0);
        u(z ? 1 : 0);
    }

    public void r(int i2, a aVar) {
        v((i2 << 3) | 2);
        v(aVar.a.length);
        byte[] bArr = aVar.a;
        int length = bArr.length;
        int i3 = this.g;
        int i4 = this.h;
        int i5 = i3 - i4;
        if (i5 >= length) {
            System.arraycopy(bArr, 0, this.f, i4, length);
            this.h += length;
            return;
        }
        System.arraycopy(bArr, 0, this.f, i4, i5);
        int i6 = i5 + 0;
        int i7 = length - i5;
        this.h = this.g;
        m();
        if (i7 <= this.g) {
            System.arraycopy(aVar.a, i6, this.f, 0, i7);
            this.h = i7;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(aVar.a);
        long j = (long) i6;
        if (j == byteArrayInputStream.skip(j)) {
            while (i7 > 0) {
                int min = Math.min(i7, this.g);
                int read = byteArrayInputStream.read(this.f, 0, min);
                if (read == min) {
                    this.i.write(this.f, 0, read);
                    i7 -= read;
                } else {
                    throw new IllegalStateException("Read failed.");
                }
            }
            return;
        }
        throw new IllegalStateException("Skip failed.");
    }

    public void t(int i2, int i3) {
        v((i2 << 3) | 0);
        if (i3 >= 0) {
            v(i3);
        } else {
            w((long) i3);
        }
    }

    public void u(int i2) {
        byte b = (byte) i2;
        if (this.h == this.g) {
            m();
        }
        byte[] bArr = this.f;
        int i3 = this.h;
        this.h = i3 + 1;
        bArr[i3] = b;
    }

    public void v(int i2) {
        while ((i2 & -128) != 0) {
            u((i2 & 127) | 128);
            i2 >>>= 7;
        }
        u(i2);
    }

    public void w(long j) {
        while ((-128 & j) != 0) {
            u((((int) j) & 127) | 128);
            j >>>= 7;
        }
        u((int) j);
    }

    public void x(int i2, int i3) {
        v((i2 << 3) | i3);
    }

    public void z(int i2, int i3) {
        v((i2 << 3) | 0);
        v(i3);
    }
}
