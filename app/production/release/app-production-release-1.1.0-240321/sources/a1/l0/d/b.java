package a1.l0.d;

import a1.l0.c;
import b1.a0;
import b1.f;
import b1.h;
import b1.i;
import b1.z;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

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

    @Override // b1.z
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
            p0.z.c.i.f("sink");
            throw null;
        }
    }

    @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f && !c.h(this, 100, TimeUnit.MILLISECONDS)) {
            this.f = true;
            this.h.a();
        }
        this.g.close();
    }

    @Override // b1.z
    public a0 d() {
        return this.g.d();
    }
}
