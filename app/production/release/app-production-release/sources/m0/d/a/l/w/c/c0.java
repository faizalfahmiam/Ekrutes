package m0.d.a.l.w.c;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;
import m0.d.a.l.w.c.b0;

public class c0 extends MediaDataSource {
    public final /* synthetic */ ByteBuffer f;

    public c0(b0.d dVar, ByteBuffer byteBuffer) {
        this.f = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return (long) this.f.limit();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        if (j >= ((long) this.f.limit())) {
            return -1;
        }
        this.f.position((int) j);
        int min = Math.min(i2, this.f.remaining());
        this.f.get(bArr, i, min);
        return min;
    }
}
