package z0;

import n0.z.c.i;

public final class e implements x {
    @Override // java.io.Closeable, z0.x, java.lang.AutoCloseable
    public void close() {
    }

    @Override // z0.x
    public a0 d() {
        return a0.d;
    }

    @Override // z0.x, java.io.Flushable
    public void flush() {
    }

    @Override // z0.x
    public void k(f fVar, long j) {
        if (fVar != null) {
            fVar.b(j);
        } else {
            i.f("source");
            throw null;
        }
    }
}
