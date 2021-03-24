package n0.a.a.a.u0.e;

import com.karumi.dexter.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n0.a.a.a.u0.e.q;
import n0.a.a.a.u0.h.a;
import n0.a.a.a.u0.h.c;
import n0.a.a.a.u0.h.d;
import n0.a.a.a.u0.h.e;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.j;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.h.v;

public final class r extends h.d<r> implements Object {
    public static final r t;
    public static n0.a.a.a.u0.h.r<r> u = new a();
    public final c g;
    public int h;
    public int i;
    public int j;
    public List<s> k;
    public q l;
    public int m;
    public q n;
    public int o;
    public List<b> p;
    public List<Integer> q;
    public byte r;
    public int s;

    public static class a extends n0.a.a.a.u0.h.b<r> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new r(dVar, fVar, null);
        }
    }

    public static final class b extends h.c<r, b> implements Object {
        public int i;
        public int j = 6;
        public int k;
        public List<s> l = Collections.emptyList();
        public q m;
        public int n;
        public q o;
        public int p;
        public List<b> q;
        public List<Integer> r;

        public b() {
            q qVar = q.y;
            this.m = qVar;
            this.o = qVar;
            this.q = Collections.emptyList();
            this.r = Collections.emptyList();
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
            r q2 = q();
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
            r((r) hVar);
            return this;
        }

        public r q() {
            r rVar = new r(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            rVar.i = this.j;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            rVar.j = this.k;
            if ((i2 & 4) == 4) {
                this.l = Collections.unmodifiableList(this.l);
                this.i &= -5;
            }
            rVar.k = this.l;
            if ((i2 & 8) == 8) {
                i3 |= 4;
            }
            rVar.l = this.m;
            if ((i2 & 16) == 16) {
                i3 |= 8;
            }
            rVar.m = this.n;
            if ((i2 & 32) == 32) {
                i3 |= 16;
            }
            rVar.n = this.o;
            if ((i2 & 64) == 64) {
                i3 |= 32;
            }
            rVar.o = this.p;
            if ((this.i & 128) == 128) {
                this.q = Collections.unmodifiableList(this.q);
                this.i &= -129;
            }
            rVar.p = this.q;
            if ((this.i & 256) == 256) {
                this.r = Collections.unmodifiableList(this.r);
                this.i &= -257;
            }
            rVar.q = this.r;
            rVar.h = i3;
            return rVar;
        }

        public b r(r rVar) {
            q qVar;
            q qVar2;
            if (rVar == r.t) {
                return this;
            }
            int i2 = rVar.h;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = rVar.i;
                this.i = 1 | this.i;
                this.j = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = rVar.j;
                this.i = 2 | this.i;
                this.k = i4;
            }
            if (!rVar.k.isEmpty()) {
                if (this.l.isEmpty()) {
                    this.l = rVar.k;
                    this.i &= -5;
                } else {
                    if ((this.i & 4) != 4) {
                        this.l = new ArrayList(this.l);
                        this.i |= 4;
                    }
                    this.l.addAll(rVar.k);
                }
            }
            if (rVar.s()) {
                q qVar3 = rVar.l;
                if ((this.i & 8) == 8 && (qVar2 = this.m) != q.y) {
                    qVar3 = m0.b.a.a.a.A(qVar2, qVar3);
                }
                this.m = qVar3;
                this.i |= 8;
            }
            if ((rVar.h & 8) == 8) {
                int i5 = rVar.m;
                this.i |= 16;
                this.n = i5;
            }
            if (rVar.r()) {
                q qVar4 = rVar.n;
                if ((this.i & 32) == 32 && (qVar = this.o) != q.y) {
                    qVar4 = m0.b.a.a.a.A(qVar, qVar4);
                }
                this.o = qVar4;
                this.i |= 32;
            }
            if ((rVar.h & 32) == 32) {
                z = true;
            }
            if (z) {
                int i6 = rVar.o;
                this.i |= 64;
                this.p = i6;
            }
            if (!rVar.p.isEmpty()) {
                if (this.q.isEmpty()) {
                    this.q = rVar.p;
                    this.i &= -129;
                } else {
                    if ((this.i & 128) != 128) {
                        this.q = new ArrayList(this.q);
                        this.i |= 128;
                    }
                    this.q.addAll(rVar.p);
                }
            }
            if (!rVar.q.isEmpty()) {
                if (this.r.isEmpty()) {
                    this.r = rVar.q;
                    this.i &= -257;
                } else {
                    if ((this.i & 256) != 256) {
                        this.r = new ArrayList(this.r);
                        this.i |= 256;
                    }
                    this.r.addAll(rVar.q);
                }
            }
            p(rVar);
            this.f = this.f.g(rVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            r rVar;
            r rVar2 = null;
            try {
                r a = r.u.a(dVar, fVar);
                if (a != null) {
                    r(a);
                }
                return this;
            } catch (j e) {
                rVar = (r) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                rVar2 = rVar;
            }
            if (rVar2 != null) {
                r(rVar2);
            }
            throw th;
        }
    }

    static {
        r rVar = new r();
        t = rVar;
        rVar.t();
    }

    public r() {
        this.r = -1;
        this.s = -1;
        this.g = c.f;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public r(d dVar, f fVar, a aVar) {
        Object obj;
        List list;
        Object obj2;
        this.r = -1;
        this.s = -1;
        t();
        c.b t2 = c.t();
        e k2 = e.k(t2, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                int o2 = dVar.o();
                q.c cVar = null;
                switch (o2) {
                    case 0:
                        z = true;
                        break;
                    case 8:
                        this.h |= 1;
                        this.i = dVar.l();
                        break;
                    case 16:
                        this.h |= 2;
                        this.j = dVar.l();
                        break;
                    case 26:
                        if (!(z2 & true)) {
                            this.k = new ArrayList();
                            z2 |= true;
                        }
                        list = this.k;
                        obj2 = s.s;
                        obj = dVar.h(obj2, fVar);
                        list.add(obj);
                        break;
                    case 34:
                        cVar = (this.h & 4) == 4 ? this.l.d() : cVar;
                        q qVar = (q) dVar.h(q.z, fVar);
                        this.l = qVar;
                        if (cVar != null) {
                            cVar.o(qVar);
                            this.l = cVar.q();
                        }
                        this.h |= 4;
                        break;
                    case 40:
                        this.h |= 8;
                        this.m = dVar.l();
                        break;
                    case 50:
                        cVar = (this.h & 16) == 16 ? this.n.d() : cVar;
                        q qVar2 = (q) dVar.h(q.z, fVar);
                        this.n = qVar2;
                        if (cVar != null) {
                            cVar.o(qVar2);
                            this.n = cVar.q();
                        }
                        this.h |= 16;
                        break;
                    case 56:
                        this.h |= 32;
                        this.o = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_editTextBackground:
                        if (!(z2 & true)) {
                            this.p = new ArrayList();
                            z2 |= true;
                        }
                        list = this.p;
                        obj2 = b.m;
                        obj = dVar.h(obj2, fVar);
                        list.add(obj);
                        break;
                    case 248:
                        if (!(z2 & true)) {
                            this.q = new ArrayList();
                            z2 |= true;
                        }
                        list = this.q;
                        obj = Integer.valueOf(dVar.l());
                        list.add(obj);
                        break;
                    case 250:
                        int d = dVar.d(dVar.l());
                        if (!(z2 & true) && dVar.b() > 0) {
                            this.q = new ArrayList();
                            z2 |= true;
                        }
                        while (dVar.b() > 0) {
                            this.q.add(Integer.valueOf(dVar.l()));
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
                    this.k = Collections.unmodifiableList(this.k);
                }
                if (z2 & true) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                if (z2 & true) {
                    this.q = Collections.unmodifiableList(this.q);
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
            this.k = Collections.unmodifiableList(this.k);
        }
        if (z2 & true) {
            this.p = Collections.unmodifiableList(this.p);
        }
        if (z2 & true) {
            this.q = Collections.unmodifiableList(this.q);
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
        int i2 = this.s;
        if (i2 != -1) {
            return i2;
        }
        int c = (this.h & 1) == 1 ? e.c(1, this.i) + 0 : 0;
        if ((this.h & 2) == 2) {
            c += e.c(2, this.j);
        }
        for (int i3 = 0; i3 < this.k.size(); i3++) {
            c += e.e(3, this.k.get(i3));
        }
        if ((this.h & 4) == 4) {
            c += e.e(4, this.l);
        }
        if ((this.h & 8) == 8) {
            c += e.c(5, this.m);
        }
        if ((this.h & 16) == 16) {
            c += e.e(6, this.n);
        }
        if ((this.h & 32) == 32) {
            c += e.c(7, this.o);
        }
        for (int i4 = 0; i4 < this.p.size(); i4++) {
            c += e.e(8, this.p.get(i4));
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.q.size(); i6++) {
            i5 += e.d(this.q.get(i6).intValue());
        }
        int size = this.g.size() + i() + (this.q.size() * 2) + c + i5;
        this.s = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.q
    public p c() {
        return t;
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
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            eVar.r(3, this.k.get(i2));
        }
        if ((this.h & 4) == 4) {
            eVar.r(4, this.l);
        }
        if ((this.h & 8) == 8) {
            eVar.p(5, this.m);
        }
        if ((this.h & 16) == 16) {
            eVar.r(6, this.n);
        }
        if ((this.h & 32) == 32) {
            eVar.p(7, this.o);
        }
        for (int i3 = 0; i3 < this.p.size(); i3++) {
            eVar.r(8, this.p.get(i3));
        }
        for (int i4 = 0; i4 < this.q.size(); i4++) {
            eVar.p(31, this.q.get(i4).intValue());
        }
        o2.a(200, eVar);
        eVar.u(this.g);
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // n0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.r;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!((this.h & 2) == 2)) {
            this.r = 0;
            return false;
        }
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            if (!this.k.get(i2).k()) {
                this.r = 0;
                return false;
            }
        }
        if (s() && !this.l.k()) {
            this.r = 0;
            return false;
        } else if (!r() || this.n.k()) {
            for (int i3 = 0; i3 < this.p.size(); i3++) {
                if (!this.p.get(i3).k()) {
                    this.r = 0;
                    return false;
                }
            }
            if (!h()) {
                this.r = 0;
                return false;
            }
            this.r = 1;
            return true;
        } else {
            this.r = 0;
            return false;
        }
    }

    public boolean r() {
        return (this.h & 16) == 16;
    }

    public boolean s() {
        return (this.h & 4) == 4;
    }

    public final void t() {
        this.i = 6;
        this.j = 0;
        this.k = Collections.emptyList();
        q qVar = q.y;
        this.l = qVar;
        this.m = 0;
        this.n = qVar;
        this.o = 0;
        this.p = Collections.emptyList();
        this.q = Collections.emptyList();
    }

    public r(h.c cVar, a aVar) {
        super(cVar);
        this.r = -1;
        this.s = -1;
        this.g = cVar.f;
    }
}
