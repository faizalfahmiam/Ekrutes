package a1.l0.d;

import b1.k;
import b1.x;
import java.io.IOException;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;

public class f extends k {
    public boolean g;
    public final l<IOException, t> h;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.l<? super java.io.IOException, p0.t> */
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

    @Override // b1.k, b1.x, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // b1.k, b1.x, java.io.Flushable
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

    @Override // b1.k, b1.x
    public void k(b1.f fVar, long j) {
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
