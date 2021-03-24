package b1;

import java.io.IOException;
import o0.b.a.a.a;
import p0.z.c.i;

public final class c implements x {
    public final /* synthetic */ b f;
    public final /* synthetic */ x g;

    public c(b bVar, x xVar) {
        this.f = bVar;
        this.g = xVar;
    }

    @Override // b1.x, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // b1.x
    public a0 d() {
        return this.f;
    }

    @Override // b1.x, java.io.Flushable
    public void flush() {
        b bVar = this.f;
        bVar.h();
        try {
            this.g.flush();
            bVar.k(true);
        } catch (IOException e) {
            throw bVar.j(e);
        } catch (Throwable th) {
            bVar.k(false);
            throw th;
        }
    }

    @Override // b1.x
    public void k(f fVar, long j) {
        if (fVar != null) {
            p0.a.a.a.u0.m.o1.c.o(fVar.g, 0, j);
            while (true) {
                long j2 = 0;
                if (j > 0) {
                    u uVar = fVar.f;
                    if (uVar != null) {
                        while (true) {
                            if (j2 >= ((long) 65536)) {
                                break;
                            }
                            j2 += (long) (uVar.c - uVar.b);
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            uVar = uVar.f;
                            if (uVar == null) {
                                i.e();
                                throw null;
                            }
                        }
                        b bVar = this.f;
                        bVar.h();
                        try {
                            this.g.k(fVar, j2);
                            bVar.k(true);
                            j -= j2;
                        } catch (IOException e) {
                            throw bVar.j(e);
                        } catch (Throwable th) {
                            bVar.k(false);
                            throw th;
                        }
                    } else {
                        i.e();
                        throw null;
                    }
                } else {
                    return;
                }
            }
        } else {
            i.f("source");
            throw null;
        }
    }

    public String toString() {
        StringBuilder s = a.s("AsyncTimeout.sink(");
        s.append(this.g);
        s.append(')');
        return s.toString();
    }
}
