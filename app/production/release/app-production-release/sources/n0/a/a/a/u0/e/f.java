package n0.a.a.a.u0.e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.e.h;
import n0.a.a.a.u0.h.a;
import n0.a.a.a.u0.h.c;
import n0.a.a.a.u0.h.e;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.i;
import n0.a.a.a.u0.h.j;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.h.q;
import n0.a.a.a.u0.h.r;
import n0.a.a.a.u0.h.v;

public final class f extends h implements q {
    public static final f n;
    public static r<f> o = new a();
    public final n0.a.a.a.u0.h.c f;
    public int g;
    public c h;
    public List<h> i;
    public h j;
    public d k;
    public byte l;
    public int m;

    public static class a extends n0.a.a.a.u0.h.b<f> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(n0.a.a.a.u0.h.d dVar, n0.a.a.a.u0.h.f fVar) {
            return new f(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<f, b> implements Object {
        public int g;
        public c h = c.RETURNS_CONSTANT;
        public List<h> i = Collections.emptyList();
        public h j = h.q;
        public d k = d.AT_MOST_ONCE;

        @Override // n0.a.a.a.u0.h.p.a, n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ p.a D(n0.a.a.a.u0.h.d dVar, n0.a.a.a.u0.h.f fVar) {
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
            f p = p();
            if (p.k()) {
                return p;
            }
            throw new v();
        }

        @Override // n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ a.AbstractC0166a m(n0.a.a.a.u0.h.d dVar, n0.a.a.a.u0.h.f fVar) {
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
        public /* bridge */ /* synthetic */ b o(f fVar) {
            q(fVar);
            return this;
        }

        public f p() {
            f fVar = new f(this, null);
            int i2 = this.g;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            fVar.h = this.h;
            if ((i2 & 2) == 2) {
                this.i = Collections.unmodifiableList(this.i);
                this.g &= -3;
            }
            fVar.i = this.i;
            if ((i2 & 4) == 4) {
                i3 |= 2;
            }
            fVar.j = this.j;
            if ((i2 & 8) == 8) {
                i3 |= 4;
            }
            fVar.k = this.k;
            fVar.g = i3;
            return fVar;
        }

        public b q(f fVar) {
            h hVar;
            if (fVar == f.n) {
                return this;
            }
            boolean z = true;
            if ((fVar.g & 1) == 1) {
                c cVar = fVar.h;
                Objects.requireNonNull(cVar);
                this.g |= 1;
                this.h = cVar;
            }
            if (!fVar.i.isEmpty()) {
                if (this.i.isEmpty()) {
                    this.i = fVar.i;
                    this.g &= -3;
                } else {
                    if ((this.g & 2) != 2) {
                        this.i = new ArrayList(this.i);
                        this.g |= 2;
                    }
                    this.i.addAll(fVar.i);
                }
            }
            if ((fVar.g & 2) == 2) {
                h hVar2 = fVar.j;
                if ((this.g & 4) == 4 && (hVar = this.j) != h.q) {
                    h.b bVar = new h.b();
                    bVar.q(hVar);
                    bVar.q(hVar2);
                    hVar2 = bVar.p();
                }
                this.j = hVar2;
                this.g |= 4;
            }
            if ((fVar.g & 4) != 4) {
                z = false;
            }
            if (z) {
                d dVar = fVar.k;
                Objects.requireNonNull(dVar);
                this.g |= 8;
                this.k = dVar;
            }
            this.f = this.f.g(fVar.f);
            return this;
        }

        public b r(n0.a.a.a.u0.h.d dVar, n0.a.a.a.u0.h.f fVar) {
            Throwable th;
            f fVar2;
            f fVar3 = null;
            try {
                f a = f.o.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                fVar2 = (f) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                fVar3 = fVar2;
            }
            if (fVar3 != null) {
                q(fVar3);
            }
            throw th;
        }
    }

    public enum c implements i.a {
        RETURNS_CONSTANT(0),
        CALLS(1),
        RETURNS_NOT_NULL(2);
        
        public final int f;

        /* access modifiers changed from: public */
        c(int i) {
            this.f = i;
        }

