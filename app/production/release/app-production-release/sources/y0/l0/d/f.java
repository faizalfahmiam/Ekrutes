package y0.l0.d;

import java.io.IOException;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import z0.k;
import z0.x;

public class f extends k {
    public boolean g;
    public final l<IOException, t> h;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.z.b.l<? super java.io.IOException, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(x xVar, l<? super IOException, t> lVar) {
        super(xVar);
        if (xVar != null) {
            this.h = lVar;
            return;
        }
        i.f("delegate");
        throw null;
    }

    @Override // java.io.Closeable, z0.x, z0.k, java.lang.AutoCloseable
    public void close() {
        if (!this.g) {
            try {
                super.close();
            } catch (IOException e) {
                this.g = true;
                this.h.i(e);
            }
        }
    }

    @Override // z0.x, z0.k, java.io.Flushable
    public void flush() {
        if (!this.g) {
            try {
                this.f.flush();
            } catch (IOException e) {
                this.g = true;
                this.h.i(e);
            }
        }
    }

    @Override // z0.x, z0.k
    public void k(z0.f fVar, long j) {
        if (fVar == null) {
            i.f("source");
            throw null;
        } else if (this.g) {
            fVar.b(j);
        } else {
            try {
                this.f.k(fVar, j);
            } catch (IOException e) {
                this.g = true;
                this.h.i(e);
            }
        }
    }
}
