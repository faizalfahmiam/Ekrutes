package o0.d.a.r;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import o0.b.a.a.a;

public final class c extends FilterInputStream {
    public final long f;
    public int g;

    public c(InputStream inputStream, long j) {
        super(inputStream);
        this.f = j;
    }

    public final int a(int i) {
        if (i >= 0) {
            this.g += i;
        } else if (this.f - ((long) this.g) > 0) {
            StringBuilder s = a.s("Failed to read all expected data, expected: ");
            s.append(this.f);
            s.append(", but read: ");
            s.append(this.g);
            throw new IOException(s.toString());
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f - ((long) this.g), (long) ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int read;
        read = super.read(bArr, i, i2);
        a(read);
        return read;
    }
}
