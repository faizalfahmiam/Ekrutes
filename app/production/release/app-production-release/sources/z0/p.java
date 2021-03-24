package z0;

import java.io.IOException;
import java.io.InputStream;
import m0.b.a.a.a;
import n0.a.a.a.u0.m.o1.c;
import n0.z.c.i;

public final class p implements z {
    public final InputStream f;
    public final a0 g;

    public p(InputStream inputStream, a0 a0Var) {
        this.f = inputStream;
        this.g = a0Var;
    }

    @Override // z0.z
    public long H(f fVar, long j) {
        if (fVar != null) {
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i == 0) {
                return 0;
            }
            if (i >= 0) {
                try {
                    this.g.f();
                    u h0 = fVar.h0(1);
                    int read = this.f.read(h0.a, h0.c, (int) Math.min(j, (long) (8192 - h0.c)));
                    if (read == -1) {
                        return -1;
                    }
                    h0.c += read;
                    long j2 = (long) read;
                    fVar.g += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (c.O(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            } else {
                throw new IllegalArgumentException(a.e("byteCount < 0: ", j).toString());
            }
        } else {
            i.f("sink");
            throw null;
        }
    }

    @Override // java.io.Closeable, z0.z, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    @Override // z0.z
    public a0 d() {
        return this.g;
    }

    public String toString() {
        StringBuilder s = a.s("source(");
        s.append(this.f);
        s.append(')');
        return s.toString();
    }
}
