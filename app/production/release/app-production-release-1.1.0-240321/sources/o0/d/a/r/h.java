package o0.d.a.r;

import androidx.recyclerview.widget.RecyclerView;
import java.io.FilterInputStream;
import java.io.InputStream;

public class h extends FilterInputStream {
    public int f = RecyclerView.UNDEFINED_DURATION;

    public h(InputStream inputStream) {
        super(inputStream);
    }

    public final long a(long j) {
        int i = this.f;
        if (i == 0) {
            return -1;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : (long) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    public final void f(long j) {
        int i = this.f;
        if (i != Integer.MIN_VALUE && j != -1) {
            this.f = (int) (((long) i) - j);
        }
    }

    public synchronized void mark(int i) {
        super.mark(i);
        this.f = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (a(1) == -1) {
            return -1;
        }
        int read = super.read();
        f(1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int a = (int) a((long) i2);
        if (a == -1) {
            return -1;
        }
        int read = super.read(bArr, i, a);
        f((long) read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f = RecyclerView.UNDEFINED_DURATION;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long a = a(j);
        if (a == -1) {
            return 0;
        }
        long skip = super.skip(a);
        f(skip);
        return skip;
    }
}
