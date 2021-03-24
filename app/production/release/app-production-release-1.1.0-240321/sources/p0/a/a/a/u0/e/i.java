package p0.a.a.a.u0.e;

import com.karumi.dexter.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.e.e;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.e.t;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class i extends h.d<i> implements Object {
    public static final i w;
    public static r<i> x = new a();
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
    public List<u> q;
    public t r;
    public List<Integer> s;
    public e t;
    public byte u;
    public int v;

    public static class a extends p0.a.a.a.u0.h.b<i> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new i(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<i, b> implements Object {
        public int i;
        public int j = 6;
        public int k = 6;
        public int l;
        public q m;
        public int n;
        public List<s> o;
        public q p;
        public int q;
        public List<u> r;
        public t s;
        public List<Integer> t;
        public e u;

        public b() {
            q qVar = q.y;
            this.m = qVar;
            this.o = Collections.emptyList();
            this.p = qVar;
            this.r = Collections.emptyList();
            this.s = t.l;
            this.t = Collections.emptyList();
            this.u = e.j;
        }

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
            i q2 = q();
            if (q2.k()) {
                return q2;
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
            r((i) hVar);
            return this;
        }

        public i q() {
            i iVar = new i(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            iVar.i = this.j;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            iVar.j = this.k;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            iVar.k = this.l;
            if ((i2 & 8) == 8) {
                i3 |= 8;
            }
            iVar.l = this.m;
            if ((i2 & 16) == 16) {
                i3 |= 16;
            }
            iVar.m = this.n;
            if ((i2 & 32) == 32) {
                this.o = Collections.unmodifiableList(this.o);
                this.i &= -33;
            }
            iVar.n = this.o;
            if ((i2 & 64) == 64) {
                i3 |= 32;
            }
            iVar.o = this.p;
            if ((i2 & 128) == 128) {
                i3 |= 64;
            }
            iVar.p = this.q;
            if ((this.i & 256) == 256) {
                this.r = Collections.unmodifiableList(this.r);
                this.i &= -257;
            }
            iVar.q = this.r;
            if ((i2 & 512) == 512) {
                i3 |= 128;
            }
            iVar.r = this.s;
            if ((this.i & 1024) == 1024) {
                this.t = Collections.unmodifiableList(this.t);
                this.i &= -1025;
            }
            iVar.s = this.t;
            if ((i2 & 2048) == 2048) {
                i3 |= 256;
            }
            iVar.t = this.u;
            iVar.h = i3;
            return iVar;
        }

        public b r(i iVar) {
            e eVar;
            t tVar;
            q qVar;
            q qVar2;
            if (iVar == i.w) {
                return this;
            }
            int i2 = iVar.h;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = iVar.i;
                this.i = 1 | this.i;
                this.j = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = iVar.j;
                this.i = 2 | this.i;
                this.k = i4;
            }
            if ((i2 & 4) == 4) {
                int i5 = iVar.k;
                this.i = 4 | this.i;
                this.l = i5;
            }
            if (iVar.t()) {
                q qVar3 = iVar.l;
                if ((this.i & 8) == 8 && (qVar2 = this.m) != q.y) {
                    qVar3 = o0.b.a.a.a.A(qVar2, qVar3);
                }
                this.m = qVar3;
                this.i |= 8;
            }
            if ((iVar.h & 16) == 16) {
                int i6 = iVar.m;
                this.i = 16 | this.i;
                this.n = i6;
            }
            if (!iVar.n.isEmpty()) {
                if (this.o.isEmpty()) {
                    this.o = iVar.n;
                    this.i &= -33;
                } else {
                    if ((this.i & 32) != 32) {
                        this.o = new ArrayList(this.o);
                        this.i |= 32;
                    }
                    this.o.addAll(iVar.n);
                }
            }
            if (iVar.r()) {
                q qVar4 = iVar.o;
                if ((this.i & 64) == 64 && (qVar = this.p) != q.y) {
                    qVar4 = o0.b.a.a.a.A(qVar, qVar4);
                }
                this.p = qVar4;
                this.i |= 64;
            }
            if (iVar.s()) {
                int i7 = iVar.p;
                this.i |= 128;
                this.q = i7;
            }
            if (!iVar.q.isEmpty()) {
                if (this.r.isEmpty()) {
                    this.r = iVar.q;
                    this.i &= -257;
                } else {
                    if ((this.i & 256) != 256) {
                        this.r = new ArrayList(this.r);
                        this.i |= 256;
                    }
                    this.r.addAll(iVar.q);
                }
            }
            if ((iVar.h & 128) == 128) {
                t tVar2 = iVar.r;
                if ((this.i & 512) == 512 && (tVar = this.s) != t.l) {
                    t.b h = t.h(tVar);
                    h.q(tVar2);
                    tVar2 = h.p();
                }
                this.s = tVar2;
                this.i |= 512;
            }
            if (!iVar.s.isEmpty()) {
                if (this.t.isEmpty()) {
                    this.t = iVar.s;
                    this.i &= -1025;
                } else {
                    if ((this.i & 1024) != 1024) {
                        this.t = new ArrayList(this.t);
                        this.i |= 1024;
                    }
                    this.t.addAll(iVar.s);
                }
            }
            if ((iVar.h & 256) == 256) {
                z = true;
            }
            if (z) {
                e eVar2 = iVar.t;
                if ((this.i & 2048) == 2048 && (eVar = this.u) != e.j) {
                    e.b bVar = new e.b();
                    bVar.q(eVar);
                    bVar.q(eVar2);
                    eVar2 = bVar.p();
                }
                this.u = eVar2;
                this.i |= 2048;
            }
            p(iVar);
            this.f = this.f.g(iVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            i iVar;
            i iVar2 = null;
            try {
                i a = i.x.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                iVar = (i) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                iVar2 = iVar;
            }
            if (iVar2 != null) {
                r(iVar2);
            }
            throw th;
        }
    }

    static {
        i iVar = new i();
        w = iVar;
        iVar.u();
    }

    public i() {
        this.u = -1;
        this.v = -1;
        this.g = c.f;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public i(d dVar, f fVar, a aVar) {
        int i2;
        Object obj;
        List list;
        Object obj2;
        this.u = -1;
        this.v = -1;
        u();
        c.b t2 = c.t();
        p0.a.a.a.u0.h.e k2 = p0.a.a.a.u0.h.e.k(t2, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                q.c cVar = null;
                e.b bVar = null;
                t.b bVar2 = null;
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
                        obj2 = s.s;
                        obj = dVar.h(obj2 == 1 ? 1 : 0, fVar);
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
                        if (!(z2 & true)) {
                            this.q = new ArrayList();
                            z2 |= true;
                        }
                        list = this.q;
                        obj2 = u.r;
                        obj = dVar.h(obj2 == 1 ? 1 : 0, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 56:
                        this.h |= 16;
                        this.m = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_dropDownListViewStyle:
                        this.h |= 64;
                        this.p = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
                        this.h |= 1;
                        this.i = dVar.l();
                        break;
                    case 242:
                        i2 = 128;
                        if ((this.h & 128) == 128) {
                            t tVar = this.r;
                            Objects.requireNonNull(tVar);
                            bVar2 = t.h(tVar);
                        }
                        t tVar2 = (t) dVar.h(t.m, fVar);
                        this.r = tVar2;
                        if (bVar2 != null) {
                            bVar2.q(tVar2);
                            this.r = bVar2.p();
                        }
                        this.h |= i2;
                        break;
                    case 248:
                        if (!(z2 & true)) {
                            this.s = new ArrayList();
                            z2 |= true;
                        }
                        list = this.s;
                        obj = Integer.valueOf(dVar.l());
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 250:
                        int d = dVar.d(dVar.l());
                        if (!(z2 & true) && dVar.b() > 0) {
                            this.s = new ArrayList();
                            z2 |= true;
                        }
                        while (dVar.b() > 0) {
                            this.s.add(Integer.valueOf(dVar.l()));
                        }
                        dVar.i = d;
                        dVar.p();
                        break;
                    case 258:
                        if ((this.h & 256) == 256) {
                            e eVar = this.t;
                            Objects.requireNonNull(eVar);
                            bVar = new e.b();
                            bVar.q(eVar);
                        }
                        e eVar2 = (e) dVar.h(e.k, fVar);
                        this.t = eVar2;
                        if (bVar != null) {
                            bVar.q(eVar2);
                            this.t = bVar.p();
                        }
                        this.h |= 256;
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
                    this.q = Collections.unmodifiableList(this.q);
                }
                if (z2 & true) {
                    this.s = Collections.unmodifiableList(this.s);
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
            this.q = Collections.unmodifiableList(this.q);
        }
        if (z2 & true) {
            this.s = Collections.unmodifiableList(this.s);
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

    @Override // p0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.v;
        if (i2 != -1) {
            return i2;
        }
        int c = (this.h & 2) == 2 ? p0.a.a.a.u0.h.e.c(1, this.j) + 0 : 0;
        if ((this.h & 4) == 4) {
            c += p0.a.a.a.u0.h.e.c(2, this.k);
        }
        if ((this.h & 8) == 8) {
            c += p0.a.a.a.u0.h.e.e(3, this.l);
        }
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            c += p0.a.a.a.u0.h.e.e(4, this.n.get(i3));
        }
        if ((this.h & 32) == 32) {
            c += p0.a.a.a.u0.h.e.e(5, this.o);
        }
        for (int i4 = 0; i4 < this.q.size(); i4++) {
            c += p0.a.a.a.u0.h.e.e(6, this.q.get(i4));
        }
        if ((this.h & 16) == 16) {
            c += p0.a.a.a.u0.h.e.c(7, this.m);
        }
        if ((this.h & 64) == 64) {
            c += p0.a.a.a.u0.h.e.c(8, this.p);
        }
        if ((this.h & 1) == 1) {
            c += p0.a.a.a.u0.h.e.c(9, this.i);
        }
        if ((this.h & 128) == 128) {
            c += p0.a.a.a.u0.h.e.e(30, this.r);
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.s.size(); i6++) {
            i5 += p0.a.a.a.u0.h.e.d(this.s.get(i6).intValue());
        }
        int size = (this.s.size() * 2) + c + i5;
        if ((this.h & 256) == 256) {
            size += p0.a.a.a.u0.h.e.e(32, this.t);
        }
        int size2 = this.g.size() + i() + size;
        this.v = size2;
        return size2;
    }

    @Override // p0.a.a.a.u0.h.q
    public p c() {
        return w;
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a d() {
        b bVar = new b();
        bVar.r(this);
        return bVar;
    }

    @Override // p0.a.a.a.u0.h.p
    public void e(p0.a.a.a.u0.h.e eVar) {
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
        for (int i3 = 0; i3 < this.q.size(); i3++) {
            eVar.r(6, this.q.get(i3));
        }
        if ((this.h & 16) == 16) {
            eVar.p(7, this.m);
        }
        if ((this.h & 64) == 64) {
            eVar.p(8, this.p);
        }
        if ((this.h & 1) == 1) {
            eVar.p(9, this.i);
        }
        if ((this.h & 128) == 128) {
            eVar.r(30, this.r);
        }
        for (int i4 = 0; i4 < this.s.size(); i4++) {
            eVar.p(31, this.s.get(i4).intValue());
        }
        if ((this.h & 256) == 256) {
            eVar.r(32, this.t);
        }
        o2.a(19000, eVar);
        eVar.u(this.g);
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // p0.a.a.a.u0.h.q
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
            if (!r() || this.o.k()) {
                for (int i3 = 0; i3 < this.q.size(); i3++) {
                    if (!this.q.get(i3).k()) {
                        this.u = 0;
                        return false;
                    }
                }
                if (((this.h & 128) == 128) && !this.r.k()) {
                    this.u = 0;
                    return false;
                } else if (((this.h & 256) == 256) && !this.t.k()) {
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
        this.i = 6;
        this.j = 6;
        this.k = 0;
        q qVar = q.y;
        this.l = qVar;
        this.m = 0;
        this.n = Collections.emptyList();
        this.o = qVar;
        this.p = 0;
        this.q = Collections.emptyList();
        this.r = t.l;
        this.s = Collections.emptyList();
        this.t = e.j;
    }

    public i(h.c cVar, a aVar) {
        super(cVar);
        this.u = -1;
        this.v = -1;
        this.g = cVar.f;
    }
}
