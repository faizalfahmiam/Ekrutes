package z0;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import n0.a.a.a.u0.m.o1.c;
import n0.z.c.i;

public final class t implements i {
    public final f f = new f();
    public boolean g;
    public final z h;

    public t(z zVar) {
        this.h = zVar;
    }

    @Override // z0.z
    public long H(f fVar, long j) {
        if (fVar != null) {
            if (!(j >= 0)) {
                throw new IllegalArgumentException(m0.b.a.a.a.e("byteCount < 0: ", j).toString());
            } else if (!this.g) {
                f fVar2 = this.f;
                if (fVar2.g == 0 && this.h.H(fVar2, (long) 8192) == -1) {
                    return -1;
                }
                return this.f.H(fVar, Math.min(j, this.f.g));
            } else {
                throw new IllegalStateException("closed".toString());
            }
        } else {
            i.f("sink");
            throw null;
        }
    }

    @Override // z0.i
    public String I(long j) {
        if (j >= 0) {
            long j2 = j == RecyclerView.FOREVER_NS ? Long.MAX_VALUE : j + 1;
            byte b = (byte) 10;
            long a2 = a(b, 0, j2);
            if (a2 != -1) {
                return z0.b0.a.a(this.f, a2);
            }
            if (j2 < RecyclerView.FOREVER_NS && r(j2) && this.f.X(j2 - 1) == ((byte) 13) && r(1 + j2) && this.f.X(j2) == b) {
                return z0.b0.a.a(this.f, j2);
            }
            f fVar = new f();
            f fVar2 = this.f;
            fVar2.W(fVar, 0, Math.min((long) 32, fVar2.g));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f.g, j) + " content=" + fVar.b0().n() + "…");
        }
        throw new IllegalArgumentException(m0.b.a.a.a.e("limit < 0: ", j).toString());
    }

    @Override // z0.i
    public long J(x xVar) {
        f fVar;
        long j = 0;
        while (true) {
            int i = (this.h.H(this.f, (long) 8192) > -1 ? 1 : (this.h.H(this.f, (long) 8192) == -1 ? 0 : -1));
            fVar = this.f;
            if (i == 0) {
                break;
            }
            long V = fVar.V();
            if (V > 0) {
                j += V;
                xVar.k(this.f, V);
            }
        }
        long j2 = fVar.g;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        xVar.k(fVar, j2);
        return j3;
    }

    @Override // z0.i
    public void M(long j) {
        if (!r(j)) {
            throw new EOFException();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    @Override // z0.i
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long Q() {
        /*
        // Method dump skipped, instructions count: 105
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.t.Q():long");
    }

    @Override // z0.i
    public String R(Charset charset) {
        this.f.n(this.h);
        return this.f.R(charset);
    }

    @Override // z0.i
    public InputStream S() {
        return new a(this);
    }

    @Override // z0.i
    public int T(q qVar) {
        if (qVar == null) {
            i.f("options");
            throw null;
        } else if (!this.g) {
            while (true) {
                int b = z0.b0.a.b(this.f, qVar, true);
                if (b == -2) {
                    if (this.h.H(this.f, (long) 8192) == -1) {
                        break;
                    }
                } else if (b != -1) {
                    this.f.b((long) qVar.f[b].m());
                    return b;
                }
            }
            return -1;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    public long a(byte b, long j, long j2) {
        boolean z = true;
        if (!this.g) {
            if (0 > j || j2 < j) {
                z = false;
            }
            if (z) {
                while (j < j2) {
                    long Y = this.f.Y(b, j, j2);
                    if (Y != -1) {
                        return Y;
                    }
                    f fVar = this.f;
                    long j3 = fVar.g;
                    if (j3 >= j2 || this.h.H(fVar, (long) 8192) == -1) {
                        return -1;
                    }
                    j = Math.max(j, j3);
                }
                return -1;
            }
            throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // z0.i
    public void b(long j) {
        if (!this.g) {
            while (j > 0) {
                f fVar = this.f;
                if (fVar.g == 0 && this.h.H(fVar, (long) 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f.g);
                this.f.b(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // z0.i
    public f c() {
        return this.f;
    }

    @Override // java.io.Closeable, z0.z, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        if (!this.g) {
            this.g = true;
            this.h.close();
            f fVar = this.f;
            fVar.b(fVar.g);
        }
    }

    @Override // z0.z
    public a0 d() {
        return this.h.d();
    }

    public boolean f(long j, j jVar) {
        if (jVar != null) {
            int m = jVar.m();
            if (!this.g) {
                if (j >= 0 && m >= 0 && jVar.m() - 0 >= m) {
                    for (int i = 0; i < m; i++) {
                        long j2 = ((long) i) + j;
                        if (r(1 + j2) && this.f.X(j2) == jVar.t(0 + i)) {
                        }
                    }
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("closed".toString());
        }
        i.f("bytes");
        throw null;
    }

    public long g() {
        int i;
        M(1);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!r(j2)) {
                break;
            }
            byte X = this.f.X(j);
            if ((X >= ((byte) 48) && X <= ((byte) 57)) || (j == 0 && X == ((byte) 45))) {
                j = j2;
            } else if (i == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9] or '-' character but was 0x");
                c.p(16);
                c.p(16);
                String num = Integer.toString(X, 16);
                i.b(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                sb.append(num);
                throw new NumberFormatException(sb.toString());
            }
        }
        return this.f.c0();
    }

    public int h() {
        M(4);
        int readInt = this.f.readInt();
        return ((readInt & 255) << 24) | ((-16777216 & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    public boolean isOpen() {
        return !this.g;
    }

    @Override // z0.i
    public j p(long j) {
        if (r(j)) {
            return this.f.p(j);
        }
        throw new EOFException();
    }

    @Override // z0.i
    public boolean r(long j) {
        f fVar;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(m0.b.a.a.a.e("byteCount < 0: ", j).toString());
        } else if (!this.g) {
            do {
                fVar = this.f;
                if (fVar.g >= j) {
                    return true;
                }
            } while (this.h.H(fVar, (long) 8192) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            f fVar = this.f;
            if (fVar.g == 0 && this.h.H(fVar, (long) 8192) == -1) {
                return -1;
            }
            return this.f.read(byteBuffer);
        }
        i.f("sink");
        throw null;
    }

    @Override // z0.i
    public byte readByte() {
        M(1);
        return this.f.readByte();
    }

    @Override // z0.i
    public int readInt() {
        M(4);
        return this.f.readInt();
    }

    @Override // z0.i
    public short readShort() {
        M(2);
        return this.f.readShort();
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("buffer(");
        s.append(this.h);
        s.append(')');
        return s.toString();
    }

    @Override // z0.i
    public String v() {
        return I(RecyclerView.FOREVER_NS);
    }

    @Override // z0.i
    public boolean x() {
        if (!this.g) {
            return this.f.x() && this.h.H(this.f, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // z0.i
    public byte[] z(long j) {
        if (r(j)) {
            return this.f.z(j);
        }
        throw new EOFException();
    }

    public static final class a extends InputStream {
        public final /* synthetic */ t f;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(t tVar) {
            this.f = tVar;
        }

        @Override // java.io.InputStream
        public int available() {
            t tVar = this.f;
            if (!tVar.g) {
                return (int) Math.min(tVar.f.g, (long) Integer.MAX_VALUE);
            }
            throw new IOException("closed");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
        public void close() {
            this.f.close();
        }

        @Override // java.io.InputStream
        public int read() {
            t tVar = this.f;
            if (!tVar.g) {
                f fVar = tVar.f;
                if (fVar.g == 0 && tVar.h.H(fVar, (long) 8192) == -1) {
                    return -1;
                }
                return this.f.f.readByte() & 255;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return this.f + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (bArr == null) {
                i.f("data");
                throw null;
            } else if (!this.f.g) {
                c.o((long) bArr.length, (long) i, (long) i2);
                t tVar = this.f;
                f fVar = tVar.f;
                if (fVar.g == 0 && tVar.h.H(fVar, (long) 8192) == -1) {
                    return -1;
                }
                return this.f.f.Z(bArr, i, i2);
            } else {
                throw new IOException("closed");
            }
        }
    }
}
