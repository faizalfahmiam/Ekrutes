package z0;

import java.io.OutputStream;
import m0.b.a.a.a;
import n0.a.a.a.u0.m.o1.c;
import n0.z.c.i;

public final class r implements x {
    public final OutputStream f;
    public final a0 g;

    public r(OutputStream outputStream, a0 a0Var) {
        this.f = outputStream;
        this.g = a0Var;
    }

    @Override // java.io.Closeable, z0.x, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    @Override // z0.x
    public a0 d() {
        return this.g;
    }

    @Override // z0.x, java.io.Flushable
    public void flush() {
        this.f.flush();
    }

    @Override // z0.x
    public void k(f fVar, long j) {
        if (fVar != null) {
            c.o(fVar.g, 0, j);
            while (j > 0) {
                this.g.f();
                u uVar = fVar.f;
                if (uVar != null) {
                    int min = (int) Math.min(j, (long) (uVar.c - uVar.b));
                    this.f.write(uVar.a, uVar.b, min);
                    int i = uVar.b + min;
                    uVar.b = i;
                    long j2 = (long) min;
                    j -= j2;
                    fVar.g -= j2;
                    if (i == uVar.c) {
                        fVar.f = uVar.a();
                        v.c.a(uVar);
                    }
                } else {
                    i.e();
                    throw null;
                }
            }
            return;
        }
        i.f("source");
        throw null;
    }

    public String toString() {
        StringBuilder s = a.s("sink(");
        s.append(this.f);
        s.append(')');
        return s.toString();
    }
}
