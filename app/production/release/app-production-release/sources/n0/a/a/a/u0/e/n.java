package n0.a.a.a.u0.e;

import com.karumi.dexter.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.e.q;
import n0.a.a.a.u0.e.u;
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

public final class n extends h.d<n> implements Object {
    public static final n w;
    public static r<n> x = new a();
    public final c g;
    public int h;
    public int i;
    public int j;
    public int k;
    public q l;
    public int m;
    public List<s> n;
    public q o;
    public int p;
    public u q;
    public int r;
    public int s;
    public List<Integer> t;
    public byte u;
    public int v;

    public static class a extends n0.a.a.a.u0.h.b<n> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new n(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<n, b> implements Object {
        public int i;
        public int j = 518;
        public int k = 2054;
        public int l;
        public q m;
        public int n;
        public List<s> o;
        public q p;
        public int q;
        public u r;
        public int s;
        public int t;
        public List<Integer> u;

        public b() {
            q qVar = q.y;
            this.m = qVar;
            this.o = Collections.emptyList();
            this.p = qVar;
            this.r = u.q;
            this.u = Collections.emptyList();
        }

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
            n q2 = q();
            if (q2.k()) {
                return q2;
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
            r((n) hVar);
            return this;
        }

        public n q() {
            n nVar = new n(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            nVar.i = this.j;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            nVar.j = this.k;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            nVar.k = this.l;
            if ((i2 & 8) == 8) {
                i3 |= 8;
            }
            nVar.l = this.m;
            if ((i2 & 16) == 16) {
                i3 |= 16;
            }
            nVar.m = this.n;
            if ((i2 & 32) == 32) {
                this.o = Collections.unmodifiableList(this.o);
                this.i &= -33;
            }
            nVar.n = this.o;
            if ((i2 & 64) == 64) {
                i3 |= 32;
            }
            nVar.o = this.p;
            if ((i2 & 128) == 128) {
                i3 |= 64;
            }
            nVar.p = this.q;
            if ((i2 & 256) == 256) {
                i3 |= 128;
            }
            nVar.q = this.r;
            if ((i2 & 512) == 512) {
                i3 |= 256;
            }
            nVar.r = this.s;
            if ((i2 & 1024) == 1024) {
                i3 |= 512;
            }
            nVar.s = this.t;
            if ((this.i & 2048) == 2048) {
                this.u = Collections.unmodifiableList(this.u);
                this.i &= -2049;
            }
            nVar.t = this.u;
            nVar.h = i3;
            return nVar;
        }

        public b r(n nVar) {
            u uVar;
            q qVar;
            q qVar2;
            if (nVar == n.w) {
                return this;
            }
            int i2 = nVar.h;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = nVar.i;
                this.i = 1 | this.i;
                this.j = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = nVar.j;
                this.i = 2 | this.i;
                this.k = i4;
            }
            if ((i2 & 4) == 4) {
                int i5 = nVar.k;
                this.i = 4 | this.i;
                this.l = i5;
            }
            if (nVar.t()) {
                q qVar3 = nVar.l;
                if ((this.i & 8) == 8 && (qVar2 = this.m) != q.y) {
                    qVar3 = m0.b.a.a.a.A(qVar2, qVar3);
                }
                this.m = qVar3;
                this.i |= 8;
            }
            if ((nVar.h & 16) == 16) {
                int i6 = nVar.m;
                this.i = 16 | this.i;
                this.n = i6;
            }
            if (!nVar.n.isEmpty()) {
                if (this.o.isEmpty()) {
                    this.o = nVar.n;
                    this.i &= -33;
                } else {
                    if ((this.i & 32) != 32) {
                        this.o = new ArrayList(this.o);
                        this.i |= 32;
                    }
                    this.o.addAll(nVar.n);
                }
            }
            if (nVar.r()) {
                q qVar4 = nVar.o;
                if ((this.i & 64) == 64 && (qVar = this.p) != q.y) {
                    qVar4 = m0.b.a.a.a.A(qVar, qVar4);
                }
                this.p = qVar4;
                this.i |= 64;
            }
            if (nVar.s()) {
                int i7 = nVar.p;
                this.i |= 128;
                this.q = i7;
            }
            if ((nVar.h & 128) == 128) {
                u uVar2 = nVar.q;
                if ((this.i & 256) == 256 && (uVar = this.r) != u.q) {
                    u.b bVar = new u.b();
                    bVar.r(uVar);
                    bVar.r(uVar2);
                    uVar2 = bVar.q();
                }
                this.r = uVar2;
                this.i |= 256;
            }
            int i8 = nVar.h;
            if ((i8 & 256) == 256) {
                int i9 = nVar.r;
                this.i |= 512;
                this.s = i9;
            }
            if ((i8 & 512) == 512) {
                z = true;
            }
            if (z) {
                int i10 = nVar.s;
                this.i |= 1024;
                this.t = i10;
            }
            if (!nVar.t.isEmpty()) {
                if (this.u.isEmpty()) {
                    this.u = nVar.t;
                    this.i &= -2049;
                } else {
                    if ((this.i & 2048) != 2048) {
                        this.u = new ArrayList(this.u);
                        this.i |= 2048;
                    }
                    this.u.addAll(nVar.t);
                }
            }
            p(nVar);
            this.f = this.f.g(nVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            n nVar;
            n nVar2 = null;
            try {
                n a = n.x.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                nVar = (n) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                nVar2 = nVar;
            }
            if (nVar2 != null) {
                r(nVar2);
            }
            throw th;
        }
    }

    static {
        n nVar = new n();
        w = nVar;
        nVar.u();
    }

    public n() {
        this.u = -1;
        this.v = -1;
        this.g = c.f;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public n(d dVar, f fVar, a aVar) {
        int i2;
        Object obj;
        List list;
        this.u = -1;
        this.v = -1;
        u();
        c.b t2 = c.t();
        e k2 = e.k(t2, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                q.c cVar = null;
                u.b bVar = null;
                q.c y = null;
                switch (o2) {
                    case 0:
                        z = true;
                        break;
                    case 8:
                        this.h |= 2;
                        this.j = dVar.l();
                        break;
                    case 16:
                        this.h |= 4;
                        this.k = dVar.l();
                        break;
                    case 26:
                        i2 = 8;
                        cVar = (this.h & 8) == 8 ? this.l.d() : cVar;
                        q qVar = (q) dVar.h(q.z, fVar);
                        this.l = qVar;
                        if (cVar != null) {
                            cVar.o(qVar);
                            this.l = cVar.q();
                        }
                        this.h |= i2;
                        break;
                    case 34:
                        if (!(z2 & true)) {
                            this.n = new ArrayList();
                            z2 |= true;
                        }
                        list = this.n;
                        obj = dVar.h(s.s, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 42:
                        y = (this.h & 32) == 32 ? this.o.d() : y;
                        q qVar2 = (q) dVar.h(q.z, fVar);
                        this.o = qVar2;
                        if (y != null) {
                            y.o(qVar2);
                            this.o = y.q();
                        }
                        this.h |= 32;
                        break;
                    case 50:
                        i2 = 128;
                        if ((this.h & 128) == 128) {
                            u uVar = this.q;
                            Objects.requireNonNull(uVar);
                            bVar = new u.b();
                            bVar.r(uVar);
                        }
                        u uVar2 = (u) dVar.h(u.r, fVar);
                        this.q = uVar2;
                        if (bVar != null) {
                            bVar.r(uVar2);
                            this.q = bVar.q();
                        }
                        this.h |= i2;
                        break;
                    case 56:
                        this.h |= 256;
                        this.r = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_dropDownListViewStyle:
                        this.h |= 512;
                        this.s = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
                        this.h |= 16;
                        this.m = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
                        this.h |= 64;
                        this.p = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_popupWindowStyle:
                        this.h |= 1;
                        this.i = dVar.l();
                        break;
                    case 248:
                        if (!(z2 & true)) {
                            this.t = new ArrayList();
                            z2 |= true;
                        }
                        list = this.t;
                        obj = Integer.valueOf(dVar.l());
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 250:
                        int d = dVar.d(dVar.l());
                        if (!(z2 & true) && dVar.b() > 0) {
                            this.t = new ArrayList();
                            z2 |= true;
                        }
                        while (dVar.b() > 0) {
                            this.t.add(Integer.valueOf(dVar.l()));
                        }
                        dVar.i = d;
                        dVar.p();
                        break;
                    default:
                        if (p(dVar, k2, fVar, o2)) {
                            break;
                        }
                        z = true;
                        break;
                }
            } catch (j e) {
                e.f = this;
                throw e;
            } catch (IOException e2) {
                j jVar = new j(e2.getMessage());
                jVar.f = this;
                throw jVar;
            } catch (Throwable th) {
                if (z2 & true) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if (z2 & true) {
                    this.t = Collections.unmodifiableList(this.t);
                }
                try {
                    k2.j();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.g = t2.g();
                    throw th2;
                }
                this.g = t2.g();
                this.f.i();
                throw th;
            }
        }
        if (z2 & true) {
            this.n = Collections.unmodifiableList(this.n);
        }
        if (z2 & true) {
            this.t = Collections.unmodifiableList(this.t);
        }
        try {
            k2.j();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.g = t2.g();
            throw th3;
        }
        this.g = t2.g();
        this.f.i();
    }

    @Override // n0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.v;
        if (i2 != -1) {
            return i2;
        }
        int c = (this.h & 2) == 2 ? e.c(1, this.j) + 0 : 0;
        if ((this.h & 4) == 4) {
            c += e.c(2, this.k);
        }
        if ((this.h & 8) == 8) {
            c += e.e(3, this.l);
        }
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            c += e.e(4, this.n.get(i3));
        }
        if ((this.h & 32) == 32) {
            c += e.e(5, this.o);
        }
        if ((this.h & 128) == 128) {
            c += e.e(6, this.q);
        }
        if ((this.h & 256) == 256) {
            c += e.c(7, this.r);
        }
        if ((this.h & 512) == 512) {
            c += e.c(8, this.s);
        }
        if ((this.h & 16) == 16) {
            c += e.c(9, this.m);
        }
        if ((this.h & 64) == 64) {
            c += e.c(10, this.p);
        }
        if ((this.h & 1) == 1) {
            c += e.c(11, this.i);
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.t.size(); i5++) {
            i4 += e.d(this.t.get(i5).intValue());
        }
        int size = this.g.size() + i() + (this.t.size() * 2) + c + i4;
        this.v = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.q
    public p c() {
        return w;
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
        if ((this.h & 2) == 2) {
            eVar.p(1, this.j);
        }
        if ((this.h & 4) == 4) {
            eVar.p(2, this.k);
        }
        if ((this.h & 8) == 8) {
            eVar.r(3, this.l);
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            eVar.r(4, this.n.get(i2));
        }
        if ((this.h & 32) == 32) {
            eVar.r(5, this.o);
        }
        if ((this.h & 128) == 128) {
            eVar.r(6, this.q);
        }
        if ((this.h & 256) == 256) {
            eVar.p(7, this.r);
        }
        if ((this.h & 512) == 512) {
            eVar.p(8, this.s);
        }
        if ((this.h & 16) == 16) {
            eVar.p(9, this.m);
        }
        if ((this.h & 64) == 64) {
            eVar.p(10, this.p);
        }
        if ((this.h & 1) == 1) {
            eVar.p(11, this.i);
        }
        for (int i3 = 0; i3 < this.t.size(); i3++) {
            eVar.p(31, this.t.get(i3).intValue());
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
        byte b2 = this.u;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!((this.h & 4) == 4)) {
            this.u = 0;
            return false;
        } else if (!t() || this.l.k()) {
            for (int i2 = 0; i2 < this.n.size(); i2++) {
                if (!this.n.get(i2).k()) {
                    this.u = 0;
                    return false;
                }
            }
            if (r() && !this.o.k()) {
                this.u = 0;
                return false;
            } else if (((this.h & 128) == 128) && !this.q.k()) {
                this.u = 0;
                return false;
            } else if (!h()) {
                this.u = 0;
                return false;
            } else {
                this.u = 1;
                return true;
            }
        } else {
            this.u = 0;
            return false;
        }
    }

    public boolean r() {
        return (this.h & 32) == 32;
    }

    public boolean s() {
        return (this.h & 64) == 64;
    }

    public boolean t() {
        return (this.h & 8) == 8;
    }

    public final void u() {
        this.i = 518;
        this.j = 2054;
        this.k = 0;
        q qVar = q.y;
        this.l = qVar;
        this.m = 0;
        this.n = Collections.emptyList();
        this.o = qVar;
        this.p = 0;
        this.q = u.q;
        this.r = 0;
        this.s = 0;
        this.t = Collections.emptyList();
    }

    public n(h.c cVar, a aVar) {
        super(cVar);
        this.u = -1;
        this.v = -1;
        this.g = cVar.f;
    }
}
