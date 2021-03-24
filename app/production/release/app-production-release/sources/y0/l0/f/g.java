package y0.l0.f;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import n0.a.a.a.u0.m.o1.c;
import n0.q;
import y0.a;
import y0.a0;
import y0.b0;
import y0.j;
import y0.j0;
import y0.l0.g.d;
import y0.l0.i.b;
import y0.l0.i.e;
import y0.l0.i.f;
import y0.l0.i.m;
import y0.l0.i.o;
import y0.l0.i.p;
import y0.l0.i.t;
import y0.l0.k.g;
import y0.s;
import y0.u;
import y0.w;
import y0.x;
import z0.h;
import z0.i;

public final class g extends f.c implements j {
    public Socket b;
    public Socket c;
    public u d;
    public b0 e;
    public f f;
    public i g;
    public h h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public int m;
    public final List<Reference<l>> n;
    public long o;
    public final h p;
    public final j0 q;

    public g(h hVar, j0 j0Var) {
        if (hVar == null) {
            n0.z.c.i.f("connectionPool");
            throw null;
        } else if (j0Var != null) {
            this.p = hVar;
            this.q = j0Var;
            this.m = 1;
            this.n = new ArrayList();
            this.o = RecyclerView.FOREVER_NS;
        } else {
            n0.z.c.i.f("route");
            throw null;
        }
    }

    @Override // y0.l0.i.f.c
    public void a(f fVar, t tVar) {
        if (fVar == null) {
            n0.z.c.i.f("connection");
            throw null;
        } else if (tVar != null) {
            synchronized (this.p) {
                this.m = (tVar.a & 16) != 0 ? tVar.b[4] : Integer.MAX_VALUE;
            }
        } else {
            n0.z.c.i.f("settings");
            throw null;
        }
    }

    @Override // y0.l0.i.f.c
    public void b(o oVar) {
        if (oVar != null) {
            oVar.c(b.k, null);
        } else {
            n0.z.c.i.f("stream");
            throw null;
        }
    }

