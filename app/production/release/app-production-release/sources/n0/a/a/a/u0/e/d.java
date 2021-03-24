package n0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n0.a.a.a.u0.h.a;
import n0.a.a.a.u0.h.c;
import n0.a.a.a.u0.h.e;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.j;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.h.r;
import n0.a.a.a.u0.h.v;

public final class d extends h.d<d> implements Object {
    public static final d n;
    public static r<d> o = new a();
    public final c g;
    public int h;
    public int i;
    public List<u> j;
    public List<Integer> k;
    public byte l;
    public int m;

    public static class a extends n0.a.a.a.u0.h.b<d> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(n0.a.a.a.u0.h.d dVar, f fVar) {
            return new d(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<d, b> implements Object {
        public int i;
        public int j = 6;
        public List<u> k = Collections.emptyList();
        public List<Integer> l = Collections.emptyList();

        @Override // n0.a.a.a.u0.h.p.a, n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ p.a D(n0.a.a.a.u0.h.d dVar, f fVar) {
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
            d q = q();
            if (q.k()) {
                return q;
            }
            throw new v();
        }

        @Override // n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ a.AbstractC0166a m(n0.a.a.a.u0.h.d dVar, f fVar) {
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
            r((d) hVar);
            return this;
        }

        public d q() {
            d dVar = new d(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            dVar.i = this.j;
            if ((i2 & 2) == 2) {
                this.k = Collections.unmodifiableList(this.k);
                this.i &= -3;
            }
            dVar.j = this.k;
            if ((this.i & 4) == 4) {
                this.l = Collections.unmodifiableList(this.l);
                this.i &= -5;
            }
            dVar.k = this.l;
            dVar.h = i3;
            return dVar;
        }

        public b r(d dVar) {
            if (dVar == d.n) {
                return this;
            }
            if ((dVar.h & 1) == 1) {
                int i2 = dVar.i;
                this.i = 1 | this.i;
                this.j = i2;
            }
            if (!dVar.j.isEmpty()) {
                if (this.k.isEmpty()) {
                    this.k = dVar.j;
                    this.i &= -3;
                } else {
                    if ((this.i & 2) != 2) {
                        this.k = new ArrayList(this.k);
                        this.i |= 2;
                    }
                    this.k.addAll(dVar.j);
                }
            }
            if (!dVar.k.isEmpty()) {
                if (this.l.isEmpty()) {
                    this.l = dVar.k;
                    this.i &= -5;
                } else {
                    if ((this.i & 4) != 4) {
                        this.l = new ArrayList(this.l);
                        this.i |= 4;
                    }
                    this.l.addAll(dVar.k);
                }
            }
            p(dVar);
            this.f = this.f.g(dVar.g);
            return this;
        }

        public b s(n0.a.a.a.u0.h.d dVar, f fVar) {
            Throwable th;
            d dVar2;
            d dVar3 = null;
            try {
                d a = d.o.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                dVar2 = (d) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                dVar3 = dVar2;
            }
            if (dVar3 != null) {
                r(dVar3);
            }
            throw th;
        }
    }

    static {
        d dVar = new d();
        n = dVar;
        dVar.i = 6;
        dVar.j = Collections.emptyList();
        dVar.k = Collections.emptyList();
    }

    public d() {
        this.l = -1;
        this.m = -1;
        this.g = c.f;
    }

    public d(n0.a.a.a.u0.h.d dVar, f fVar, a aVar) {
        Object obj;
        List list;
        this.l = -1;
        this.m = -1;
        this.i = 6;
        this.j = Collections.emptyList();
        this.k = Collections.emptyList();
        c.b t = c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    if (o2 != 8) {
                        if (o2 == 18) {
                            if (!(z2 & true)) {
                                this.j = new ArrayList();
                                z2 |= true;
                            }
                            list = this.j;
                            obj = dVar.h(u.r, fVar);
                        } else if (o2 == 248) {
                            if (!(z2 & true)) {
                                this.k = new ArrayList();
                                z2 |= true;
                            }
                            list = this.k;
                            obj = Integer.valueOf(dVar.l());
                        } else if (o2 == 250) {
                            int d = dVar.d(dVar.l());
                            if (!(z2 & true) && dVar.b() > 0) {
                                this.k = new ArrayList();
                                z2 |= true;
                            }
                            while (dVar.b() > 0) {
                                this.k.add(Integer.valueOf(dVar.l()));
                            }
                            dVar.i = d;
                            dVar.p();
                        } else if (!p(dVar, k2, fVar, o2)) {
                        }
                        list.add(obj);
                    } else {
                        this.h |= 1;
                        this.i = dVar.l();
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

    @Override // n0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.m;
        if (i2 != -1) {
            return i2;
        }
        int c = (this.h & 1) == 1 ? e.c(1, this.i) + 0 : 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            c += e.e(2, this.j.get(i3));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.k.size(); i5++) {
            i4 += e.d(this.k.get(i5).intValue());
        }
        int size = this.g.size() + i() + (this.k.size() * 2) + c + i4;
        this.m = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.q
    public p c() {
        return n;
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
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            eVar.r(2, this.j.get(i2));
        }
        for (int i3 = 0; i3 < this.k.size(); i3++) {
            eVar.p(31, this.k.get(i3).intValue());
        }
        o2.a(19000, eVar);
        eVar.u(this.g);
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // n0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.l;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            if (!this.j.get(i2).k()) {
                this.l = 0;
                return false;
            }
        }
        if (!h()) {
            this.l = 0;
            return false;
        }
        this.l = 1;
        return true;
    }

    public d(h.c cVar, a aVar) {
        super(cVar);
        this.l = -1;
        this.m = -1;
        this.g = cVar.f;
    }
}
