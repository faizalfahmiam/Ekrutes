package n0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n0.a.a.a.u0.h.a;
import n0.a.a.a.u0.h.c;
import n0.a.a.a.u0.h.d;
import n0.a.a.a.u0.h.e;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.j;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.h.q;
import n0.a.a.a.u0.h.r;
import n0.a.a.a.u0.h.v;

public final class t extends h implements q {
    public static final t l;
    public static r<t> m = new a();
    public final c f;
    public int g;
    public List<q> h;
    public int i;
    public byte j;
    public int k;

    public static class a extends n0.a.a.a.u0.h.b<t> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new t(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<t, b> implements Object {
        public int g;
        public List<q> h = Collections.emptyList();
        public int i = -1;

        @Override // n0.a.a.a.u0.h.p.a, n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
            r(dVar, fVar);
            return this;
        }

        @Override // n0.a.a.a.u0.h.h.b, java.lang.Object
        public Object clone() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        @Override // n0.a.a.a.u0.h.p.a
        public p g() {
            t p = p();
            if (p.k()) {
                return p;
            }
            throw new v();
        }

        @Override // n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ a.AbstractC0166a m(d dVar, f fVar) {
            r(dVar, fVar);
            return this;
        }

        /* Return type fixed from 'n0.a.a.a.u0.h.h$b' to match base method */
        @Override // n0.a.a.a.u0.h.h.b
        public b n() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        /* Return type fixed from 'n0.a.a.a.u0.h.h$b' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.h.h] */
        @Override // n0.a.a.a.u0.h.h.b
        public /* bridge */ /* synthetic */ b o(t tVar) {
            q(tVar);
            return this;
        }

        public t p() {
            t tVar = new t(this, null);
            int i2 = this.g;
            int i3 = 1;
            if ((i2 & 1) == 1) {
                this.h = Collections.unmodifiableList(this.h);
                this.g &= -2;
            }
            tVar.h = this.h;
            if ((i2 & 2) != 2) {
                i3 = 0;
            }
            tVar.i = this.i;
            tVar.g = i3;
            return tVar;
        }

        public b q(t tVar) {
            if (tVar == t.l) {
                return this;
            }
            boolean z = true;
            if (!tVar.h.isEmpty()) {
                if (this.h.isEmpty()) {
                    this.h = tVar.h;
                    this.g &= -2;
                } else {
                    if ((this.g & 1) != 1) {
                        this.h = new ArrayList(this.h);
                        this.g |= 1;
                    }
                    this.h.addAll(tVar.h);
                }
            }
            if ((tVar.g & 1) != 1) {
                z = false;
            }
            if (z) {
                int i2 = tVar.i;
                this.g |= 2;
                this.i = i2;
            }
            this.f = this.f.g(tVar.f);
            return this;
        }

        public b r(d dVar, f fVar) {
            Throwable th;
            t tVar;
            t tVar2 = null;
            try {
                t a = t.m.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                tVar = (t) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                tVar2 = tVar;
            }
            if (tVar2 != null) {
                q(tVar2);
            }
            throw th;
        }
    }

    static {
        t tVar = new t();
        l = tVar;
        tVar.h = Collections.emptyList();
        tVar.i = -1;
    }

    public t() {
        this.j = -1;
        this.k = -1;
        this.f = c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.util.List<n0.a.a.a.u0.e.q> */
    /* JADX WARN: Multi-variable type inference failed */
    public t(d dVar, f fVar, a aVar) {
        this.j = -1;
        this.k = -1;
        this.h = Collections.emptyList();
        this.i = -1;
        c.b t = c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o = dVar.o();
                if (o != 0) {
                    if (o == 10) {
                        if (!z2 || !true) {
                            this.h = new ArrayList();
                            z2 |= true;
                        }
                        this.h.add(dVar.h(q.z, fVar));
                    } else if (o == 16) {
                        this.g |= 1;
                        this.i = dVar.l();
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
                    this.h = Collections.unmodifiableList(this.h);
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
            this.h = Collections.unmodifiableList(this.h);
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

    public static b h(t tVar) {
        b bVar = new b();
        bVar.q(tVar);
        return bVar;
    }

    @Override // n0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.k;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.h.size(); i4++) {
            i3 += e.e(1, this.h.get(i4));
        }
        if ((this.g & 1) == 1) {
            i3 += e.c(2, this.i);
        }
        int size = this.f.size() + i3;
        this.k = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a d() {
        return h(this);
    }

    @Override // n0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            eVar.r(1, this.h.get(i2));
        }
        if ((this.g & 1) == 1) {
            eVar.p(2, this.i);
        }
        eVar.u(this.f);
    }

    public b i() {
        return h(this);
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // n0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.j;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (!this.h.get(i2).k()) {
                this.j = 0;
                return false;
            }
        }
        this.j = 1;
        return true;
    }

    public t(h.b bVar, a aVar) {
        super(bVar);
        this.j = -1;
        this.k = -1;
        this.f = bVar.f;
    }
}
