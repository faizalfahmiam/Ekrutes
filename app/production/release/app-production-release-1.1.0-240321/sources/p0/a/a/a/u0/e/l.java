package p0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.e.t;
import p0.a.a.a.u0.e.w;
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

public final class l extends h.d<l> implements Object {
    public static final l p;
    public static r<l> q = new a();
    public final c g;
    public int h;
    public List<i> i;
    public List<n> j;
    public List<r> k;
    public t l;
    public w m;
    public byte n;
    public int o;

    public static class a extends p0.a.a.a.u0.h.b<l> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new l(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<l, b> implements Object {
        public int i;
        public List<i> j = Collections.emptyList();
        public List<n> k = Collections.emptyList();
        public List<r> l = Collections.emptyList();
        public t m = t.l;
        public w n = w.j;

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
            l q = q();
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
            r((l) hVar);
            return this;
        }

        public l q() {
            l lVar = new l(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) == 1) {
                this.j = Collections.unmodifiableList(this.j);
                this.i &= -2;
            }
            lVar.i = this.j;
            if ((this.i & 2) == 2) {
                this.k = Collections.unmodifiableList(this.k);
                this.i &= -3;
            }
            lVar.j = this.k;
            if ((this.i & 4) == 4) {
                this.l = Collections.unmodifiableList(this.l);
                this.i &= -5;
            }
            lVar.k = this.l;
            if ((i2 & 8) != 8) {
                i3 = 0;
            }
            lVar.l = this.m;
            if ((i2 & 16) == 16) {
                i3 |= 2;
            }
            lVar.m = this.n;
            lVar.h = i3;
            return lVar;
        }

        public b r(l lVar) {
            w wVar;
            t tVar;
            if (lVar == l.p) {
                return this;
            }
            boolean z = true;
            if (!lVar.i.isEmpty()) {
                if (this.j.isEmpty()) {
                    this.j = lVar.i;
                    this.i &= -2;
                } else {
                    if ((this.i & 1) != 1) {
                        this.j = new ArrayList(this.j);
                        this.i |= 1;
                    }
                    this.j.addAll(lVar.i);
                }
            }
            if (!lVar.j.isEmpty()) {
                if (this.k.isEmpty()) {
                    this.k = lVar.j;
                    this.i &= -3;
                } else {
                    if ((this.i & 2) != 2) {
                        this.k = new ArrayList(this.k);
                        this.i |= 2;
                    }
                    this.k.addAll(lVar.j);
                }
            }
            if (!lVar.k.isEmpty()) {
                if (this.l.isEmpty()) {
                    this.l = lVar.k;
                    this.i &= -5;
                } else {
                    if ((this.i & 4) != 4) {
                        this.l = new ArrayList(this.l);
                        this.i |= 4;
                    }
                    this.l.addAll(lVar.k);
                }
            }
            if ((lVar.h & 1) == 1) {
                t tVar2 = lVar.l;
                if ((this.i & 8) == 8 && (tVar = this.m) != t.l) {
                    t.b h = t.h(tVar);
                    h.q(tVar2);
                    tVar2 = h.p();
                }
                this.m = tVar2;
                this.i |= 8;
            }
            if ((lVar.h & 2) != 2) {
                z = false;
            }
            if (z) {
                w wVar2 = lVar.m;
                if ((this.i & 16) == 16 && (wVar = this.n) != w.j) {
                    w.b h2 = w.h(wVar);
                    h2.q(wVar2);
                    wVar2 = h2.p();
                }
                this.n = wVar2;
                this.i |= 16;
            }
            p(lVar);
            this.f = this.f.g(lVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            l lVar;
            l lVar2 = null;
            try {
                l a = l.q.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                lVar = (l) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                lVar2 = lVar;
            }
            if (lVar2 != null) {
                r(lVar2);
            }
            throw th;
        }
    }

    static {
        l lVar = new l();
        p = lVar;
        lVar.r();
    }

    public l() {
        this.n = -1;
        this.o = -1;
        this.g = c.f;
    }

