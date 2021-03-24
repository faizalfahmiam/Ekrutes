package m0.d.a.l.t;

import java.io.OutputStream;
import m0.d.a.l.u.c0.b;

public final class c extends OutputStream {
    public final OutputStream f;
    public byte[] g;
    public b h;
    public int i;

    public c(OutputStream outputStream, b bVar) {
        this.f = outputStream;
        this.h = bVar;
        this.g = (byte[]) bVar.e(65536, byte[].class);
    }

    /* JADX INFO: finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f.close();
            byte[] bArr = this.g;
            if (bArr != null) {
                this.h.d(bArr);
                this.g = null;
            }
        } catch (Throwable th) {
            this.f.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        int i2 = this.i;
        if (i2 > 0) {
            this.f.write(this.g, 0, i2);
            this.i = 0;
        }
        this.f.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i2) {
        byte[] bArr = this.g;
        int i3 = this.i;
        int i4 = i3 + 1;
        this.i = i4;
        bArr[i3] = (byte) i2;
        if (i4 == bArr.length && i4 > 0) {
            this.f.write(bArr, 0, i4);
            this.i = 0;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        int i4 = 0;
        do {
            int i5 = i3 - i4;
            int i6 = i2 + i4;
            int i7 = this.i;
            if (i7 != 0 || i5 < this.g.length) {
                int min = Math.min(i5, this.g.length - i7);
                System.arraycopy(bArr, i6, this.g, this.i, min);
                int i8 = this.i + min;
                this.i = i8;
                i4 += min;
                byte[] bArr2 = this.g;
                if (i8 == bArr2.length && i8 > 0) {
                    this.f.write(bArr2, 0, i8);
                    this.i = 0;
                    continue;
                }
            } else {
                this.f.write(bArr, i6, i5);
                return;
            }
        } while (i4 < i3);
    }
}
