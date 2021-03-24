package p0.a.a.a.u0.e;

import java.io.IOException;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.e;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class g extends h.d<g> implements Object {
    public static final g l;
    public static r<g> m = new a();
    public final c g;
    public int h;
    public int i;
    public byte j;
    public int k;

    public static class a extends p0.a.a.a.u0.h.b<g> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new g(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<g, b> implements Object {
        public int i;
        public int j;

        @Override // p0.a.a.a.u0.h.a.AbstractC0180a, p0.a.a.a.u0.h.p.a
        public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
            s(dVar, fVar);
            return this;
        }

        @Override // p0.a.a.a.u0.h.h.b, java.lang.Object
        public Object clone() {
            b bVar = new b();
            bVar.r(q());
            return bVar;
        }

        @Override // p0.a.a.a.u0.h.p.a
        public p g() {
            g q = q();
            if (q.k()) {
                return q;
            }
            throw new v();
        }

        @Override // p0.a.a.a.u0.h.a.AbstractC0180a
        public /* bridge */ /* synthetic */ a.AbstractC0180a m(d dVar, f fVar) {
            s(dVar, fVar);
            return this;
        }

        @Override // p0.a.a.a.u0.h.h.b
        public h.b n() {
            b bVar = new b();
            bVar.r(q());
            return bVar;
        }

        @Override // p0.a.a.a.u0.h.h.b
        public /* bridge */ /* synthetic */ h.b o(h hVar) {
            r((g) hVar);
            return this;
        }

        public g q() {
            g gVar = new g(this, null);
            int i2 = 1;
            if ((this.i & 1) != 1) {
                i2 = 0;
            }
            gVar.i = this.j;
            gVar.h = i2;
            return gVar;
        }

        public b r(g gVar) {
            if (gVar == g.l) {
                return this;
            }
            if ((gVar.h & 1) == 1) {
                int i2 = gVar.i;
                this.i = 1 | this.i;
                this.j = i2;
            }
            p(gVar);
            this.f = this.f.g(gVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            g gVar;
            g gVar2 = null;
            try {
                g a = g.m.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                gVar = (g) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                gVar2 = gVar;
            }
            if (gVar2 != null) {
                r(gVar2);
            }
            throw th;
        }
    }

    static {
        g gVar = new g();
        l = gVar;
        gVar.i = 0;
    }

    public g() {
        this.j = -1;
        this.k = -1;
        this.g = c.f;
    }

    public g(d dVar, f fVar, a aVar) {
        this.j = -1;
        this.k = -1;
        boolean z = false;
        this.i = 0;
        c.b t = c.t();
        e k2 = e.k(t, 1);
        while (!z) {
            try {
                int o = dVar.o();
                if (o != 0) {
                    if (o == 8) {
                        this.h |= 1;
                        this.i = dVar.l();
                    } else if (!p(dVar, k2, fVar, o)) {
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

    @Override // p0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.k;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        if ((this.h & 1) == 1) {
            i3 = 0 + e.c(1, this.i);
        }
        int size = this.g.size() + i() + i3;
        this.k = size;
        return size;
    }

    @Override // p0.a.a.a.u0.h.q
    public p c() {
        return l;
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a d() {
        b bVar = new b();
        bVar.r(this);
        return bVar;
    }

    @Override // p0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        h.d<MessageType>.a o = o();
        if ((this.h & 1) == 1) {
            eVar.p(1, this.i);
        }
        o.a(200, eVar);
        eVar.u(this.g);
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // p0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.j;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!h()) {
            this.j = 0;
            return false;
        }
        this.j = 1;
        return true;
    }

    public g(h.c cVar, a aVar) {
        super(cVar);
        this.j = -1;
        this.k = -1;
        this.g = cVar.f;
    }
}
