package n0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.h.a;
import n0.a.a.a.u0.h.c;
import n0.a.a.a.u0.h.d;
import n0.a.a.a.u0.h.e;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.i;
import n0.a.a.a.u0.h.j;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.h.q;
import n0.a.a.a.u0.h.r;
import n0.a.a.a.u0.h.v;

public final class o extends h implements q {
    public static final o j;
    public static r<o> k = new a();
    public final n0.a.a.a.u0.h.c f;
    public List<c> g;
    public byte h;
    public int i;

    public static class a extends n0.a.a.a.u0.h.b<o> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new o(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<o, b> implements Object {
        public int g;
        public List<c> h = Collections.emptyList();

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
            o p = p();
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
        public /* bridge */ /* synthetic */ b o(o oVar) {
            q(oVar);
            return this;
        }

        public o p() {
            o oVar = new o(this, null);
            if ((this.g & 1) == 1) {
                this.h = Collections.unmodifiableList(this.h);
                this.g &= -2;
            }
            oVar.g = this.h;
            return oVar;
        }

        public b q(o oVar) {
            if (oVar == o.j) {
                return this;
            }
            if (!oVar.g.isEmpty()) {
                if (this.h.isEmpty()) {
                    this.h = oVar.g;
                    this.g &= -2;
                } else {
                    if ((this.g & 1) != 1) {
                        this.h = new ArrayList(this.h);
                        this.g |= 1;
                    }
                    this.h.addAll(oVar.g);
                }
            }
            this.f = this.f.g(oVar.f);
            return this;
        }

        public b r(d dVar, f fVar) {
            Throwable th;
            o oVar;
            o oVar2 = null;
            try {
                o a = o.k.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                oVar = (o) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                oVar2 = oVar;
            }
            if (oVar2 != null) {
                q(oVar2);
            }
            throw th;
        }
    }

    static {
        o oVar = new o();
        j = oVar;
        oVar.g = Collections.emptyList();
    }

    public o() {
        this.h = -1;
        this.i = -1;
        this.f = n0.a.a.a.u0.h.c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.util.List<n0.a.a.a.u0.e.o$c> */
    /* JADX WARN: Multi-variable type inference failed */
    public o(d dVar, f fVar, a aVar) {
        this.h = -1;
        this.i = -1;
        this.g = Collections.emptyList();
        c.b t = n0.a.a.a.u0.h.c.t();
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
                        this.g.add(dVar.h(c.n, fVar));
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

    @Override // n0.a.a.a.u0.h.p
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

    @Override // n0.a.a.a.u0.h.p
    public p.a d() {
        b bVar = new b();
        bVar.q(this);
        return bVar;
    }

    @Override // n0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            eVar.r(1, this.g.get(i2));
        }
        eVar.u(this.f);
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // n0.a.a.a.u0.h.q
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

    public o(h.b bVar, a aVar) {
        super(bVar);
        this.h = -1;
        this.i = -1;
        this.f = bVar.f;
    }

    public static final class c extends h implements q {
        public static final c m;
        public static r<c> n = new a();
        public final n0.a.a.a.u0.h.c f;
        public int g;
        public int h;
        public int i;
        public EnumC0161c j;
        public byte k;
        public int l;

        public static class a extends n0.a.a.a.u0.h.b<c> {
            @Override // n0.a.a.a.u0.h.r
            public Object a(d dVar, f fVar) {
                return new c(dVar, fVar, null);
            }
        }

        public static final class b extends h.b<c, b> implements Object {
            public int g;
            public int h = -1;
            public int i;
            public EnumC0161c j = EnumC0161c.PACKAGE;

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
                c p = p();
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
            public /* bridge */ /* synthetic */ b o(c cVar) {
                q(cVar);
                return this;
            }

            public c p() {
                c cVar = new c(this, null);
                int i2 = this.g;
                int i3 = 1;
                if ((i2 & 1) != 1) {
                    i3 = 0;
                }
                cVar.h = this.h;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                cVar.i = this.i;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                cVar.j = this.j;
                cVar.g = i3;
                return cVar;
            }

            public b q(c cVar) {
                if (cVar == c.m) {
                    return this;
                }
                int i2 = cVar.g;
                boolean z = false;
                if ((i2 & 1) == 1) {
                    int i3 = cVar.h;
                    this.g |= 1;
                    this.h = i3;
                }
                if ((i2 & 2) == 2) {
                    int i4 = cVar.i;
                    this.g = 2 | this.g;
                    this.i = i4;
                }
                if ((i2 & 4) == 4) {
                    z = true;
                }
                if (z) {
                    EnumC0161c cVar2 = cVar.j;
                    Objects.requireNonNull(cVar2);
                    this.g = 4 | this.g;
                    this.j = cVar2;
                }
                this.f = this.f.g(cVar.f);
                return this;
            }

            public b r(d dVar, f fVar) {
                Throwable th;
                c cVar;
                c cVar2 = null;
                try {
                    c a = c.n.a(dVar, fVar);
                    if (a != null) {
                        q(a);
                    }
                    return this;
                } catch (j e) {
                    cVar = (c) e.f;
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    cVar2 = cVar;
                }
                if (cVar2 != null) {
                    q(cVar2);
                }
                throw th;
            }
        }

        /* renamed from: n0.a.a.a.u0.e.o$c$c  reason: collision with other inner class name */
        public enum EnumC0161c implements i.a {
            CLASS(0),
            PACKAGE(1),
            LOCAL(2);
            
            public final int f;

            /* access modifiers changed from: public */
            EnumC0161c(int i) {
                this.f = i;
            }

            public static EnumC0161c f(int i) {
                if (i == 0) {
                    return CLASS;
                }
                if (i == 1) {
                    return PACKAGE;
                }
                if (i != 2) {
                    return null;
                }
                return LOCAL;
            }

            @Override // n0.a.a.a.u0.h.i.a
            public final int g() {
                return this.f;
            }
        }

        static {
            c cVar = new c();
            m = cVar;
            cVar.h = -1;
            cVar.i = 0;
            cVar.j = EnumC0161c.PACKAGE;
        }

        public c() {
            this.k = -1;
            this.l = -1;
            this.f = n0.a.a.a.u0.h.c.f;
        }

        public c(d dVar, f fVar, a aVar) {
            this.k = -1;
            this.l = -1;
            this.h = -1;
            boolean z = false;
            this.i = 0;
            this.j = EnumC0161c.PACKAGE;
            c.b t = n0.a.a.a.u0.h.c.t();
            e k2 = e.k(t, 1);
            while (!z) {
                try {
                    int o = dVar.o();
                    if (o != 0) {
                        if (o == 8) {
                            this.g |= 1;
                            this.h = dVar.l();
                        } else if (o == 16) {
                            this.g |= 2;
                            this.i = dVar.l();
                        } else if (o == 24) {
                            int l2 = dVar.l();
                            EnumC0161c f2 = EnumC0161c.f(l2);
                            if (f2 == null) {
                                k2.y(o);
                                k2.y(l2);
                            } else {
                                this.g |= 4;
                                this.j = f2;
                            }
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
            try {
                k2.j();
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                this.f = t.g();
                throw th3;
            }
            this.f = t.g();
        }

        @Override // n0.a.a.a.u0.h.p
        public int b() {
            int i2 = this.l;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            if ((this.g & 1) == 1) {
                i3 = 0 + e.c(1, this.h);
            }
            if ((this.g & 2) == 2) {
                i3 += e.c(2, this.i);
            }
            if ((this.g & 4) == 4) {
                i3 += e.b(3, this.j.f);
            }
            int size = this.f.size() + i3;
            this.l = size;
            return size;
        }

        @Override // n0.a.a.a.u0.h.p
        public p.a d() {
            b bVar = new b();
            bVar.q(this);
            return bVar;
        }

        @Override // n0.a.a.a.u0.h.p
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
            eVar.u(this.f);
        }

        @Override // n0.a.a.a.u0.h.p
        public p.a j() {
            return new b();
        }

        @Override // n0.a.a.a.u0.h.q
        public final boolean k() {
            byte b2 = this.k;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (!((this.g & 2) == 2)) {
                this.k = 0;
                return false;
            }
            this.k = 1;
            return true;
        }

        public c(h.b bVar, a aVar) {
            super(bVar);
            this.k = -1;
            this.l = -1;
            this.f = bVar.f;
        }
    }
}
