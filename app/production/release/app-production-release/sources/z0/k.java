package z0;

import n0.z.c.i;

public abstract class k implements x {
    public final x f;

    public k(x xVar) {
        if (xVar != null) {
            this.f = xVar;
        } else {
            i.f("delegate");
            throw null;
        }
    }

    @Override // java.io.Closeable, z0.x, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    @Override // z0.x
    public a0 d() {
        return this.f.d();
    }

    @Override // z0.x, java.io.Flushable
    public void flush() {
        this.f.flush();
    }

    @Override // z0.x
    public void k(f fVar, long j) {
        if (fVar != null) {
            this.f.k(fVar, j);
        } else {
            i.f("source");
            throw null;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f + ')';
    }
}
