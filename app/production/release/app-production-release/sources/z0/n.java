package z0;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import m0.b.a.a.a;
import n0.z.c.i;

public final class n implements z {
    public byte f;
    public final t g;
    public final Inflater h;
    public final o i;
    public final CRC32 j;

    public n(z zVar) {
        if (zVar != null) {
            t tVar = new t(zVar);
            this.g = tVar;
            Inflater inflater = new Inflater(true);
            this.h = inflater;
            this.i = new o(tVar, inflater);
            this.j = new CRC32();
            return;
        }
        i.f("source");
        throw null;
    }

    @Override // z0.z
    public long H(f fVar, long j2) {
        long j3;
        if (fVar != null) {
            boolean z = false;
            int i2 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
            if (!(i2 >= 0)) {
                throw new IllegalArgumentException(a.e("byteCount < 0: ", j2).toString());
            } else if (i2 == 0) {
                return 0;
            } else {
                if (this.f == 0) {
                    this.g.M(10);
                    byte X = this.g.f.X(3);
                    boolean z2 = ((X >> 1) & 1) == 1;
                    if (z2) {
                        f(this.g.f, 0, 10);
                    }
                    t tVar = this.g;
                    tVar.M(2);
                    a("ID1ID2", 8075, tVar.f.readShort());
                    this.g.b(8);
                    if (((X >> 2) & 1) == 1) {
                        this.g.M(2);
                        if (z2) {
                            f(this.g.f, 0, 2);
                        }
                        long d0 = (long) this.g.f.d0();
                        this.g.M(d0);
                        if (z2) {
                            j3 = d0;
                            f(this.g.f, 0, d0);
                        } else {
                            j3 = d0;
                        }
                        this.g.b(j3);
                    }
                    if (((X >> 3) & 1) == 1) {
                        long a = this.g.a((byte) 0, 0, RecyclerView.FOREVER_NS);
                        if (a != -1) {
                            if (z2) {
                                f(this.g.f, 0, a + 1);
                            }
                            this.g.b(a + 1);
                        } else {
                            throw new EOFException();
                        }
                    }
                    if (((X >> 4) & 1) == 1) {
                        z = true;
                    }
                    if (z) {
                        long a2 = this.g.a((byte) 0, 0, RecyclerView.FOREVER_NS);
                        if (a2 != -1) {
                            if (z2) {
                                f(this.g.f, 0, a2 + 1);
                            }
                            this.g.b(a2 + 1);
                        } else {
                            throw new EOFException();
                        }
                    }
                    if (z2) {
                        t tVar2 = this.g;
                        tVar2.M(2);
                        a("FHCRC", tVar2.f.d0(), (short) ((int) this.j.getValue()));
                        this.j.reset();
                    }
                    this.f = 1;
                }
                if (this.f == 1) {
                    long j4 = fVar.g;
                    long H = this.i.H(fVar, j2);
                    if (H != -1) {
                        f(fVar, j4, H);
                        return H;
                    }
                    this.f = 2;
                }
                if (this.f == 2) {
                    a("CRC", this.g.h(), (int) this.j.getValue());
                    a("ISIZE", this.g.h(), (int) this.h.getBytesWritten());
                    this.f = 3;
                    if (!this.g.x()) {
                        throw new IOException("gzip finished without exhausting source");
                    }
                }
                return -1;
            }
        } else {
            i.f("sink");
            throw null;
        }
    }

    public final void a(String str, int i2, int i3) {
        if (i3 != i2) {
            String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i3), Integer.valueOf(i2)}, 3));
            i.b(format, "java.lang.String.format(this, *args)");
            throw new IOException(format);
        }
    }

    @Override // java.io.Closeable, z0.z, java.lang.AutoCloseable
    public void close() {
        this.i.close();
    }

    @Override // z0.z
    public a0 d() {
        return this.g.d();
    }

    public final void f(f fVar, long j2, long j3) {
        u uVar = fVar.f;
        if (uVar != null) {
            do {
                int i2 = uVar.c;
                int i3 = uVar.b;
                if (j2 >= ((long) (i2 - i3))) {
                    j2 -= (long) (i2 - i3);
                    uVar = uVar.f;
                } else {
                    while (j3 > 0) {
                        int i4 = (int) (((long) uVar.b) + j2);
                        int min = (int) Math.min((long) (uVar.c - i4), j3);
                        this.j.update(uVar.a, i4, min);
                        j3 -= (long) min;
                        uVar = uVar.f;
                        if (uVar != null) {
                            j2 = 0;
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                    return;
                }
            } while (uVar != null);
            i.e();
            throw null;
        }
        i.e();
        throw null;
    }
}
