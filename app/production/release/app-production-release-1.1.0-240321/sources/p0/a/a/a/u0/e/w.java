package p0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.e;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.q;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class w extends h implements q {
    public static final w j;
    public static r<w> k = new a();
    public final c f;
    public List<v> g;
    public byte h;
    public int i;

    public static class a extends p0.a.a.a.u0.h.b<w> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new w(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<w, b> implements Object {
        public int g;
        public List<v> h = Collections.emptyList();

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
            w p = p();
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
        public /* bridge */ /* synthetic */ b o(w wVar) {
            q(wVar);
            return this;
        }

        public w p() {
            w wVar = new w(this, null);
            if ((this.g & 1) == 1) {
                this.h = Collections.unmodifiableList(this.h);
                this.g &= -2;
            }
            wVar.g = this.h;
            return wVar;
        }

        public b q(w wVar) {
            if (wVar == w.j) {
                return this;
            }
            if (!wVar.g.isEmpty()) {
                if (this.h.isEmpty()) {
                    this.h = wVar.g;
                    this.g &= -2;
                } else {
                    if ((this.g & 1) != 1) {
                        this.h = new ArrayList(this.h);
                        this.g |= 1;
                    }
                    this.h.addAll(wVar.g);
                }
            }
            this.f = this.f.g(wVar.f);
            return this;
        }

        public b r(d dVar, f fVar) {
            Throwable th;
            w wVar;
            w wVar2 = null;
            try {
                w a = w.k.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                wVar = (w) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                wVar2 = wVar;
            }
            if (wVar2 != null) {
                q(wVar2);
            }
            throw th;
        }
    }

    static {
        w wVar = new w();
        j = wVar;
        wVar.g = Collections.emptyList();
    }

    public w() {
        this.h = -1;
        this.i = -1;
        this.f = c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.util.List<p0.a.a.a.u0.e.v> */
    /* JADX WARN: Multi-variable type inference failed */
    public w(d dVar, f fVar, a aVar) {
        this.h = -1;
        this.i = -1;
        this.g = Collections.emptyList();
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
                            this.g = new ArrayList();
                            z2 |= true;
                        }
                        this.g.add(dVar.h(v.q, fVar));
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
                    this.g = Collections.unmodifiableList(this.g);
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
            this.g = Collections.unmodifiableList(this.g);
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

    public static b h(w wVar) {
        b bVar = new b();
        bVar.q(wVar);
        return bVar;
    }

    @Override // p0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.i;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.g.size(); i4++) {
            i3 += e.e(1, this.g.get(i4));
        }
        int size = this.f.size() + i3;
        this.i = size;
        return size;
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a d() {
        return h(this);
    }

    @Override // p0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            eVar.r(1, this.g.get(i2));
        }
        eVar.u(this.f);
    }

    public b i() {
        return h(this);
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

    public w(h.b bVar, a aVar) {
        super(bVar);
        this.h = -1;
        this.i = -1;
        this.f = bVar.f;
    }
}
