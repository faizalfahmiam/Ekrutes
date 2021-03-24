package p0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.e;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.i;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.q;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class h extends p0.a.a.a.u0.h.h implements q {
    public static final h q;
    public static r<h> r = new a();
    public final p0.a.a.a.u0.h.c f;
    public int g;
    public int h;
    public int i;
    public c j;
    public q k;
    public int l;
    public List<h> m;
    public List<h> n;
    public byte o;
    public int p;

    public static class a extends p0.a.a.a.u0.h.b<h> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new h(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<h, b> implements Object {
        public int g;
        public int h;
        public int i;
        public c j = c.TRUE;
        public q k = q.y;
        public int l;
        public List<h> m = Collections.emptyList();
        public List<h> n = Collections.emptyList();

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
        public p g() {
            h p = p();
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
        public /* bridge */ /* synthetic */ b o(h hVar) {
            q(hVar);
            return this;
        }

        public h p() {
            h hVar = new h(this, null);
            int i2 = this.g;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            hVar.h = this.h;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            hVar.i = this.i;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            hVar.j = this.j;
            if ((i2 & 8) == 8) {
                i3 |= 8;
            }
            hVar.k = this.k;
            if ((i2 & 16) == 16) {
                i3 |= 16;
            }
            hVar.l = this.l;
            if ((i2 & 32) == 32) {
                this.m = Collections.unmodifiableList(this.m);
                this.g &= -33;
            }
            hVar.m = this.m;
            if ((this.g & 64) == 64) {
                this.n = Collections.unmodifiableList(this.n);
                this.g &= -65;
            }
            hVar.n = this.n;
            hVar.g = i3;
            return hVar;
        }

        public b q(h hVar) {
            q qVar;
            if (hVar == h.q) {
                return this;
            }
            int i2 = hVar.g;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = hVar.h;
                this.g = 1 | this.g;
                this.h = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = hVar.i;
                this.g = 2 | this.g;
                this.i = i4;
            }
            if ((i2 & 4) == 4) {
                c cVar = hVar.j;
                Objects.requireNonNull(cVar);
                this.g = 4 | this.g;
                this.j = cVar;
            }
            if ((hVar.g & 8) == 8) {
                q qVar2 = hVar.k;
                if ((this.g & 8) == 8 && (qVar = this.k) != q.y) {
                    qVar2 = o0.b.a.a.a.A(qVar, qVar2);
                }
                this.k = qVar2;
                this.g |= 8;
            }
            if ((hVar.g & 16) == 16) {
                z = true;
            }
            if (z) {
                int i5 = hVar.l;
                this.g = 16 | this.g;
                this.l = i5;
            }
            if (!hVar.m.isEmpty()) {
                if (this.m.isEmpty()) {
                    this.m = hVar.m;
                    this.g &= -33;
                } else {
                    if ((this.g & 32) != 32) {
                        this.m = new ArrayList(this.m);
                        this.g |= 32;
                    }
                    this.m.addAll(hVar.m);
                }
            }
            if (!hVar.n.isEmpty()) {
                if (this.n.isEmpty()) {
                    this.n = hVar.n;
                    this.g &= -65;
                } else {
                    if ((this.g & 64) != 64) {
                        this.n = new ArrayList(this.n);
                        this.g |= 64;
                    }
                    this.n.addAll(hVar.n);
                }
            }
            this.f = this.f.g(hVar.f);
            return this;
        }

        public b r(d dVar, f fVar) {
            Throwable th;
            h hVar;
            h hVar2 = null;
            try {
                h a = h.r.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                hVar = (h) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                hVar2 = hVar;
            }
            if (hVar2 != null) {
                q(hVar2);
            }
            throw th;
        }
    }

    public enum c implements i.a {
        TRUE(0),
        FALSE(1),
        NULL(2);
        
        public final int f;

        /* access modifiers changed from: public */
        c(int i) {
            this.f = i;
        }

        public static c f(int i) {
            if (i == 0) {
                return TRUE;
            }
            if (i == 1) {
                return FALSE;
            }
            if (i != 2) {
                return null;
            }
            return NULL;
        }

        @Override // p0.a.a.a.u0.h.i.a
        public final int g() {
            return this.f;
        }
    }

    static {
        h hVar = new h();
        q = hVar;
        hVar.h();
    }

    public h() {
        this.o = -1;
        this.p = -1;
        this.f = p0.a.a.a.u0.h.c.f;
    }

    public h(d dVar, f fVar, a aVar) {
        List list;
        r<h> rVar;
        this.o = -1;
        this.p = -1;
        h();
        c.b t = p0.a.a.a.u0.h.c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    if (o2 == 8) {
                        this.g |= 1;
                        this.h = dVar.l();
                    } else if (o2 == 16) {
                        this.g |= 2;
                        this.i = dVar.l();
                    } else if (o2 == 24) {
                        int l2 = dVar.l();
                        c f2 = c.f(l2);
                        if (f2 == null) {
                            k2.y(o2);
                            k2.y(l2);
                        } else {
                            this.g |= 4;
                            this.j = f2;
                        }
                    } else if (o2 == 34) {
                        q.c cVar = (this.g & 8) == 8 ? this.k.d() : null;
                        q qVar = (q) dVar.h(q.z, fVar);
                        this.k = qVar;
                        if (cVar != null) {
                            cVar.o(qVar);
                            this.k = cVar.q();
                        }
                        this.g |= 8;
                    } else if (o2 != 40) {
                        if (o2 == 50) {
                            if (!(z2 & true)) {
                                this.m = new ArrayList();
                                z2 |= true;
                            }
                            list = this.m;
                            rVar = r;
                        } else if (o2 == 58) {
                            if (!(z2 & true)) {
                                this.n = new ArrayList();
                                z2 |= true;
                            }
                            list = this.n;
                            rVar = r;
                        } else if (!dVar.r(o2, k2)) {
                        }
                        list.add(dVar.h(rVar, fVar));
                    } else {
                        this.g |= 16;
                        this.l = dVar.l();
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
                    this.m = Collections.unmodifiableList(this.m);
                }
                if (z2 & true) {
                    this.n = Collections.unmodifiableList(this.n);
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
        if (z2 & true) {
            this.m = Collections.unmodifiableList(this.m);
        }
        if (z2 & true) {
            this.n = Collections.unmodifiableList(this.n);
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
        int i2 = this.p;
        if (i2 != -1) {
            return i2;
        }
        int c2 = (this.g & 1) == 1 ? e.c(1, this.h) + 0 : 0;
        if ((this.g & 2) == 2) {
            c2 += e.c(2, this.i);
        }
        if ((this.g & 4) == 4) {
            c2 += e.b(3, this.j.f);
        }
        if ((this.g & 8) == 8) {
            c2 += e.e(4, this.k);
        }
        if ((this.g & 16) == 16) {
            c2 += e.c(5, this.l);
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            c2 += e.e(6, this.m.get(i3));
        }
        for (int i4 = 0; i4 < this.n.size(); i4++) {
            c2 += e.e(7, this.n.get(i4));
        }
        int size = this.f.size() + c2;
        this.p = size;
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
        if ((this.g & 1) == 1) {
            eVar.p(1, this.h);
        }
        if ((this.g & 2) == 2) {
            eVar.p(2, this.i);
        }
        if ((this.g & 4) == 4) {
            eVar.n(3, this.j.f);
        }
        if ((this.g & 8) == 8) {
            eVar.r(4, this.k);
        }
        if ((this.g & 16) == 16) {
            eVar.p(5, this.l);
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            eVar.r(6, this.m.get(i2));
        }
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            eVar.r(7, this.n.get(i3));
        }
        eVar.u(this.f);
    }

    public final void h() {
        this.h = 0;
        this.i = 0;
        this.j = c.TRUE;
        this.k = q.y;
        this.l = 0;
        this.m = Collections.emptyList();
        this.n = Collections.emptyList();
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // p0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.o;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!((this.g & 8) == 8) || this.k.k()) {
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                if (!this.m.get(i2).k()) {
                    this.o = 0;
                    return false;
                }
            }
            for (int i3 = 0; i3 < this.n.size(); i3++) {
                if (!this.n.get(i3).k()) {
                    this.o = 0;
                    return false;
                }
            }
            this.o = 1;
            return true;
        }
        this.o = 0;
        return false;
    }

    public h(h.b bVar, a aVar) {
        super(bVar);
        this.o = -1;
        this.p = -1;
        this.f = bVar.f;
    }
}
