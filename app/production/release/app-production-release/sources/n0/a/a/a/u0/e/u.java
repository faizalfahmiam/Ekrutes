package n0.a.a.a.u0.e;

import java.io.IOException;
import n0.a.a.a.u0.e.q;
import n0.a.a.a.u0.h.a;
import n0.a.a.a.u0.h.c;
import n0.a.a.a.u0.h.d;
import n0.a.a.a.u0.h.e;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.j;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.h.r;
import n0.a.a.a.u0.h.v;

public final class u extends h.d<u> implements Object {
    public static final u q;
    public static r<u> r = new a();
    public final c g;
    public int h;
    public int i;
    public int j;
    public q k;
    public int l;
    public q m;
    public int n;
    public byte o;
    public int p;

    public static class a extends n0.a.a.a.u0.h.b<u> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new u(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<u, b> implements Object {
        public int i;
        public int j;
        public int k;
        public q l;
        public int m;
        public q n;
        public int o;

        public b() {
            q qVar = q.y;
            this.l = qVar;
            this.n = qVar;
        }

        @Override // n0.a.a.a.u0.h.p.a, n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
            s(dVar, fVar);
            return this;
        }

        @Override // n0.a.a.a.u0.h.h.b, java.lang.Object
        public Object clone() {
            b bVar = new b();
            bVar.r(q());
            return bVar;
        }

        @Override // n0.a.a.a.u0.h.p.a
        public p g() {
            u q = q();
            if (q.k()) {
                return q;
            }
            throw new v();
        }

        @Override // n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ a.AbstractC0166a m(d dVar, f fVar) {
            s(dVar, fVar);
            return this;
        }

        @Override // n0.a.a.a.u0.h.h.b
        public h.b n() {
            b bVar = new b();
            bVar.r(q());
            return bVar;
        }

        @Override // n0.a.a.a.u0.h.h.b
        public /* bridge */ /* synthetic */ h.b o(h hVar) {
            r((u) hVar);
            return this;
        }

        public u q() {
            u uVar = new u(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            uVar.i = this.j;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            uVar.j = this.k;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            uVar.k = this.l;
            if ((i2 & 8) == 8) {
                i3 |= 8;
            }
            uVar.l = this.m;
            if ((i2 & 16) == 16) {
                i3 |= 16;
            }
            uVar.m = this.n;
            if ((i2 & 32) == 32) {
                i3 |= 32;
            }
            uVar.n = this.o;
            uVar.h = i3;
            return uVar;
        }

        public b r(u uVar) {
            q qVar;
            q qVar2;
            if (uVar == u.q) {
                return this;
            }
            int i2 = uVar.h;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = uVar.i;
                this.i = 1 | this.i;
                this.j = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = uVar.j;
                this.i = 2 | this.i;
                this.k = i4;
            }
            if (uVar.r()) {
                q qVar3 = uVar.k;
                if ((this.i & 4) == 4 && (qVar2 = this.l) != q.y) {
                    qVar3 = m0.b.a.a.a.A(qVar2, qVar3);
                }
                this.l = qVar3;
                this.i |= 4;
            }
            if ((uVar.h & 8) == 8) {
                int i5 = uVar.l;
                this.i = 8 | this.i;
                this.m = i5;
            }
            if (uVar.s()) {
                q qVar4 = uVar.m;
                if ((this.i & 16) == 16 && (qVar = this.n) != q.y) {
                    qVar4 = m0.b.a.a.a.A(qVar, qVar4);
                }
                this.n = qVar4;
                this.i |= 16;
            }
            if ((uVar.h & 32) == 32) {
                z = true;
            }
            if (z) {
                int i6 = uVar.n;
                this.i = 32 | this.i;
                this.o = i6;
            }
            p(uVar);
            this.f = this.f.g(uVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            u uVar;
            u uVar2 = null;
            try {
                u a = u.r.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                uVar = (u) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                uVar2 = uVar;
            }
            if (uVar2 != null) {
                r(uVar2);
            }
            throw th;
        }
    }

    static {
        u uVar = new u();
        q = uVar;
        uVar.i = 0;
        uVar.j = 0;
        q qVar = q.y;
        uVar.k = qVar;
        uVar.l = 0;
        uVar.m = qVar;
        uVar.n = 0;
    }

