package a1.l0.i;

import a1.l0.c;
import a1.l0.i.d;
import b1.f;
import b1.h;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import o0.b.a.a.a;
import p0.z.c.i;

public final class p implements Closeable {
    public static final Logger l = Logger.getLogger(e.class.getName());
    public final f f;
    public int g = 16384;
    public boolean h;
    public final d.b i;
    public final h j;
    public final boolean k;

    public p(h hVar, boolean z) {
        this.j = hVar;
        this.k = z;
        f fVar = new f();
        this.f = fVar;
        this.i = new d.b(0, false, fVar, 3);
    }

    public final synchronized void D(int i2, long j2) {
        if (!this.h) {
            if (j2 != 0 && j2 <= 2147483647L) {
                g(i2, 4, 8, 0);
                this.j.s((int) j2);
                this.j.flush();
            } else {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j2).toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final void N(int i2, long j2) {
        while (j2 > 0) {
            long min = Math.min((long) this.g, j2);
            j2 -= min;
            g(i2, (int) min, 9, j2 == 0 ? 4 : 0);
            this.j.k(this.f, min);
        }
    }

    public final synchronized void a(t tVar) {
        if (tVar == null) {
            i.f("peerSettings");
            throw null;
        } else if (!this.h) {
            int i2 = this.g;
            int i3 = tVar.a;
            if ((i3 & 32) != 0) {
                i2 = tVar.b[5];
            }
            this.g = i2;
            int i4 = i3 & 2;
            int i5 = -1;
            if ((i4 != 0 ? tVar.b[1] : -1) != -1) {
                d.b bVar = this.i;
                if (i4 != 0) {
                    i5 = tVar.b[1];
                }
                bVar.h = i5;
                int min = Math.min(i5, 16384);
                int i6 = bVar.c;
                if (i6 != min) {
                    if (min < i6) {
                        bVar.a = Math.min(bVar.a, min);
                    }
                    bVar.b = true;
                    bVar.c = min;
                    int i7 = bVar.g;
                    if (min < i7) {
                        if (min == 0) {
                            bVar.a();
                        } else {
                            bVar.b(i7 - min);
                        }
                    }
                }
            }
            g(0, 0, 4, 1);
            this.j.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.h = true;
        this.j.close();
    }

    public final synchronized void f(boolean z, int i2, f fVar, int i3) {
        if (!this.h) {
            g(i2, i3, 0, z ? 1 : 0);
            if (i3 > 0) {
                h hVar = this.j;
                if (fVar != null) {
                    hVar.k(fVar, (long) i3);
                } else {
                    i.e();
                    throw null;
                }
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void flush() {
        if (!this.h) {
            this.j.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void g(int i2, int i3, int i4, int i5) {
        Logger logger = l;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.e.a(false, i2, i3, i4, i5));
        }
        boolean z = true;
        if (i3 <= this.g) {
            if ((((int) 2147483648L) & i2) != 0) {
                z = false;
            }
            if (z) {
                h hVar = this.j;
                byte[] bArr = c.a;
                if (hVar != null) {
                    hVar.y((i3 >>> 16) & 255);
                    hVar.y((i3 >>> 8) & 255);
                    hVar.y(i3 & 255);
                    this.j.y(i4 & 255);
                    this.j.y(i5 & 255);
                    this.j.s(i2 & Integer.MAX_VALUE);
                    return;
                }
                i.f("$this$writeMedium");
                throw null;
            }
            throw new IllegalArgumentException(a.c("reserved bit set: ", i2).toString());
        }
        StringBuilder s = a.s("FRAME_SIZE_ERROR length > ");
        s.append(this.g);
        s.append(": ");
        s.append(i3);
        throw new IllegalArgumentException(s.toString().toString());
    }

    public final synchronized void h(int i2, b bVar, byte[] bArr) {
        if (!this.h) {
            boolean z = false;
            if (bVar.f != -1) {
                g(0, bArr.length + 8, 7, 0);
                this.j.s(i2);
                this.j.s(bVar.f);
                if (bArr.length == 0) {
                    z = true;
                }
                if (!z) {
                    this.j.C(bArr);
                }
                this.j.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void i(boolean z, int i2, List<c> list) {
        if (list == null) {
            i.f("headerBlock");
            throw null;
        } else if (!this.h) {
            this.i.e(list);
            long j2 = this.f.g;
            long min = Math.min((long) this.g, j2);
            int i3 = (j2 > min ? 1 : (j2 == min ? 0 : -1));
            int i4 = i3 == 0 ? 4 : 0;
            if (z) {
                i4 |= 1;
            }
            g(i2, (int) min, 1, i4);
            this.j.k(this.f, min);
            if (i3 > 0) {
                N(i2, j2 - min);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void l(boolean z, int i2, int i3) {
        if (!this.h) {
            g(0, 8, 6, z ? 1 : 0);
            this.j.s(i2);
            this.j.s(i3);
            this.j.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void u(int i2, b bVar) {
        if (!this.h) {
            if (bVar.f != -1) {
                g(i2, 4, 3, 0);
                this.j.s(bVar.f);
                this.j.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }
}
