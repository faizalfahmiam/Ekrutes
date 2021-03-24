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
import n0.a.a.a.u0.h.r;
import n0.a.a.a.u0.h.v;

public final class s extends h.d<s> implements Object {
    public static final s r;
    public static r<s> s = new a();
    public final n0.a.a.a.u0.h.c g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public c l;
    public List<q> m;
    public List<Integer> n;
    public int o;
    public byte p;
    public int q;

    public static class a extends n0.a.a.a.u0.h.b<s> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new s(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<s, b> implements Object {
        public int i;
        public int j;
        public int k;
        public boolean l;
        public c m = c.INV;
        public List<q> n = Collections.emptyList();
        public List<Integer> o = Collections.emptyList();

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
            s q = q();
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
            r((s) hVar);
            return this;
        }

        public s q() {
            s sVar = new s(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            sVar.i = this.j;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            sVar.j = this.k;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            sVar.k = this.l;
            if ((i2 & 8) == 8) {
                i3 |= 8;
            }
            sVar.l = this.m;
            if ((i2 & 16) == 16) {
                this.n = Collections.unmodifiableList(this.n);
                this.i &= -17;
            }
            sVar.m = this.n;
            if ((this.i & 32) == 32) {
                this.o = Collections.unmodifiableList(this.o);
                this.i &= -33;
            }
            sVar.n = this.o;
            sVar.h = i3;
            return sVar;
        }

        public b r(s sVar) {
            if (sVar == s.r) {
                return this;
            }
            int i2 = sVar.h;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = sVar.i;
                this.i |= 1;
                this.j = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = sVar.j;
                this.i = 2 | this.i;
                this.k = i4;
            }
            if ((i2 & 4) == 4) {
                boolean z2 = sVar.k;
                this.i = 4 | this.i;
                this.l = z2;
            }
            if ((i2 & 8) == 8) {
                z = true;
            }
            if (z) {
                c cVar = sVar.l;
                Objects.requireNonNull(cVar);
                this.i = 8 | this.i;
                this.m = cVar;
            }
            if (!sVar.m.isEmpty()) {
                if (this.n.isEmpty()) {
                    this.n = sVar.m;
                    this.i &= -17;
                } else {
                    if ((this.i & 16) != 16) {
                        this.n = new ArrayList(this.n);
                        this.i |= 16;
                    }
                    this.n.addAll(sVar.m);
                }
            }
            if (!sVar.n.isEmpty()) {
                if (this.o.isEmpty()) {
                    this.o = sVar.n;
                    this.i &= -33;
                } else {
                    if ((this.i & 32) != 32) {
                        this.o = new ArrayList(this.o);
                        this.i |= 32;
                    }
                    this.o.addAll(sVar.n);
                }
            }
            p(sVar);
            this.f = this.f.g(sVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            s sVar;
            s sVar2 = null;
            try {
                s a = s.s.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                sVar = (s) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                sVar2 = sVar;
            }
            if (sVar2 != null) {
                r(sVar2);
            }
            throw th;
        }
    }

    public enum c implements i.a {
        IN(0),
        OUT(1),
        INV(2);
        
        public final int f;

        /* access modifiers changed from: public */
        c(int i) {
            this.f = i;
        }

        public static c f(int i) {
            if (i == 0) {
                return IN;
            }
            if (i == 1) {
                return OUT;
            }
            if (i != 2) {
                return null;
            }
            return INV;
        }

        @Override // n0.a.a.a.u0.h.i.a
        public final int g() {
            return this.f;
        }
    }

    static {
        s sVar = new s();
        r = sVar;
        sVar.r();
    }

    public s() {
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.g = n0.a.a.a.u0.h.c.f;
    }

    public s(d dVar, f fVar, a aVar) {
        Object obj;
        List list;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        r();
        c.b t = n0.a.a.a.u0.h.c.t();
        e k2 = e.k(t, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    if (o2 == 8) {
                        this.h |= 1;
                        this.i = dVar.l();
                    } else if (o2 == 16) {
                        this.h |= 2;
                        this.j = dVar.l();
                    } else if (o2 == 24) {
                        this.h |= 4;
                        this.k = dVar.e();
                    } else if (o2 != 32) {
                        if (o2 == 42) {
                            if (!(z2 & true)) {
                                this.m = new ArrayList();
                                z2 |= true;
                            }
                            list = this.m;
                            obj = dVar.h(q.z, fVar);
                        } else if (o2 == 48) {
                            if (!(z2 & true)) {
                                this.n = new ArrayList();
                                z2 |= true;
                            }
                            list = this.n;
                            obj = Integer.valueOf(dVar.l());
                        } else if (o2 == 50) {
                            int d = dVar.d(dVar.l());
                            if (!(z2 & true) && dVar.b() > 0) {
                                this.n = new ArrayList();
                                z2 |= true;
                            }
                            while (dVar.b() > 0) {
                                this.n.add(Integer.valueOf(dVar.l()));
                            }
                            dVar.i = d;
                            dVar.p();
                        } else if (!p(dVar, k2, fVar, o2)) {
                        }
                        list.add(obj);
                    } else {
                        int l2 = dVar.l();
                        c f = c.f(l2);
                        if (f == null) {
                            k2.y(o2);
                            k2.y(l2);
                        } else {
                            this.h |= 8;
                            this.l = f;
                        }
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
                    this.g = t.g();
                    throw th2;
                }
                this.g = t.g();
                this.f.i();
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
            this.g = t.g();
            throw th3;
        }
        this.g = t.g();
        this.f.i();
    }

    @Override // n0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.q;
        if (i2 != -1) {
            return i2;
        }
        int c2 = (this.h & 1) == 1 ? e.c(1, this.i) + 0 : 0;
        if ((this.h & 2) == 2) {
            c2 += e.c(2, this.j);
        }
        if ((this.h & 4) == 4) {
            c2 += e.i(3) + 1;
        }
        if ((this.h & 8) == 8) {
            c2 += e.b(4, this.l.f);
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            c2 += e.e(5, this.m.get(i3));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.n.size(); i5++) {
            i4 += e.d(this.n.get(i5).intValue());
        }
        int i6 = c2 + i4;
        if (!this.n.isEmpty()) {
            i6 = i6 + 1 + e.d(i4);
        }
        this.o = i4;
        int size = this.g.size() + i() + i6;
        this.q = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.q
    public p c() {
        return r;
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
        if ((this.h & 2) == 2) {
            eVar.p(2, this.j);
        }
        if ((this.h & 4) == 4) {
            boolean z = this.k;
            eVar.y(24);
            eVar.t(z ? 1 : 0);
        }
        if ((this.h & 8) == 8) {
            eVar.n(4, this.l.f);
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            eVar.r(5, this.m.get(i2));
        }
        if (this.n.size() > 0) {
            eVar.y(50);
            eVar.y(this.o);
        }
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            eVar.q(this.n.get(i3).intValue());
        }
        o2.a(1000, eVar);
        eVar.u(this.g);
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // n0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.p;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        int i2 = this.h;
        if (!((i2 & 1) == 1)) {
            this.p = 0;
            return false;
        }
        if (!((i2 & 2) == 2)) {
            this.p = 0;
            return false;
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            if (!this.m.get(i3).k()) {
                this.p = 0;
                return false;
            }
        }
        if (!h()) {
            this.p = 0;
            return false;
        }
        this.p = 1;
        return true;
    }

    public final void r() {
        this.i = 0;
        this.j = 0;
        this.k = false;
        this.l = c.INV;
        this.m = Collections.emptyList();
        this.n = Collections.emptyList();
    }

    public s(h.c cVar, a aVar) {
        super(cVar);
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.g = cVar.f;
    }
}
