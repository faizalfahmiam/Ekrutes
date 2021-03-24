package n0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.e.l;
import n0.a.a.a.u0.e.o;
import n0.a.a.a.u0.e.p;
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

public final class m extends h.d<m> implements Object {
    public static final m o;
    public static r<m> p = new a();
    public final c g;
    public int h;
    public p i;
    public o j;
    public l k;
    public List<c> l;
    public byte m;
    public int n;

    public static class a extends n0.a.a.a.u0.h.b<m> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new m(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<m, b> implements Object {
        public int i;
        public p j = p.j;
        public o k = o.j;
        public l l = l.p;
        public List<c> m = Collections.emptyList();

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
            m q = q();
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
            r((m) hVar);
            return this;
        }

        public m q() {
            m mVar = new m(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            mVar.i = this.j;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            mVar.j = this.k;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            mVar.k = this.l;
            if ((i2 & 8) == 8) {
                this.m = Collections.unmodifiableList(this.m);
                this.i &= -9;
            }
            mVar.l = this.m;
            mVar.h = i3;
            return mVar;
        }

        public b r(m mVar) {
            l lVar;
            o oVar;
            p pVar;
            if (mVar == m.o) {
                return this;
            }
            boolean z = true;
            if ((mVar.h & 1) == 1) {
                p pVar2 = mVar.i;
                if ((this.i & 1) == 1 && (pVar = this.j) != p.j) {
                    p.b bVar = new p.b();
                    bVar.q(pVar);
                    bVar.q(pVar2);
                    pVar2 = bVar.p();
                }
                this.j = pVar2;
                this.i |= 1;
            }
            if ((mVar.h & 2) == 2) {
                o oVar2 = mVar.j;
                if ((this.i & 2) == 2 && (oVar = this.k) != o.j) {
                    o.b bVar2 = new o.b();
                    bVar2.q(oVar);
                    bVar2.q(oVar2);
                    oVar2 = bVar2.p();
                }
                this.k = oVar2;
                this.i |= 2;
            }
            if ((mVar.h & 4) != 4) {
                z = false;
            }
            if (z) {
                l lVar2 = mVar.k;
                if ((this.i & 4) == 4 && (lVar = this.l) != l.p) {
                    l.b bVar3 = new l.b();
                    bVar3.r(lVar);
                    bVar3.r(lVar2);
                    lVar2 = bVar3.q();
                }
                this.l = lVar2;
                this.i |= 4;
            }
            if (!mVar.l.isEmpty()) {
                if (this.m.isEmpty()) {
                    this.m = mVar.l;
                    this.i &= -9;
                } else {
                    if ((this.i & 8) != 8) {
                        this.m = new ArrayList(this.m);
                        this.i |= 8;
                    }
                    this.m.addAll(mVar.l);
                }
            }
            p(mVar);
            this.f = this.f.g(mVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            m mVar;
            m mVar2 = null;
            try {
                m a = m.p.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                mVar = (m) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                mVar2 = mVar;
            }
            if (mVar2 != null) {
                r(mVar2);
            }
            throw th;
        }
    }

    static {
        m mVar = new m();
        o = mVar;
        mVar.i = p.j;
        mVar.j = o.j;
        mVar.k = l.p;
        mVar.l = Collections.emptyList();
    }

    public m() {
        this.m = -1;
        this.n = -1;
        this.g = c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v27, resolved type: java.util.List<n0.a.a.a.u0.e.c> */
    /* JADX WARN: Multi-variable type inference failed */
    public m(d dVar, f fVar, a aVar) {
        int i2;
        this.m = -1;
        this.n = -1;
        this.i = p.j;
        this.j = o.j;
        this.k = l.p;
        this.l = Collections.emptyList();
        c.b t = c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    p.b bVar = null;
                    l.b bVar2 = null;
                    o.b bVar3 = null;
                    if (o2 != 10) {
                        if (o2 == 18) {
                            i2 = 2;
                            if ((this.h & 2) == 2) {
                                o oVar = this.j;
                                Objects.requireNonNull(oVar);
                                bVar3 = new o.b();
                                bVar3.q(oVar);
                            }
                            o oVar2 = (o) dVar.h(o.k, fVar);
                            this.j = oVar2;
                            if (bVar3 != null) {
                                bVar3.q(oVar2);
                                this.j = bVar3.p();
                            }
                        } else if (o2 == 26) {
                            i2 = 4;
                            if ((this.h & 4) == 4) {
                                l lVar = this.k;
                                Objects.requireNonNull(lVar);
                                bVar2 = new l.b();
                                bVar2.r(lVar);
                            }
                            l lVar2 = (l) dVar.h(l.q, fVar);
                            this.k = lVar2;
                            if (bVar2 != null) {
                                bVar2.r(lVar2);
                                this.k = bVar2.q();
                            }
                        } else if (o2 == 34) {
                            if (!(z2 & true)) {
                                this.l = new ArrayList();
                                z2 |= true;
                            }
                            this.l.add(dVar.h(c.E, fVar));
                        } else if (!p(dVar, k2, fVar, o2)) {
                        }
                        this.h |= i2;
                    } else {
                        if ((this.h & 1) == 1) {
                            p pVar = this.i;
                            Objects.requireNonNull(pVar);
                            bVar = new p.b();
                            bVar.q(pVar);
                        }
                        p pVar2 = (p) dVar.h(p.k, fVar);
                        this.i = pVar2;
                        if (bVar != null) {
                            bVar.q(pVar2);
                            this.i = bVar.p();
                        }
                        this.h |= 1;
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
                if (z2 & true) {
                    this.l = Collections.unmodifiableList(this.l);
                }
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
        if (z2 & true) {
            this.l = Collections.unmodifiableList(this.l);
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
        int i2 = this.n;
        if (i2 != -1) {
            return i2;
        }
        int e = (this.h & 1) == 1 ? e.e(1, this.i) + 0 : 0;
        if ((this.h & 2) == 2) {
            e += e.e(2, this.j);
        }
        if ((this.h & 4) == 4) {
            e += e.e(3, this.k);
        }
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            e += e.e(4, this.l.get(i3));
        }
        int size = this.g.size() + i() + e;
        this.n = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.q
    public n0.a.a.a.u0.h.p c() {
        return o;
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
            eVar.r(1, this.i);
        }
        if ((this.h & 2) == 2) {
            eVar.r(2, this.j);
        }
        if ((this.h & 4) == 4) {
            eVar.r(3, this.k);
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            eVar.r(4, this.l.get(i2));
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
        byte b2 = this.m;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!((this.h & 2) == 2) || this.j.k()) {
            if (!((this.h & 4) == 4) || this.k.k()) {
                for (int i2 = 0; i2 < this.l.size(); i2++) {
                    if (!this.l.get(i2).k()) {
                        this.m = 0;
                        return false;
                    }
                }
                if (!h()) {
                    this.m = 0;
                    return false;
                }
                this.m = 1;
                return true;
            }
            this.m = 0;
            return false;
        }
        this.m = 0;
        return false;
    }

    public m(h.c cVar, a aVar) {
        super(cVar);
        this.m = -1;
        this.n = -1;
        this.g = cVar.f;
    }
}
