package y0.l0.f;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import n0.z.c.i;
import y0.a;
import y0.f;
import y0.j0;
import y0.l0.c;
import y0.l0.f.k;
import y0.s;

public final class d {
    public k.a a;
    public final k b;
    public g c;
    public boolean d;
    public j0 e;
    public final l f;
    public final h g;
    public final a h;
    public final f i;
    public final s j;

    public d(l lVar, h hVar, a aVar, f fVar, s sVar) {
        if (hVar == null) {
            i.f("connectionPool");
            throw null;
        } else if (fVar == null) {
            i.f("call");
            throw null;
        } else if (sVar != null) {
            this.f = lVar;
            this.g = hVar;
            this.h = aVar;
            this.i = fVar;
            this.j = sVar;
            this.b = new k(aVar, hVar.e, fVar, sVar);
        } else {
            i.f("eventListener");
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:212:0x0382 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x03de  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x03e5  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0401  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x044a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final y0.l0.f.g a(int r17, int r18, int r19, int r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 1167
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.f.d.a(int, int, int, int, boolean):y0.l0.f.g");
    }

    /* JADX INFO: finally extract failed */
    public final g b(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        int i6;
        while (true) {
            g a2 = a(i2, i3, i4, i5, z);
            synchronized (this.g) {
                i6 = a2.k;
            }
            if (i6 == 0) {
                return a2;
            }
            Socket socket = a2.c;
            if (socket != null) {
                z0.i iVar = a2.g;
                if (iVar != null) {
                    boolean z3 = false;
                    if (!socket.isClosed() && !socket.isInputShutdown() && !socket.isOutputShutdown()) {
                        y0.l0.i.f fVar = a2.f;
                        if (fVar != null) {
                            long nanoTime = System.nanoTime();
                            synchronized (fVar) {
                                if (!fVar.l) {
                                    if (fVar.u >= fVar.t || nanoTime < fVar.w) {
                                    }
                                }
                            }
                        } else if (z2) {
                            try {
                                int soTimeout = socket.getSoTimeout();
                                try {
                                    socket.setSoTimeout(1);
                                    boolean z4 = !iVar.x();
                                    socket.setSoTimeout(soTimeout);
                                    z3 = z4;
                                } catch (Throwable th) {
                                    socket.setSoTimeout(soTimeout);
                                    throw th;
                                }
                            } catch (SocketTimeoutException unused) {
                            } catch (IOException unused2) {
                            }
                        }
                        z3 = true;
                    }
                    if (z3) {
                        return a2;
                    }
                    a2.h();
                } else {
                    i.e();
                    throw null;
                }
            } else {
                i.e();
                throw null;
            }
        }
    }

    public final boolean c() {
        synchronized (this.g) {
            boolean z = true;
            if (this.e != null) {
                return true;
            }
            if (d()) {
                g gVar = this.f.g;
                if (gVar != null) {
                    this.e = gVar.q;
                    return true;
                }
                i.e();
                throw null;
            }
            k.a aVar = this.a;
            if (!(aVar != null ? aVar.a() : false) && !this.b.a()) {
                z = false;
            }
            return z;
        }
    }

    public final boolean d() {
        g gVar = this.f.g;
        if (gVar != null) {
            if (gVar == null) {
                i.e();
                throw null;
            } else if (gVar.j == 0) {
                if (gVar == null) {
                    i.e();
                    throw null;
                } else if (c.a(gVar.q.a.a, this.h.a)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e() {
        h hVar = this.g;
        byte[] bArr = c.a;
        synchronized (hVar) {
            this.d = true;
        }
    }
}