    public final void c(int i2, int i3, y0.f fVar, s sVar) {
        Socket socket;
        int i4;
        j0 j0Var = this.q;
        Proxy proxy = j0Var.b;
        a aVar = j0Var.a;
        Proxy.Type type = proxy.type();
        if (type != null && ((i4 = e.a[type.ordinal()]) == 1 || i4 == 2)) {
            socket = aVar.e.createSocket();
            if (socket == null) {
                n0.z.c.i.e();
                throw null;
            }
        } else {
            socket = new Socket(proxy);
        }
        this.b = socket;
        InetSocketAddress inetSocketAddress = this.q.c;
        Objects.requireNonNull(sVar);
        if (fVar == null) {
            n0.z.c.i.f("call");
            throw null;
        } else if (inetSocketAddress != null) {
            socket.setSoTimeout(i3);
            try {
                g.a aVar2 = y0.l0.k.g.c;
                y0.l0.k.g.a.g(socket, this.q.c, i2);
                try {
                    this.g = c.l(c.m0(socket));
                    this.h = c.k(c.j0(socket));
                } catch (NullPointerException e2) {
                    if (n0.z.c.i.a(e2.getMessage(), "throw with null exception")) {
                        throw new IOException(e2);
                    }
                }
            } catch (ConnectException e3) {
                StringBuilder s = m0.b.a.a.a.s("Failed to connect to ");
                s.append(this.q.c);
                ConnectException connectException = new ConnectException(s.toString());
                connectException.initCause(e3);
                throw connectException;
            }
        } else {
            n0.z.c.i.f("inetSocketAddress");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable, y0.a0, y0.l0.f.g] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(int r27, int r28, int r29, y0.f r30, y0.s r31) {
        /*
        // Method dump skipped, instructions count: 395
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.f.g.d(int, int, int, y0.f, y0.s):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:83:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(y0.l0.f.b r12, int r13, y0.f r14, y0.s r15) {
        /*
        // Method dump skipped, instructions count: 501
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.f.g.e(y0.l0.f.b, int, y0.f, y0.s):void");
    }

    public final boolean f() {
        return this.f != null;
    }

    public final d g(a0 a0Var, x.a aVar) {
        Socket socket = this.c;
        if (socket != null) {
            i iVar = this.g;
            if (iVar != null) {
                h hVar = this.h;
                if (hVar != null) {
                    f fVar = this.f;
                    if (fVar != null) {
                        return new m(a0Var, this, aVar, fVar);
                    }
                    socket.setSoTimeout(aVar.a());
                    z0.a0 d2 = iVar.d();
                    long a = (long) aVar.a();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    d2.g(a, timeUnit);
                    hVar.d().g((long) aVar.b(), timeUnit);
                    return new y0.l0.h.a(a0Var, this, iVar, hVar);
                }
                n0.z.c.i.e();
                throw null;
            }
            n0.z.c.i.e();
            throw null;
        }
        n0.z.c.i.e();
        throw null;
    }

    public final void h() {
        h hVar = this.p;
        byte[] bArr = y0.l0.c.a;
        synchronized (hVar) {
            this.i = true;
        }
    }

    public b0 i() {
        b0 b0Var = this.e;
        if (b0Var != null) {
            return b0Var;
        }
        n0.z.c.i.e();
        throw null;
    }

    public Socket j() {
        Socket socket = this.c;
        if (socket != null) {
            return socket;
        }
        n0.z.c.i.e();
        throw null;
    }

    public final void k(int i2) {
        Socket socket = this.c;
        if (socket != null) {
            i iVar = this.g;
            if (iVar != null) {
                h hVar = this.h;
                if (hVar != null) {
                    socket.setSoTimeout(0);
                    f.b bVar = new f.b(true, y0.l0.e.c.h);
                    String str = this.q.a.a.e;
                    if (str != null) {
                        bVar.a = socket;
                        bVar.b = m0.b.a.a.a.h("OkHttp ", str);
                        bVar.c = iVar;
                        bVar.d = hVar;
                        bVar.e = this;
                        bVar.g = i2;
                        f fVar = new f(bVar);
                        this.f = fVar;
                        f fVar2 = f.I;
                        t tVar = f.H;
                        this.m = (tVar.a & 16) != 0 ? tVar.b[4] : Integer.MAX_VALUE;
                        p pVar = fVar.E;
                        synchronized (pVar) {
                            if (pVar.h) {
                                throw new IOException("closed");
                            } else if (pVar.k) {
                                Logger logger = p.l;
                                if (logger.isLoggable(Level.FINE)) {
                                    logger.fine(y0.l0.c.i(">> CONNECTION " + e.a.n(), new Object[0]));
                                }
                                pVar.j.E(e.a);
                                pVar.j.flush();
                            }
                        }
                        p pVar2 = fVar.E;
                        t tVar2 = fVar.x;
                        synchronized (pVar2) {
                            if (tVar2 == null) {
                                n0.z.c.i.f("settings");
                                throw null;
                            } else if (!pVar2.h) {
                                pVar2.g(0, Integer.bitCount(tVar2.a) * 6, 4, 0);
                                int i3 = 0;
                                while (i3 < 10) {
                                    if (((1 << i3) & tVar2.a) != 0) {
                                        pVar2.j.q(i3 != 4 ? i3 != 7 ? i3 : 4 : 3);
                                        pVar2.j.s(tVar2.b[i3]);
                                    }
                                    i3++;
                                }
                                pVar2.j.flush();
                            } else {
                                throw new IOException("closed");
                            }
                        }
                        int a = fVar.x.a();
                        if (a != 65535) {
                            fVar.E.D(0, (long) (a - 65535));
                        }
                        new Thread(fVar.F, fVar.i).start();
                        return;
                    }
                    n0.z.c.i.f("peerName");
                    throw null;
                }
                n0.z.c.i.e();
                throw null;
            }
            n0.z.c.i.e();
            throw null;
        }
        n0.z.c.i.e();
        throw null;
    }

    public final boolean l(w wVar) {
        if (wVar != null) {
            w wVar2 = this.q.a.a;
            if (wVar.f != wVar2.f) {
                return false;
            }
            if (n0.z.c.i.a(wVar.e, wVar2.e)) {
                return true;
            }
            u uVar = this.d;
            if (uVar == null) {
                return false;
            }
            y0.l0.m.d dVar = y0.l0.m.d.a;
            String str = wVar.e;
            if (uVar != null) {
                Certificate certificate = uVar.b().get(0);
                if (certificate == null) {
                    throw new q("null cannot be cast to non-null type java.security.cert.X509Certificate");
                } else if (dVar.b(str, (X509Certificate) certificate)) {
                    return true;
                } else {
                    return false;
                }
            } else {
                n0.z.c.i.e();
                throw null;
            }
        } else {
            n0.z.c.i.f("url");
            throw null;
        }
    }

    public String toString() {
        Object obj;
        StringBuilder s = m0.b.a.a.a.s("Connection{");
        s.append(this.q.a.a.e);
        s.append(':');
        s.append(this.q.a.a.f);
        s.append(',');
        s.append(" proxy=");
        s.append(this.q.b);
        s.append(" hostAddress=");
        s.append(this.q.c);
        s.append(" cipherSuite=");
        u uVar = this.d;
        if (uVar == null || (obj = uVar.c) == null) {
            obj = "none";
        }
        s.append(obj);
        s.append(" protocol=");
        s.append(this.e);
        s.append('}');
        return s.toString();
    }
}
