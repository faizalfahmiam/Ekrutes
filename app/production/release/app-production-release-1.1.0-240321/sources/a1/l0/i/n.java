package a1.l0.i;

import a1.l0.c;
import a1.l0.i.d;
import b1.a0;
import b1.f;
import b1.i;
import b1.j;
import b1.z;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class n implements Closeable {
    public static final Logger j;
    public static final n k = null;
    public final a f;
    public final d.a g;
    public final i h;
    public final boolean i;

    public static final class a implements z {
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public final i k;

        public a(i iVar) {
            this.k = iVar;
        }

        @Override // b1.z
        public long H(f fVar, long j2) {
            int i2;
            int readInt;
            if (fVar != null) {
                do {
                    int i3 = this.i;
                    if (i3 == 0) {
                        this.k.b((long) this.j);
                        this.j = 0;
                        if ((this.g & 4) != 0) {
                            return -1;
                        }
                        i2 = this.h;
                        int s = c.s(this.k);
                        this.i = s;
                        this.f = s;
                        int readByte = this.k.readByte() & 255;
                        this.g = this.k.readByte() & 255;
                        n nVar = n.k;
                        Logger logger = n.j;
                        if (logger.isLoggable(Level.FINE)) {
                            logger.fine(e.e.a(true, this.h, this.f, readByte, this.g));
                        }
                        readInt = this.k.readInt() & Integer.MAX_VALUE;
                        this.h = readInt;
                        if (readByte != 9) {
                            throw new IOException(readByte + " != TYPE_CONTINUATION");
                        }
                    } else {
                        long H = this.k.H(fVar, Math.min(j2, (long) i3));
                        if (H == -1) {
                            return -1;
                        }
                        this.i -= (int) H;
                        return H;
                    }
                } while (readInt == i2);
                throw new IOException("TYPE_CONTINUATION streamId changed");
            }
            p0.z.c.i.f("sink");
            throw null;
        }

        @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // b1.z
        public a0 d() {
            return this.k.d();
        }
    }

    public interface b {
        void a();

        void b(boolean z, t tVar);

        void c(boolean z, int i, i iVar, int i2);

        void d(boolean z, int i, int i2);

        void e(int i, int i2, int i3, boolean z);

        void f(int i, b bVar);

        void g(boolean z, int i, int i2, List<c> list);

        void h(int i, long j);

        void i(int i, int i2, List<c> list);

        void j(int i, b bVar, j jVar);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        p0.z.c.i.b(logger, "Logger.getLogger(Http2::class.java.name)");
        j = logger;
    }

    public n(i iVar, boolean z) {
        this.h = iVar;
        this.i = z;
        a aVar = new a(iVar);
        this.f = aVar;
        this.g = new d.a(aVar, 4096, 0, 4);
    }

    public final boolean a(boolean z, b bVar) {
        int readInt;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        int i4 = 0;
        try {
            this.h.M(9);
            int s = c.s(this.h);
            if (s <= 16384) {
                int readByte = this.h.readByte() & 255;
                if (!z || readByte == 4) {
                    int readByte2 = this.h.readByte() & 255;
                    int readInt2 = this.h.readInt() & Integer.MAX_VALUE;
                    Logger logger = j;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(e.e.a(true, readInt2, s, readByte, readByte2));
                    }
                    b bVar2 = null;
                    switch (readByte) {
                        case 0:
                            if (readInt2 != 0) {
                                boolean z3 = (readByte2 & 1) != 0;
                                if (!((readByte2 & 32) != 0)) {
                                    int i5 = readByte2 & 8;
                                    if (i5 != 0) {
                                        byte readByte3 = this.h.readByte();
                                        byte[] bArr = c.a;
                                        i2 = readByte3 & 255;
                                    }
                                    if (i5 != 0) {
                                        s--;
                                    }
                                    if (i2 <= s) {
                                        bVar.c(z3, readInt2, this.h, s - i2);
                                        this.h.b((long) i2);
                                        break;
                                    } else {
                                        throw new IOException(o0.b.a.a.a.d("PROTOCOL_ERROR padding ", i2, " > remaining length ", s));
                                    }
                                } else {
                                    throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                                }
                            } else {
                                throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                            }
                        case 1:
                            if (readInt2 != 0) {
                                boolean z4 = (readByte2 & 1) != 0;
                                int i6 = readByte2 & 8;
                                if (i6 != 0) {
                                    byte readByte4 = this.h.readByte();
                                    byte[] bArr2 = c.a;
                                    i4 = readByte4 & 255;
                                }
                                if ((readByte2 & 32) != 0) {
                                    h(bVar, readInt2);
                                    s -= 5;
                                }
                                if (i6 != 0) {
                                    s--;
                                }
                                if (i4 <= s) {
                                    bVar.g(z4, readInt2, -1, g(s - i4, i4, readByte2, readInt2));
                                    break;
                                } else {
                                    throw new IOException(o0.b.a.a.a.d("PROTOCOL_ERROR padding ", i4, " > remaining length ", s));
                                }
                            } else {
                                throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                            }
                        case 2:
                            if (s != 5) {
                                throw new IOException("TYPE_PRIORITY length: " + s + " != 5");
                            } else if (readInt2 != 0) {
                                h(bVar, readInt2);
                                break;
                            } else {
                                throw new IOException("TYPE_PRIORITY streamId == 0");
                            }
                        case 3:
                            if (s != 4) {
                                throw new IOException("TYPE_RST_STREAM length: " + s + " != 4");
                            } else if (readInt2 != 0) {
                                int readInt3 = this.h.readInt();
                                b[] values = b.values();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < 14) {
                                        b bVar3 = values[i7];
                                        if (bVar3.f == readInt3) {
                                            bVar2 = bVar3;
                                        } else {
                                            i7++;
                                        }
                                    }
                                }
                                if (bVar2 != null) {
                                    bVar.f(readInt2, bVar2);
                                    break;
                                } else {
                                    throw new IOException(o0.b.a.a.a.c("TYPE_RST_STREAM unexpected error code: ", readInt3));
                                }
                            } else {
                                throw new IOException("TYPE_RST_STREAM streamId == 0");
                            }
                        case 4:
                            if (readInt2 != 0) {
                                throw new IOException("TYPE_SETTINGS streamId != 0");
                            } else if ((readByte2 & 1) != 0) {
                                if (s == 0) {
                                    bVar.a();
                                    break;
                                } else {
                                    throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                                }
                            } else if (s % 6 == 0) {
                                t tVar = new t();
                                p0.b0.a c = p0.b0.d.c(p0.b0.d.d(0, s), 6);
                                int i8 = c.f;
                                int i9 = c.g;
                                int i10 = c.h;
                                if (i10 < 0 ? i8 >= i9 : i8 <= i9) {
                                    while (true) {
                                        short readShort = this.h.readShort();
                                        byte[] bArr3 = c.a;
                                        int i11 = readShort & 65535;
                                        readInt = this.h.readInt();
                                        if (i11 != 2) {
                                            if (i11 == 3) {
                                                i11 = 4;
                                            } else if (i11 == 4) {
                                                i11 = 7;
                                                if (readInt < 0) {
                                                    throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                                }
                                            } else if (i11 == 5 && (readInt < 16384 || readInt > 16777215)) {
                                            }
                                        } else if (!(readInt == 0 || readInt == 1)) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                        }
                                        tVar.c(i11, readInt);
                                        if (i8 != i9) {
                                            i8 += i10;
                                        }
                                    }
                                    throw new IOException(o0.b.a.a.a.c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", readInt));
                                }
                                bVar.b(false, tVar);
                                break;
                            } else {
                                throw new IOException(o0.b.a.a.a.c("TYPE_SETTINGS length % 6 != 0: ", s));
                            }
                        case 5:
                            if (readInt2 != 0) {
                                int i12 = readByte2 & 8;
                                if (i12 != 0) {
                                    byte readByte5 = this.h.readByte();
                                    byte[] bArr4 = c.a;
                                    i3 = readByte5 & 255;
                                }
                                int readInt4 = this.h.readInt() & Integer.MAX_VALUE;
                                int i13 = s - 4;
                                if (i12 != 0) {
                                    i13--;
                                }
                                if (i3 <= i13) {
                                    bVar.i(readInt2, readInt4, g(i13 - i3, i3, readByte2, readInt2));
                                    break;
                                } else {
                                    throw new IOException(o0.b.a.a.a.d("PROTOCOL_ERROR padding ", i3, " > remaining length ", i13));
                                }
                            } else {
                                throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                            }
                        case 6:
                            if (s != 8) {
                                throw new IOException(o0.b.a.a.a.c("TYPE_PING length != 8: ", s));
                            } else if (readInt2 == 0) {
                                int readInt5 = this.h.readInt();
                                int readInt6 = this.h.readInt();
                                if ((readByte2 & 1) != 0) {
                                    z2 = true;
                                }
                                bVar.d(z2, readInt5, readInt6);
                                break;
                            } else {
                                throw new IOException("TYPE_PING streamId != 0");
                            }
                        case 7:
                            if (s < 8) {
                                throw new IOException(o0.b.a.a.a.c("TYPE_GOAWAY length < 8: ", s));
                            } else if (readInt2 == 0) {
                                int readInt7 = this.h.readInt();
                                int readInt8 = this.h.readInt();
                                int i14 = s - 8;
                                b[] values2 = b.values();
                                int i15 = 0;
                                while (true) {
                                    if (i15 < 14) {
                                        b bVar4 = values2[i15];
                                        if (bVar4.f == readInt8) {
                                            bVar2 = bVar4;
                                        } else {
                                            i15++;
                                        }
                                    }
                                }
                                if (bVar2 != null) {
                                    j jVar = j.i;
                                    if (i14 > 0) {
                                        jVar = this.h.p((long) i14);
                                    }
                                    bVar.j(readInt7, bVar2, jVar);
                                    break;
                                } else {
                                    throw new IOException(o0.b.a.a.a.c("TYPE_GOAWAY unexpected error code: ", readInt8));
                                }
                            } else {
                                throw new IOException("TYPE_GOAWAY streamId != 0");
                            }
                        case 8:
                            if (s == 4) {
                                int readInt9 = this.h.readInt();
                                byte[] bArr5 = c.a;
                                long j2 = 2147483647L & ((long) readInt9);
                                if (j2 != 0) {
                                    bVar.h(readInt2, j2);
                                    break;
                                } else {
                                    throw new IOException("windowSizeIncrement was 0");
                                }
                            } else {
                                throw new IOException(o0.b.a.a.a.c("TYPE_WINDOW_UPDATE length !=4: ", s));
                            }
                        default:
                            this.h.b((long) s);
                            break;
                    }
                    return true;
                }
                throw new IOException(o0.b.a.a.a.c("Expected a SETTINGS frame but was ", readByte));
            }
            throw new IOException(o0.b.a.a.a.c("FRAME_SIZE_ERROR: ", s));
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.h.close();
    }

    public final void f(b bVar) {
        if (!this.i) {
            i iVar = this.h;
            j jVar = e.a;
            j p = iVar.p((long) jVar.m());
            Logger logger = j;
            if (logger.isLoggable(Level.FINE)) {
                StringBuilder s = o0.b.a.a.a.s("<< CONNECTION ");
                s.append(p.n());
                logger.fine(c.i(s.toString(), new Object[0]));
            }
            if (!p0.z.c.i.a(jVar, p)) {
                StringBuilder s2 = o0.b.a.a.a.s("Expected a connection header but was ");
                s2.append(p.y());
                throw new IOException(s2.toString());
            }
        } else if (!a(true, bVar)) {
            throw new IOException("Required SETTINGS preface not received");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<a1.l0.i.c> g(int r2, int r3, int r4, int r5) {
        /*
        // Method dump skipped, instructions count: 328
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.i.n.g(int, int, int, int):java.util.List");
    }

    public final void h(b bVar, int i2) {
        int readInt = this.h.readInt();
        boolean z = (readInt & ((int) 2147483648L)) != 0;
        byte readByte = this.h.readByte();
        byte[] bArr = c.a;
        bVar.e(i2, readInt & Integer.MAX_VALUE, (readByte & 255) + 1, z);
    }
}
