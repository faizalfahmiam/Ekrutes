package z0;

import java.io.OutputStream;
import n0.z.c.i;

public final class g extends OutputStream {
    public final /* synthetic */ f f;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public g(f fVar) {
        this.f = fVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public String toString() {
        return this.f + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f.l0(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            this.f.k0(bArr, i, i2);
        } else {
            i.f("data");
            throw null;
        }
    }
}
