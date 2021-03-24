package z0;

import n0.z.c.i;

public abstract class l implements z {
    public final z f;

    public l(z zVar) {
        if (zVar != null) {
            this.f = zVar;
        } else {
            i.f("delegate");
            throw null;
        }
    }

    @Override // z0.z
    public long H(f fVar, long j) {
        if (fVar != null) {
            return this.f.H(fVar, j);
        }
        i.f("sink");
        throw null;
    }

    @Override // java.io.Closeable, z0.z, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    @Override // z0.z
    public a0 d() {
        return this.f.d();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f + ')';
    }
}