    public l(d dVar, f fVar, a aVar) {
        List list;
        Object obj;
        this.n = -1;
        this.o = -1;
        r();
        c.b t = c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    if (o2 == 26) {
                        if (!z2 || !true) {
                            this.i = new ArrayList();
                            z2 |= true;
                        }
                        list = this.i;
                        obj = i.x;
                    } else if (o2 == 34) {
                        if (!(z2 & true)) {
                            this.j = new ArrayList();
                            z2 |= true;
                        }
                        list = this.j;
                        obj = n.x;
                    } else if (o2 != 42) {
                        t.b bVar = null;
                        w.b bVar2 = null;
                        if (o2 == 242) {
                            if ((this.h & 1) == 1) {
                                t tVar = this.l;
                                Objects.requireNonNull(tVar);
                                bVar = t.h(tVar);
                            }
                            t tVar2 = (t) dVar.h(t.m, fVar);
                            this.l = tVar2;
                            if (bVar != null) {
                                bVar.q(tVar2);
                                this.l = bVar.p();
                            }
                            this.h |= 1;
                        } else if (o2 == 258) {
                            if ((this.h & 2) == 2) {
                                w wVar = this.m;
                                Objects.requireNonNull(wVar);
                                bVar2 = w.h(wVar);
                            }
                            w wVar2 = (w) dVar.h(w.k, fVar);
                            this.m = wVar2;
                            if (bVar2 != null) {
                                bVar2.q(wVar2);
                                this.m = bVar2.p();
                            }
                            this.h |= 2;
                        } else if (!p(dVar, k2, fVar, o2)) {
                        }
                    } else {
                        if (!(z2 & true)) {
                            this.k = new ArrayList();
                            z2 |= true;
                        }
                        list = this.k;
                        obj = r.u;
                    }
                    list.add(dVar.h(obj == 1 ? 1 : 0, fVar));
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
                    this.i = Collections.unmodifiableList(this.i);
                }
                if (z2 & true) {
                    this.j = Collections.unmodifiableList(this.j);
                }
                if (z2 & true) {
                    this.k = Collections.unmodifiableList(this.k);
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
        if (z2 && true) {
            this.i = Collections.unmodifiableList(this.i);
        }
        if (z2 & true) {
            this.j = Collections.unmodifiableList(this.j);
        }
        if (z2 & true) {
            this.k = Collections.unmodifiableList(this.k);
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
        int i2 = this.o;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.i.size(); i4++) {
            i3 += e.e(3, this.i.get(i4));
        }
        for (int i5 = 0; i5 < this.j.size(); i5++) {
            i3 += e.e(4, this.j.get(i5));
        }
        for (int i6 = 0; i6 < this.k.size(); i6++) {
            i3 += e.e(5, this.k.get(i6));
        }
        if ((this.h & 1) == 1) {
            i3 += e.e(30, this.l);
        }
        if ((this.h & 2) == 2) {
            i3 += e.e(32, this.m);
        }
        int size = this.g.size() + i() + i3;
        this.o = size;
        return size;
    }

    @Override // p0.a.a.a.u0.h.q
    public p c() {
        return p;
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
        h.d<MessageType>.a o2 = o();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            eVar.r(3, this.i.get(i2));
        }
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            eVar.r(4, this.j.get(i3));
        }
        for (int i4 = 0; i4 < this.k.size(); i4++) {
            eVar.r(5, this.k.get(i4));
        }
        if ((this.h & 1) == 1) {
            eVar.r(30, this.l);
        }
        if ((this.h & 2) == 2) {
            eVar.r(32, this.m);
        }
        o2.a(200, eVar);
        eVar.u(this.g);
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // p0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.n;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if (!this.i.get(i2).k()) {
                this.n = 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            if (!this.j.get(i3).k()) {
                this.n = 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.k.size(); i4++) {
            if (!this.k.get(i4).k()) {
                this.n = 0;
                return false;
            }
        }
        if (((this.h & 1) == 1) && !this.l.k()) {
            this.n = 0;
            return false;
        } else if (!h()) {
            this.n = 0;
            return false;
        } else {
            this.n = 1;
            return true;
        }
    }

    public final void r() {
        this.i = Collections.emptyList();
        this.j = Collections.emptyList();
        this.k = Collections.emptyList();
        this.l = t.l;
        this.m = w.j;
    }

    public l(h.c cVar, a aVar) {
        super(cVar);
        this.n = -1;
        this.o = -1;
        this.g = cVar.f;
    }
}
