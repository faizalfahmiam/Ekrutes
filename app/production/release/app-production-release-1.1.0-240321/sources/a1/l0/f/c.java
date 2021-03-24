package a1.l0.f;

import a1.d0;
import a1.e0;
import a1.f;
import a1.g0;
import a1.l0.g.d;
import a1.s;
import b1.k;
import b1.l;
import b1.x;
import b1.z;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Objects;
import p0.z.c.i;

public final class c {
    public boolean a;
    public final l b;
    public final f c;
    public final s d;
    public final d e;
    public final d f;

    public final class a extends k {
        public boolean g;
        public long h;
        public boolean i;
        public final long j;
        public final /* synthetic */ c k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(c cVar, x xVar, long j2) {
            super(xVar);
            if (xVar != null) {
                this.k = cVar;
                this.j = j2;
                return;
            }
            i.f("delegate");
            throw null;
        }

        public final <E extends IOException> E a(E e) {
            if (this.g) {
                return e;
            }
            this.g = true;
            return (E) this.k.a(this.h, false, true, e);
        }

        @Override // b1.k, b1.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.i) {
                this.i = true;
                long j2 = this.j;
                if (j2 == -1 || this.h == j2) {
                    try {
                        this.f.close();
                        a(null);
                    } catch (IOException e) {
                        throw a(e);
                    }
                } else {
                    throw new ProtocolException("unexpected end of stream");
                }
            }
        }

        @Override // b1.k, b1.x, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // b1.k, b1.x
        public void k(b1.f fVar, long j2) {
            if (fVar == null) {
                i.f("source");
                throw null;
            } else if (!this.i) {
                long j3 = this.j;
                if (j3 == -1 || this.h + j2 <= j3) {
                    try {
                        super.k(fVar, j2);
                        this.h += j2;
                    } catch (IOException e) {
                        throw a(e);
                    }
                } else {
                    StringBuilder s = o0.b.a.a.a.s("expected ");
                    s.append(this.j);
                    s.append(" bytes but received ");
                    s.append(this.h + j2);
                    throw new ProtocolException(s.toString());
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }
    }

    public final class b extends l {
        public long g;
        public boolean h;
        public boolean i;
        public boolean j;
        public final long k;
        public final /* synthetic */ c l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(c cVar, z zVar, long j2) {
            super(zVar);
            if (zVar != null) {
                this.l = cVar;
                this.k = j2;
                this.h = true;
                if (j2 == 0) {
                    a(null);
                    return;
                }
                return;
            }
            i.f("delegate");
            throw null;
        }

        @Override // b1.l, b1.z
        public long H(b1.f fVar, long j2) {
            if (fVar == null) {
                i.f("sink");
                throw null;
            } else if (!this.j) {
                try {
                    long H = this.f.H(fVar, j2);
                    if (this.h) {
                        this.h = false;
                        c cVar = this.l;
                        s sVar = cVar.d;
                        f fVar2 = cVar.c;
                        Objects.requireNonNull(sVar);
                        if (fVar2 == null) {
                            i.f("call");
                            throw null;
                        }
                    }
                    if (H == -1) {
                        a(null);
                        return -1;
                    }
                    long j3 = this.g + H;
                    long j4 = this.k;
                    if (j4 == -1 || j3 <= j4) {
                        this.g = j3;
                        if (j3 == j4) {
                            a(null);
                        }
                        return H;
                    }
                    throw new ProtocolException("expected " + this.k + " bytes but received " + j3);
                } catch (IOException e) {
                    throw a(e);
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }

        public final <E extends IOException> E a(E e) {
            if (this.i) {
                return e;
            }
            this.i = true;
            if (e == null && this.h) {
                this.h = false;
                c cVar = this.l;
                s sVar = cVar.d;
                f fVar = cVar.c;
                Objects.requireNonNull(sVar);
                if (fVar == null) {
                    i.f("call");
                    throw null;
                }
            }
            return (E) this.l.a(this.g, true, false, e);
        }

        @Override // b1.l, b1.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.j) {
                this.j = true;
                try {
                    super.close();
                    a(null);
                } catch (IOException e) {
                    throw a(e);
                }
            }
        }
    }

    public c(l lVar, f fVar, s sVar, d dVar, d dVar2) {
        if (fVar == null) {
            i.f("call");
            throw null;
        } else if (sVar == null) {
            i.f("eventListener");
            throw null;
        } else if (dVar != null) {
            this.b = lVar;
            this.c = fVar;
            this.d = sVar;
            this.e = dVar;
            this.f = dVar2;
        } else {
            i.f("finder");
            throw null;
        }
    }

    public final <E extends IOException> E a(long j, boolean z, boolean z2, E e2) {
        if (e2 != null) {
            f(e2);
        }
        if (z2) {
            s sVar = this.d;
            f fVar = this.c;
            if (e2 != null) {
                sVar.c(fVar, e2);
            } else {
                Objects.requireNonNull(sVar);
                if (fVar == null) {
                    i.f("call");
                    throw null;
                }
            }
        }
        if (z) {
            if (e2 != null) {
                this.d.d(this.c, e2);
            } else {
                s sVar2 = this.d;
                f fVar2 = this.c;
                Objects.requireNonNull(sVar2);
                if (fVar2 == null) {
                    i.f("call");
                    throw null;
                }
            }
        }
        return (E) this.b.e(this, z2, z, e2);
    }

    public final g b() {
        return this.f.h();
    }

    public final x c(d0 d0Var, boolean z) {
        this.a = z;
        e0 e0Var = d0Var.e;
        if (e0Var != null) {
            long a2 = e0Var.a();
            s sVar = this.d;
            f fVar = this.c;
            Objects.requireNonNull(sVar);
            if (fVar != null) {
                return new a(this, this.f.f(d0Var, a2), a2);
            }
            i.f("call");
            throw null;
        }
        i.e();
        throw null;
    }

    public final g0.a d(boolean z) {
        try {
            g0.a g = this.f.g(z);
            if (g != null) {
                g.m = this;
            }
            return g;
        } catch (IOException e2) {
            this.d.d(this.c, e2);
            f(e2);
            throw e2;
        }
    }

    public final void e() {
        s sVar = this.d;
        f fVar = this.c;
        Objects.requireNonNull(sVar);
        if (fVar == null) {
            i.f("call");
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        if (r6 > 1) goto L_0x002e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.io.IOException r6) {
        /*
            r5 = this;
            a1.l0.f.d r0 = r5.e
            r0.e()
            a1.l0.g.d r0 = r5.f
            a1.l0.f.g r0 = r0.h()
            if (r0 == 0) goto L_0x0052
            a1.l0.f.h r1 = r0.p
            byte[] r2 = a1.l0.c.a
            monitor-enter(r1)
            boolean r2 = r6 instanceof a1.l0.i.u     // Catch:{ all -> 0x004f }
            r3 = 1
            if (r2 == 0) goto L_0x0031
            a1.l0.i.u r6 = (a1.l0.i.u) r6     // Catch:{ all -> 0x004f }
            a1.l0.i.b r6 = r6.f     // Catch:{ all -> 0x004f }
            int r6 = r6.ordinal()     // Catch:{ all -> 0x004f }
            r2 = 7
            if (r6 == r2) goto L_0x0027
            r2 = 8
            if (r6 == r2) goto L_0x004d
            goto L_0x002e
        L_0x0027:
            int r6 = r0.l     // Catch:{ all -> 0x004f }
            int r6 = r6 + r3
            r0.l = r6     // Catch:{ all -> 0x004f }
            if (r6 <= r3) goto L_0x004d
        L_0x002e:
            r0.i = r3     // Catch:{ all -> 0x004f }
            goto L_0x0048
        L_0x0031:
            boolean r2 = r0.f()     // Catch:{ all -> 0x004f }
            if (r2 == 0) goto L_0x003b
            boolean r2 = r6 instanceof a1.l0.i.a     // Catch:{ all -> 0x004f }
            if (r2 == 0) goto L_0x004d
        L_0x003b:
            r0.i = r3     // Catch:{ all -> 0x004f }
            int r2 = r0.k     // Catch:{ all -> 0x004f }
            if (r2 != 0) goto L_0x004d
            a1.l0.f.h r2 = r0.p     // Catch:{ all -> 0x004f }
            a1.j0 r4 = r0.q     // Catch:{ all -> 0x004f }
            r2.a(r4, r6)     // Catch:{ all -> 0x004f }
        L_0x0048:
            int r6 = r0.j     // Catch:{ all -> 0x004f }
            int r6 = r6 + r3
            r0.j = r6     // Catch:{ all -> 0x004f }
        L_0x004d:
            monitor-exit(r1)
            return
        L_0x004f:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        L_0x0052:
            p0.z.c.i.e()
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.f.c.f(java.io.IOException):void");
    }
}
