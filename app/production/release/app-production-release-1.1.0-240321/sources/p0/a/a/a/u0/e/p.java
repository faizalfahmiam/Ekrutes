package p0.a.a.a.u0.e;

import java.io.IOException;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.e;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.m;
import p0.a.a.a.u0.h.n;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.q;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class p extends h implements q {
    public static final p j;
    public static r<p> k = new a();
    public final c f;
    public n g;
    public byte h;
    public int i;

    public static class a extends p0.a.a.a.u0.h.b<p> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new p(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<p, b> implements Object {
        public int g;
        public n h = m.g;

        @Override // p0.a.a.a.u0.h.a.AbstractC0180a, p0.a.a.a.u0.h.p.a
        public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
            r(dVar, fVar);
            return this;
        }

        @Override // p0.a.a.a.u0.h.h.b, java.lang.Object
        public Object clone() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        @Override // p0.a.a.a.u0.h.p.a
        public p0.a.a.a.u0.h.p g() {
            p p = p();
            if (p.k()) {
                return p;
            }
            throw new v();
        }

        @Override // p0.a.a.a.u0.h.a.AbstractC0180a
        public /* bridge */ /* synthetic */ a.AbstractC0180a m(d dVar, f fVar) {
            r(dVar, fVar);
            return this;
        }

        /* Return type fixed from 'p0.a.a.a.u0.h.h$b' to match base method */
        @Override // p0.a.a.a.u0.h.h.b
        public b n() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        /* Return type fixed from 'p0.a.a.a.u0.h.h$b' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [p0.a.a.a.u0.h.h] */
        @Override // p0.a.a.a.u0.h.h.b
        public /* bridge */ /* synthetic */ b o(p pVar) {
            q(pVar);
            return this;
        }

        public p p() {
            p pVar = new p(this, null);
            if ((this.g & 1) == 1) {
                this.h = this.h.s();
                this.g &= -2;
            }
            pVar.g = this.h;
            return pVar;
        }

        public b q(p pVar) {
            if (pVar == p.j) {
                return this;
            }
            if (!pVar.g.isEmpty()) {
                if (this.h.isEmpty()) {
                    this.h = pVar.g;
                    this.g &= -2;
                } else {
                    if ((this.g & 1) != 1) {
                        this.h = new m(this.h);
                        this.g |= 1;
                    }
                    this.h.addAll(pVar.g);
                }
            }
            this.f = this.f.g(pVar.f);
            return this;
        }

        public b r(d dVar, f fVar) {
            Throwable th;
            p pVar;
            p pVar2 = null;
            try {
                p a = p.k.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                pVar = (p) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                pVar2 = pVar;
            }
            if (pVar2 != null) {
                q(pVar2);
            }
            throw th;
        }
    }

    static {
        p pVar = new p();
        j = pVar;
        pVar.g = m.g;
    }

    public p() {
        this.h = -1;
        this.i = -1;
        this.f = c.f;
    }

    public p(d dVar, f fVar, a aVar) {
        this.h = -1;
        this.i = -1;
        this.g = m.g;
        c.b t = c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o = dVar.o();
                if (o != 0) {
                    if (o == 10) {
                        c f2 = dVar.f();
                        if (!z2 || !true) {
                            this.g = new m();
                            z2 |= true;
                        }
                        this.g.w(f2);
                    } else if (!dVar.r(o, k2)) {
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
                if (z2 && true) {
                    this.g = this.g.s();
                }
                try {
                    k2.j();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f = t.g();
                    throw th2;
                }
                this.f = t.g();
                throw th;
            }
        }
        if (z2 && true) {
            this.g = this.g.s();
        }
        try {
            k2.j();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f = t.g();
            throw th3;
        }
        this.f = t.g();
    }

    @Override // p0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.i;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.g.size(); i4++) {
            i3 += e.a(this.g.o(i4));
        }
        int size = this.f.size() + (this.g.size() * 1) + 0 + i3;
        this.i = size;
        return size;
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a d() {
        b bVar = new b();
        bVar.q(this);
        return bVar;
    }

    @Override // p0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            c o = this.g.o(i2);
            eVar.y(10);
            eVar.m(o);
        }
        eVar.u(this.f);
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // p0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.h;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        this.h = 1;
        return true;
    }

    public p(h.b bVar, a aVar) {
        super(bVar);
        this.h = -1;
        this.i = -1;
        this.f = bVar.f;
    }
}
