package b1;

import p0.z.c.i;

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

    @Override // b1.z
    public long H(f fVar, long j) {
        if (fVar != null) {
            return this.f.H(fVar, j);
        }
        i.f("sink");
        throw null;
    }

    @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    @Override // b1.z
    public a0 d() {
        return this.f.d();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f + ')';
    }
}
