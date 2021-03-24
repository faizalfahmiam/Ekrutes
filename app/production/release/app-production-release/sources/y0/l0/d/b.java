package y0.l0.d;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import y0.l0.c;
import z0.a0;
import z0.f;
import z0.h;
import z0.i;
import z0.z;

public final class b implements z {
    public boolean f;
    public final /* synthetic */ i g;
    public final /* synthetic */ c h;
    public final /* synthetic */ h i;

    public b(i iVar, c cVar, h hVar) {
        this.g = iVar;
        this.h = cVar;
        this.i = hVar;
    }

    @Override // z0.z
    public long H(f fVar, long j) {
        if (fVar != null) {
            try {
                long H = this.g.H(fVar, j);
                if (H == -1) {
                    if (!this.f) {
                        this.f = true;
                        this.i.close();
                    }
                    return -1;
                }
                fVar.W(this.i.c(), fVar.g - H, H);
                this.i.F();
                return H;
            } catch (IOException e) {
                if (!this.f) {
                    this.f = true;
                    this.h.a();
                }
                throw e;
            }
        } else {
            n0.z.c.i.f("sink");
            throw null;
        }
    }

    @Override // java.io.Closeable, z0.z, java.lang.AutoCloseable
    public void close() {
        if (!this.f && !c.h(this, 100, TimeUnit.MILLISECONDS)) {
            this.f = true;
            this.h.a();
        }
        this.g.close();
    }

    @Override // z0.z
    public a0 d() {
        return this.g.d();
    }
}
