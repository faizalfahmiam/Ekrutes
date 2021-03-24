package b1;

import p0.z.c.i;

public final class e implements x {
    @Override // b1.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // b1.x
    public a0 d() {
        return a0.d;
    }

    @Override // b1.x, java.io.Flushable
    public void flush() {
    }

    @Override // b1.x
    public void k(f fVar, long j) {
        if (fVar != null) {
            fVar.b(j);
        } else {
            i.f("source");
            throw null;
        }
    }
}