    public u() {
        this.o = -1;
        this.p = -1;
        this.g = c.f;
    }

    public u(d dVar, f fVar, a aVar) {
        this.o = -1;
        this.p = -1;
        boolean z = false;
        this.i = 0;
        this.j = 0;
        q qVar = q.y;
        this.k = qVar;
        this.l = 0;
        this.m = qVar;
        this.n = 0;
        c.b t = c.t();
        e k2 = e.k(t, 1);
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    if (o2 == 8) {
                        this.h |= 1;
                        this.i = dVar.l();
                    } else if (o2 != 16) {
                        q.c cVar = null;
                        if (o2 == 26) {
                            cVar = (this.h & 4) == 4 ? this.k.d() : cVar;
                            q qVar2 = (q) dVar.h(q.z, fVar);
                            this.k = qVar2;
                            if (cVar != null) {
                                cVar.o(qVar2);
                                this.k = cVar.q();
                            }
                            this.h |= 4;
                        } else if (o2 == 34) {
                            cVar = (this.h & 16) == 16 ? this.m.d() : cVar;
                            q qVar3 = (q) dVar.h(q.z, fVar);
                            this.m = qVar3;
                            if (cVar != null) {
                                cVar.o(qVar3);
                                this.m = cVar.q();
                            }
                            this.h |= 16;
                        } else if (o2 == 40) {
                            this.h |= 8;
                            this.l = dVar.l();
                        } else if (o2 == 48) {
                            this.h |= 32;
                            this.n = dVar.l();
                        } else if (!p(dVar, k2, fVar, o2)) {
                        }
                    } else {
                        this.h |= 2;
                        this.j = dVar.l();
                    }
                }
                z = true;
            } catch (j e) {
                e.f = this;
                throw e;
            } catch (IOException e2) {
                j jVar = new j(e2.getMessage());
                jVar.f = this;
                throw jVar;
            } catch (Throwable th) {
                try {
                    k2.j();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.g = t.g();
                    throw th2;
                }
                this.g = t.g();
                this.f.i();
                throw th;
            }
        }
        try {
            k2.j();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.g = t.g();
            throw th3;
        }
        this.g = t.g();
        this.f.i();
    }

    @Override // n0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.p;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        if ((this.h & 1) == 1) {
            i3 = 0 + e.c(1, this.i);
        }
        if ((this.h & 2) == 2) {
            i3 += e.c(2, this.j);
        }
        if ((this.h & 4) == 4) {
            i3 += e.e(3, this.k);
        }
        if ((this.h & 16) == 16) {
            i3 += e.e(4, this.m);
        }
        if ((this.h & 8) == 8) {
            i3 += e.c(5, this.l);
        }
        if ((this.h & 32) == 32) {
            i3 += e.c(6, this.n);
        }
        int size = this.g.size() + i() + i3;
        this.p = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.q
    public p c() {
        return q;
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a d() {
        b bVar = new b();
        bVar.r(this);
        return bVar;
    }

    @Override // n0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        h.d<MessageType>.a o2 = o();
        if ((this.h & 1) == 1) {
            eVar.p(1, this.i);
        }
        if ((this.h & 2) == 2) {
            eVar.p(2, this.j);
        }
        if ((this.h & 4) == 4) {
            eVar.r(3, this.k);
        }
        if ((this.h & 16) == 16) {
            eVar.r(4, this.m);
        }
        if ((this.h & 8) == 8) {
            eVar.p(5, this.l);
        }
        if ((this.h & 32) == 32) {
            eVar.p(6, this.n);
        }
        o2.a(200, eVar);
        eVar.u(this.g);
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // n0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.o;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!((this.h & 2) == 2)) {
            this.o = 0;
            return false;
        } else if (r() && !this.k.k()) {
            this.o = 0;
            return false;
        } else if (s() && !this.m.k()) {
            this.o = 0;
            return false;
        } else if (!h()) {
            this.o = 0;
            return false;
        } else {
            this.o = 1;
            return true;
        }
    }

    public boolean r() {
        return (this.h & 4) == 4;
    }

    public boolean s() {
        return (this.h & 16) == 16;
    }

    public u(h.c cVar, a aVar) {
        super(cVar);
        this.o = -1;
        this.p = -1;
        this.g = cVar.f;
    }
}