        public static c f(int i) {
            if (i == 0) {
                return RETURNS_CONSTANT;
            }
            if (i == 1) {
                return CALLS;
            }
            if (i != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }

        @Override // n0.a.a.a.u0.h.i.a
        public final int g() {
            return this.f;
        }
    }

    public enum d implements i.a {
        AT_MOST_ONCE(0),
        EXACTLY_ONCE(1),
        AT_LEAST_ONCE(2);
        
        public final int f;

        /* access modifiers changed from: public */
        d(int i) {
            this.f = i;
        }

        public static d f(int i) {
            if (i == 0) {
                return AT_MOST_ONCE;
            }
            if (i == 1) {
                return EXACTLY_ONCE;
            }
            if (i != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }

        @Override // n0.a.a.a.u0.h.i.a
        public final int g() {
            return this.f;
        }
    }

    static {
        f fVar = new f();
        n = fVar;
        fVar.h = c.RETURNS_CONSTANT;
        fVar.i = Collections.emptyList();
        fVar.j = h.q;
        fVar.k = d.AT_MOST_ONCE;
    }

    public f() {
        this.l = -1;
        this.m = -1;
        this.f = n0.a.a.a.u0.h.c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.util.List<n0.a.a.a.u0.e.h> */
    /* JADX WARN: Multi-variable type inference failed */
    public f(n0.a.a.a.u0.h.d dVar, n0.a.a.a.u0.h.f fVar, a aVar) {
        int l2;
        this.l = -1;
        this.m = -1;
        this.h = c.RETURNS_CONSTANT;
        this.i = Collections.emptyList();
        this.j = h.q;
        this.k = d.AT_MOST_ONCE;
        c.b t = n0.a.a.a.u0.h.c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    if (o2 == 8) {
                        l2 = dVar.l();
                        c f2 = c.f(l2);
                        if (f2 != null) {
                            this.g |= 1;
                            this.h = f2;
                        }
                    } else if (o2 == 18) {
                        if (!(z2 & true)) {
                            this.i = new ArrayList();
                            z2 |= true;
                        }
                        this.i.add(dVar.h(h.r, fVar));
                    } else if (o2 == 26) {
                        h.b bVar = null;
                        if ((this.g & 2) == 2) {
                            h hVar = this.j;
                            Objects.requireNonNull(hVar);
                            h.b bVar2 = new h.b();
                            bVar2.q(hVar);
                            bVar = bVar2;
                        }
                        h hVar2 = (h) dVar.h(h.r, fVar);
                        this.j = hVar2;
                        if (bVar != null) {
                            bVar.q(hVar2);
                            this.j = bVar.p();
                        }
                        this.g |= 2;
                    } else if (o2 == 32) {
                        l2 = dVar.l();
                        d f3 = d.f(l2);
                        if (f3 != null) {
                            this.g |= 4;
                            this.k = f3;
                        }
                    } else if (!dVar.r(o2, k2)) {
                    }
                    k2.y(o2);
                    k2.y(l2);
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
                    this.i = Collections.unmodifiableList(this.i);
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
            this.i = Collections.unmodifiableList(this.i);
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
        int i2 = this.m;
        if (i2 != -1) {
            return i2;
        }
        int b2 = (this.g & 1) == 1 ? e.b(1, this.h.f) + 0 : 0;
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            b2 += e.e(2, this.i.get(i3));
        }
        if ((this.g & 2) == 2) {
            b2 += e.e(3, this.j);
        }
        if ((this.g & 4) == 4) {
            b2 += e.b(4, this.k.f);
        }
        int size = this.f.size() + b2;
        this.m = size;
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
            eVar.n(1, this.h.f);
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            eVar.r(2, this.i.get(i2));
        }
        if ((this.g & 2) == 2) {
            eVar.r(3, this.j);
        }
        if ((this.g & 4) == 4) {
            eVar.n(4, this.k.f);
        }
        eVar.u(this.f);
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
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if (!this.i.get(i2).k()) {
                this.l = 0;
                return false;
            }
        }
        if (!((this.g & 2) == 2) || this.j.k()) {
            this.l = 1;
            return true;
        }
        this.l = 0;
        return false;
    }

    public f(h.b bVar, a aVar) {
        super(bVar);
        this.l = -1;
        this.m = -1;
        this.f = bVar.f;
    }
}
