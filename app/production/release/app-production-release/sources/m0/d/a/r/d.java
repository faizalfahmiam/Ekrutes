package m0.d.a.r;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

public class d extends InputStream {
    public static final Queue<d> h = new ArrayDeque(0);
    public InputStream f;
    public IOException g;

    static {
        char[] cArr = j.a;
    }

    public void a() {
        this.g = null;
        this.f = null;
        Queue<d> queue = h;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f.available();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
    public void close() {
        this.f.close();
    }

    public void mark(int i) {
        this.f.mark(i);
    }

    public boolean markSupported() {
        return this.f.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f.read();
        } catch (IOException e) {
            this.g = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f.read(bArr);
        } catch (IOException e) {
            this.g = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f.read(bArr, i, i2);
        } catch (IOException e) {
            this.g = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f.skip(j);
        } catch (IOException e) {
            this.g = e;
            return 0;
        }
    }
}
