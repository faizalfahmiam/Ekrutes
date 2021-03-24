package p0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.q;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class e extends h implements q {
    public static final e j;
    public static r<e> k = new a();
    public final c f;
    public List<f> g;
    public byte h;
    public int i;

    public static class a extends p0.a.a.a.u0.h.b<e> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new e(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<e, b> implements Object {
        public int g;
        public List<f> h = Collections.emptyList();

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
            e p = p();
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
        public /* bridge */ /* synthetic */ b o(e eVar) {
            q(eVar);
            return this;
        }

        public e p() {
            e eVar = new e(this, null);
            if ((this.g & 1) == 1) {
                this.h = Collections.unmodifiableList(this.h);
                this.g &= -2;
            }
            eVar.g = this.h;
            return eVar;
        }

        public b q(e eVar) {
            if (eVar == e.j) {
                return this;
            }
            if (!eVar.g.isEmpty()) {
                if (this.h.isEmpty()) {
                    this.h = eVar.g;
                    this.g &= -2;
                } else {
                    if ((this.g & 1) != 1) {
                        this.h = new ArrayList(this.h);
                        this.g |= 1;
                    }
                    this.h.addAll(eVar.g);
                }
            }
            this.f = this.f.g(eVar.f);
            return this;
        }

        public b r(d dVar, f fVar) {
            Throwable th;
            e eVar;
            e eVar2 = null;
            try {
                e a = e.k.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                eVar = (e) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                eVar2 = eVar;
            }
            if (eVar2 != null) {
                q(eVar2);
            }
            throw th;
        }
    }

    static {
        e eVar = new e();
        j = eVar;
        eVar.g = Collections.emptyList();
    }

    public e() {
        this.h = -1;
        this.i = -1;
        this.f = c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.util.List<p0.a.a.a.u0.e.f> */
    /* JADX WARN: Multi-variable type inference failed */
    public e(d dVar, f fVar, a aVar) {
        this.h = -1;
        this.i = -1;
        this.g = Collections.emptyList();
        c.b t = c.t();
        p0.a.a.a.u0.h.e k2 = p0.a.a.a.u0.h.e.k(t, 1);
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
                        this.g.add(dVar.h(f.o, fVar));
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

    @Override // p0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.i;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.g.size(); i4++) {
            i3 += p0.a.a.a.u0.h.e.e(1, this.g.get(i4));
        }
        int size = this.f.size() + i3;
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
    public void e(p0.a.a.a.u0.h.e eVar) {
        b();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            eVar.r(1, this.g.get(i2));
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
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            if (!this.g.get(i2).k()) {
                this.h = 0;
                return false;
            }
        }
        this.h = 1;
        return true;
    }

    public e(h.b bVar, a aVar) {
        super(bVar);
        this.h = -1;
        this.i = -1;
        this.f = bVar.f;
    }
}
