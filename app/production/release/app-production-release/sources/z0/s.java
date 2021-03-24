package z0;

import java.nio.ByteBuffer;
import m0.b.a.a.a;
import n0.z.c.i;

public final class s implements h {
    public final f f = new f();
    public boolean g;
    public final x h;

    public s(x xVar) {
        this.h = xVar;
    }

    @Override // z0.h
    public h C(byte[] bArr) {
        if (bArr == null) {
            i.f("source");
            throw null;
        } else if (!this.g) {
            this.f.j0(bArr);
            F();
            return this;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // z0.h
    public h E(j jVar) {
        if (jVar == null) {
            i.f("byteString");
            throw null;
        } else if (!this.g) {
            this.f.i0(jVar);
            F();
            return this;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // z0.h
    public h F() {
        if (!this.g) {
            long V = this.f.V();
            if (V > 0) {
                this.h.k(this.f, V);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // z0.h
    public h O(String str) {
        if (str == null) {
            i.f("string");
            throw null;
        } else if (!this.g) {
            this.f.q0(str);
            return F();
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // z0.h
    public h P(long j) {
        if (!this.g) {
            this.f.P(j);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // z0.h
    public f c() {
        return this.f;
    }

    @Override // java.io.Closeable, z0.x, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        if (!this.g) {
            Throwable th = null;
            try {
                f fVar = this.f;
                long j = fVar.g;
                if (j > 0) {
                    this.h.k(fVar, j);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.h.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.g = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // z0.x
    public a0 d() {
        return this.h.d();
    }

    @Override // z0.h
    public h e(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            i.f("source");
            throw null;
        } else if (!this.g) {
            this.f.k0(bArr, i, i2);
            F();
            return this;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // z0.h, z0.x, java.io.Flushable
    public void flush() {
        if (!this.g) {
            f fVar = this.f;
            long j = fVar.g;
            if (j > 0) {
                this.h.k(fVar, j);
            }
            this.h.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public boolean isOpen() {
        return !this.g;
    }

    @Override // z0.x
    public void k(f fVar, long j) {
        if (fVar == null) {
            i.f("source");
            throw null;
        } else if (!this.g) {
            this.f.k(fVar, j);
            F();
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // z0.h
    public long n(z zVar) {
        long j = 0;
        while (true) {
            long H = ((p) zVar).H(this.f, (long) 8192);
            if (H == -1) {
                return j;
            }
            j += H;
            F();
        }
    }

    @Override // z0.h
    public h o(long j) {
        if (!this.g) {
            this.f.o(j);
            return F();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // z0.h
    public h q(int i) {
        if (!this.g) {
            this.f.p0(i);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // z0.h
    public h s(int i) {
        if (!this.g) {
            this.f.o0(i);
            return F();
        }
        throw new IllegalStateException("closed".toString());
    }

    public String toString() {
        StringBuilder s = a.s("buffer(");
        s.append(this.h);
        s.append(')');
        return s.toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            i.f("source");
            throw null;
        } else if (!this.g) {
            int write = this.f.write(byteBuffer);
            F();
            return write;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // z0.h
    public h y(int i) {
        if (!this.g) {
            this.f.l0(i);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }
}
