package b1;

import p0.z.c.i;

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

    @Override // b1.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    @Override // b1.x
    public a0 d() {
        return this.f.d();
    }

    @Override // b1.x, java.io.Flushable
    public void flush() {
        this.f.flush();
    }

    @Override // b1.x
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
