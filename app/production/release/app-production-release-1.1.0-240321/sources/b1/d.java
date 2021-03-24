package b1;

import java.io.IOException;
import o0.b.a.a.a;
import p0.z.c.i;

public final class d implements z {
    public final /* synthetic */ b f;
    public final /* synthetic */ z g;

    public d(b bVar, z zVar) {
        this.f = bVar;
        this.g = zVar;
    }

    @Override // b1.z
    public long H(f fVar, long j) {
        if (fVar != null) {
            b bVar = this.f;
            bVar.h();
            try {
                long H = this.g.H(fVar, j);
                bVar.k(true);
                return H;
            } catch (IOException e) {
                throw bVar.j(e);
            } catch (Throwable th) {
                bVar.k(false);
                throw th;
            }
        } else {
            i.f("sink");
            throw null;
        }
    }

    @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f;
        bVar.h();
        try {
            this.g.close();
            bVar.k(true);
        } catch (IOException e) {
            throw bVar.j(e);
        } catch (Throwable th) {
            bVar.k(false);
            throw th;
        }
    }

    @Override // b1.z
    public a0 d() {
        return this.f;
    }

    public String toString() {
        StringBuilder s = a.s("AsyncTimeout.source(");
        s.append(this.g);
        s.append(')');
        return s.toString();
    }
}
