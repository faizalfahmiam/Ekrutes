package n0.a.a.a.u0.e;

import com.karumi.dexter.R;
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

public final class q extends h.d<q> implements Object {
    public static final q y;
    public static r<q> z = new a();
    public final n0.a.a.a.u0.h.c g;
    public int h;
    public List<b> i;
    public boolean j;
    public int k;
    public q l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public q r;
    public int s;
    public q t;
    public int u;
    public int v;
    public byte w;
    public int x;

    public static class a extends n0.a.a.a.u0.h.b<q> {
        @Override // n0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new q(dVar, fVar, null);
        }
    }

    public static final class c extends h.c<q, c> implements Object {
        public int i;
        public List<b> j = Collections.emptyList();
        public boolean k;
        public int l;
        public q m;
        public int n;
        public int o;
        public int p;
        public int q;
        public int r;
        public q s;
        public int t;
        public q u;
        public int v;
        public int w;

        public c() {
            q qVar = q.y;
            this.m = qVar;
            this.s = qVar;
            this.u = qVar;
        }

        @Override // n0.a.a.a.u0.h.p.a, n0.a.a.a.u0.h.a.AbstractC0166a
        public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
            s(dVar, fVar);
            return this;
        }

        @Override // n0.a.a.a.u0.h.h.b, java.lang.Object
        public Object clone() {
            c cVar = new c();
            cVar.o(q());
            return cVar;
        }

        @Override // n0.a.a.a.u0.h.p.a
        public p g() {
            q q2 = q();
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
            c cVar = new c();
            cVar.o(q());
            return cVar;
        }

        public q q() {
            q qVar = new q(this, null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) == 1) {
                this.j = Collections.unmodifiableList(this.j);
                this.i &= -2;
            }
            qVar.i = this.j;
            if ((i2 & 2) != 2) {
                i3 = 0;
            }
            qVar.j = this.k;
            if ((i2 & 4) == 4) {
                i3 |= 2;
            }
            qVar.k = this.l;
            if ((i2 & 8) == 8) {
                i3 |= 4;
            }
            qVar.l = this.m;
            if ((i2 & 16) == 16) {
                i3 |= 8;
            }
            qVar.m = this.n;
            if ((i2 & 32) == 32) {
                i3 |= 16;
            }
            qVar.n = this.o;
            if ((i2 & 64) == 64) {
                i3 |= 32;
            }
            qVar.o = this.p;
            if ((i2 & 128) == 128) {
                i3 |= 64;
            }
            qVar.p = this.q;
            if ((i2 & 256) == 256) {
                i3 |= 128;
            }
            qVar.q = this.r;
            if ((i2 & 512) == 512) {
                i3 |= 256;
            }
            qVar.r = this.s;
            if ((i2 & 1024) == 1024) {
                i3 |= 512;
            }
            qVar.s = this.t;
            if ((i2 & 2048) == 2048) {
                i3 |= 1024;
            }
            qVar.t = this.u;
            if ((i2 & 4096) == 4096) {
                i3 |= 2048;
            }
            qVar.u = this.v;
            if ((i2 & 8192) == 8192) {
                i3 |= 4096;
            }
            qVar.v = this.w;
            qVar.h = i3;
            return qVar;
        }

        /* renamed from: r */
        public c o(q qVar) {
            q qVar2;
            q qVar3;
            q qVar4;
            q qVar5 = q.y;
            if (qVar == qVar5) {
                return this;
            }
            boolean z = true;
            if (!qVar.i.isEmpty()) {
                if (this.j.isEmpty()) {
                    this.j = qVar.i;
                    this.i &= -2;
                } else {
                    if ((this.i & 1) != 1) {
                        this.j = new ArrayList(this.j);
                        this.i |= 1;
                    }
                    this.j.addAll(qVar.i);
                }
            }
            int i2 = qVar.h;
            if ((i2 & 1) == 1) {
                boolean z2 = qVar.j;
                this.i |= 2;
                this.k = z2;
            }
            if ((i2 & 2) == 2) {
                int i3 = qVar.k;
                this.i |= 4;
                this.l = i3;
            }
            if (qVar.t()) {
                q qVar6 = qVar.l;
                if ((this.i & 8) == 8 && (qVar4 = this.m) != qVar5) {
                    qVar6 = m0.b.a.a.a.A(qVar4, qVar6);
                }
                this.m = qVar6;
                this.i |= 8;
            }
            if ((qVar.h & 8) == 8) {
                int i4 = qVar.m;
                this.i |= 16;
                this.n = i4;
            }
            if (qVar.s()) {
                int i5 = qVar.n;
                this.i |= 32;
                this.o = i5;
            }
            int i6 = qVar.h;
            if ((i6 & 32) == 32) {
                int i7 = qVar.o;
                this.i |= 64;
                this.p = i7;
            }
            if ((i6 & 64) == 64) {
                int i8 = qVar.p;
                this.i |= 128;
                this.q = i8;
            }
            if (qVar.v()) {
                int i9 = qVar.q;
                this.i |= 256;
                this.r = i9;
            }
            if (qVar.u()) {
                q qVar7 = qVar.r;
                if ((this.i & 512) == 512 && (qVar3 = this.s) != qVar5) {
                    qVar7 = m0.b.a.a.a.A(qVar3, qVar7);
                }
                this.s = qVar7;
                this.i |= 512;
            }
            if ((qVar.h & 512) == 512) {
                int i10 = qVar.s;
                this.i |= 1024;
                this.t = i10;
            }
            if (qVar.r()) {
                q qVar8 = qVar.t;
                if ((this.i & 2048) == 2048 && (qVar2 = this.u) != qVar5) {
                    qVar8 = m0.b.a.a.a.A(qVar2, qVar8);
                }
                this.u = qVar8;
                this.i |= 2048;
            }
            int i11 = qVar.h;
            if ((i11 & 2048) == 2048) {
                int i12 = qVar.u;
                this.i |= 4096;
                this.v = i12;
            }
            if ((i11 & 4096) != 4096) {
                z = false;
            }
            if (z) {
                int i13 = qVar.v;
                this.i |= 8192;
                this.w = i13;
            }
            p(qVar);
            this.f = this.f.g(qVar.g);
            return this;
        }

        public c s(d dVar, f fVar) {
            Throwable th;
            q qVar;
            q qVar2 = null;
            try {
                q a = q.z.a(dVar, fVar);
                if (a != null) {
                    o(a);
                }
                return this;
            } catch (j e) {
                qVar = (q) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                qVar2 = qVar;
            }
            if (qVar2 != null) {
                o(qVar2);
            }
            throw th;
        }
    }

    static {
        q qVar = new q();
        y = qVar;
        qVar.w();
    }

    public q() {
        this.w = -1;
        this.x = -1;
        this.g = n0.a.a.a.u0.h.c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: java.util.List<n0.a.a.a.u0.e.q$b> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public q(d dVar, f fVar, a aVar) {
        int i2;
        this.w = -1;
        this.x = -1;
        w();
        c.b t2 = n0.a.a.a.u0.h.c.t();
        e k2 = e.k(t2, 1);
        boolean z2 = false;
        boolean z3 = false;
        while (!z2) {
            try {
                int o2 = dVar.o();
                c cVar = null;
                switch (o2) {
                    case 0:
                        z2 = true;
                        break;
                    case 8:
                        this.h |= 4096;
                        this.v = dVar.l();
                        break;
                    case 18:
                        if (!z3 || !true) {
                            this.i = new ArrayList();
                            z3 |= true;
                        }
                        this.i.add(dVar.h(b.n, fVar));
                        break;
                    case 24:
                        this.h |= 1;
                        this.j = dVar.e();
                        break;
                    case 32:
                        this.h |= 2;
                        this.k = dVar.l();
                        break;
                    case 42:
                        i2 = 4;
                        cVar = (this.h & 4) == 4 ? this.l.d() : cVar;
                        q qVar = (q) dVar.h(z, fVar);
                        this.l = qVar;
                        if (cVar != null) {
                            cVar.o(qVar);
                            this.l = cVar.q();
                        }
                        this.h |= i2;
                        break;
                    case 48:
                        this.h |= 16;
                        this.n = dVar.l();
                        break;
                    case 56:
                        this.h |= 32;
                        this.o = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_dropDownListViewStyle:
                        this.h |= 8;
                        this.m = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
                        this.h |= 64;
                        this.p = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
                        i2 = 256;
                        cVar = (this.h & 256) == 256 ? this.r.d() : cVar;
                        q qVar2 = (q) dVar.h(z, fVar);
                        this.r = qVar2;
                        if (cVar != null) {
                            cVar.o(qVar2);
                            this.r = cVar.q();
                        }
                        this.h |= i2;
                        break;
                    case R.styleable.AppCompatTheme_popupWindowStyle:
                        this.h |= 512;
                        this.s = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_selectableItemBackgroundBorderless:
                        this.h |= 128;
                        this.q = dVar.l();
                        break;
                    case R.styleable.AppCompatTheme_textAppearanceSearchResultTitle:
                        i2 = 1024;
                        cVar = (this.h & 1024) == 1024 ? this.t.d() : cVar;
                        q qVar3 = (q) dVar.h(z, fVar);
                        this.t = qVar3;
                        if (cVar != null) {
                            cVar.o(qVar3);
                            this.t = cVar.q();
                        }
                        this.h |= i2;
                        break;
                    case R.styleable.AppCompatTheme_tooltipForegroundColor:
                        this.h |= 2048;
                        this.u = dVar.l();
                        break;
                    default:
                        if (p(dVar, k2, fVar, o2)) {
                            break;
                        }
                        z2 = true;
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
                if (z3 && true) {
                    this.i = Collections.unmodifiableList(this.i);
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
        if (z3 && true) {
            this.i = Collections.unmodifiableList(this.i);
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

    public static c x(q qVar) {
        c cVar = new c();
        cVar.o(qVar);
        return cVar;
    }

    @Override // n0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.x;
        if (i2 != -1) {
            return i2;
        }
        int c2 = (this.h & 4096) == 4096 ? e.c(1, this.v) + 0 : 0;
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            c2 += e.e(2, this.i.get(i3));
        }
        if ((this.h & 1) == 1) {
            c2 += e.i(3) + 1;
        }
        if ((this.h & 2) == 2) {
            c2 += e.c(4, this.k);
        }
        if ((this.h & 4) == 4) {
            c2 += e.e(5, this.l);
        }
        if ((this.h & 16) == 16) {
            c2 += e.c(6, this.n);
        }
        if ((this.h & 32) == 32) {
            c2 += e.c(7, this.o);
        }
        if ((this.h & 8) == 8) {
            c2 += e.c(8, this.m);
        }
        if ((this.h & 64) == 64) {
            c2 += e.c(9, this.p);
        }
        if ((this.h & 256) == 256) {
            c2 += e.e(10, this.r);
        }
        if ((this.h & 512) == 512) {
            c2 += e.c(11, this.s);
        }
        if ((this.h & 128) == 128) {
            c2 += e.c(12, this.q);
        }
        if ((this.h & 1024) == 1024) {
            c2 += e.e(13, this.t);
        }
        if ((this.h & 2048) == 2048) {
            c2 += e.c(14, this.u);
        }
        int size = this.g.size() + i() + c2;
        this.x = size;
        return size;
    }

    @Override // n0.a.a.a.u0.h.q
    public p c() {
        return y;
    }

    @Override // n0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        h.d<MessageType>.a o2 = o();
        if ((this.h & 4096) == 4096) {
            eVar.p(1, this.v);
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            eVar.r(2, this.i.get(i2));
        }
        if ((this.h & 1) == 1) {
            boolean z2 = this.j;
            eVar.y(24);
            eVar.t(z2 ? 1 : 0);
        }
        if ((this.h & 2) == 2) {
            eVar.p(4, this.k);
        }
        if ((this.h & 4) == 4) {
            eVar.r(5, this.l);
        }
        if ((this.h & 16) == 16) {
            eVar.p(6, this.n);
        }
        if ((this.h & 32) == 32) {
            eVar.p(7, this.o);
        }
        if ((this.h & 8) == 8) {
            eVar.p(8, this.m);
        }
        if ((this.h & 64) == 64) {
            eVar.p(9, this.p);
        }
        if ((this.h & 256) == 256) {
            eVar.r(10, this.r);
        }
        if ((this.h & 512) == 512) {
            eVar.p(11, this.s);
        }
        if ((this.h & 128) == 128) {
            eVar.p(12, this.q);
        }
        if ((this.h & 1024) == 1024) {
            eVar.r(13, this.t);
        }
        if ((this.h & 2048) == 2048) {
            eVar.p(14, this.u);
        }
        o2.a(200, eVar);
        eVar.u(this.g);
    }

    @Override // n0.a.a.a.u0.h.p
    public p.a j() {
        return new c();
    }

    @Override // n0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.w;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if (!this.i.get(i2).k()) {
                this.w = 0;
                return false;
            }
        }
        if (t() && !this.l.k()) {
            this.w = 0;
            return false;
        } else if (u() && !this.r.k()) {
            this.w = 0;
            return false;
        } else if (r() && !this.t.k()) {
            this.w = 0;
            return false;
        } else if (!h()) {
            this.w = 0;
            return false;
        } else {
            this.w = 1;
            return true;
        }
    }

    public boolean r() {
        return (this.h & 1024) == 1024;
    }

    public boolean s() {
        return (this.h & 16) == 16;
    }

    public boolean t() {
        return (this.h & 4) == 4;
    }

    public boolean u() {
        return (this.h & 256) == 256;
    }

    public boolean v() {
        return (this.h & 128) == 128;
    }

    public final void w() {
        this.i = Collections.emptyList();
        this.j = false;
        this.k = 0;
        q qVar = y;
        this.l = qVar;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = qVar;
        this.s = 0;
        this.t = qVar;
        this.u = 0;
        this.v = 0;
    }

    /* renamed from: y */
    public c d() {
        return x(this);
    }

    public static final class b extends h implements n0.a.a.a.u0.h.q {
        public static final b m;
        public static r<b> n = new a();
        public final n0.a.a.a.u0.h.c f;
        public int g;
        public c h;
        public q i;
        public int j;
        public byte k;
        public int l;

        public static class a extends n0.a.a.a.u0.h.b<b> {
            @Override // n0.a.a.a.u0.h.r
            public Object a(d dVar, f fVar) {
                return new b(dVar, fVar, null);
            }
        }

        /* renamed from: n0.a.a.a.u0.e.q$b$b  reason: collision with other inner class name */
        public static final class C0162b extends h.b<b, C0162b> implements Object {
            public int g;
            public c h = c.INV;
            public q i = q.y;
            public int j;

            @Override // n0.a.a.a.u0.h.p.a, n0.a.a.a.u0.h.a.AbstractC0166a
            public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
                r(dVar, fVar);
                return this;
            }

            @Override // n0.a.a.a.u0.h.h.b, java.lang.Object
            public Object clone() {
                C0162b bVar = new C0162b();
                bVar.q(p());
                return bVar;
            }

            @Override // n0.a.a.a.u0.h.p.a
            public p g() {
                b p = p();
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
            public C0162b n() {
                C0162b bVar = new C0162b();
                bVar.q(p());
                return bVar;
            }

            /* Return type fixed from 'n0.a.a.a.u0.h.h$b' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.h.h] */
            @Override // n0.a.a.a.u0.h.h.b
            public /* bridge */ /* synthetic */ C0162b o(b bVar) {
                q(bVar);
                return this;
            }

            public b p() {
                b bVar = new b(this, null);
                int i2 = this.g;
                int i3 = 1;
                if ((i2 & 1) != 1) {
                    i3 = 0;
                }
                bVar.h = this.h;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                bVar.i = this.i;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                bVar.j = this.j;
                bVar.g = i3;
                return bVar;
            }

            public C0162b q(b bVar) {
                q qVar;
                if (bVar == b.m) {
                    return this;
                }
                boolean z = true;
                if ((bVar.g & 1) == 1) {
                    c cVar = bVar.h;
                    Objects.requireNonNull(cVar);
                    this.g |= 1;
                    this.h = cVar;
                }
                if (bVar.h()) {
                    q qVar2 = bVar.i;
                    if ((this.g & 2) == 2 && (qVar = this.i) != q.y) {
                        qVar2 = m0.b.a.a.a.A(qVar, qVar2);
                    }
                    this.i = qVar2;
                    this.g |= 2;
                }
                if ((bVar.g & 4) != 4) {
                    z = false;
                }
                if (z) {
                    int i2 = bVar.j;
                    this.g |= 4;
                    this.j = i2;
                }
                this.f = this.f.g(bVar.f);
                return this;
            }

            public C0162b r(d dVar, f fVar) {
                Throwable th;
                b bVar;
                b bVar2 = null;
                try {
                    b a = b.n.a(dVar, fVar);
                    if (a != null) {
                        q(a);
                    }
                    return this;
                } catch (j e) {
                    bVar = (b) e.f;
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    bVar2 = bVar;
                }
                if (bVar2 != null) {
                    q(bVar2);
                }
                throw th;
            }
        }

        public enum c implements i.a {
            IN(0),
            OUT(1),
            INV(2),
            STAR(3);
            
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
                if (i == 2) {
                    return INV;
                }
                if (i != 3) {
                    return null;
                }
                return STAR;
            }

            @Override // n0.a.a.a.u0.h.i.a
            public final int g() {
                return this.f;
            }
        }

        static {
            b bVar = new b();
            m = bVar;
            bVar.h = c.INV;
            bVar.i = q.y;
            bVar.j = 0;
        }

        public b() {
            this.k = -1;
            this.l = -1;
            this.f = n0.a.a.a.u0.h.c.f;
        }

        public b(d dVar, f fVar, a aVar) {
            this.k = -1;
            this.l = -1;
            this.h = c.INV;
            this.i = q.y;
            boolean z = false;
            this.j = 0;
            c.b t = n0.a.a.a.u0.h.c.t();
            e k2 = e.k(t, 1);
            while (!z) {
                try {
                    int o = dVar.o();
                    if (o != 0) {
                        if (o == 8) {
                            int l2 = dVar.l();
                            c f2 = c.f(l2);
                            if (f2 == null) {
                                k2.y(o);
                                k2.y(l2);
                            } else {
                                this.g |= 1;
                                this.h = f2;
                            }
                        } else if (o == 18) {
                            c cVar = (this.g & 2) == 2 ? this.i.d() : null;
                            q qVar = (q) dVar.h(q.z, fVar);
                            this.i = qVar;
                            if (cVar != null) {
                                cVar.o(qVar);
                                this.i = cVar.q();
                            }
                            this.g |= 2;
                        } else if (o == 24) {
                            this.g |= 4;
                            this.j = dVar.l();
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
                i3 = 0 + e.b(1, this.h.f);
            }
            if ((this.g & 2) == 2) {
                i3 += e.e(2, this.i);
            }
            if ((this.g & 4) == 4) {
                i3 += e.c(3, this.j);
            }
            int size = this.f.size() + i3;
            this.l = size;
            return size;
        }

        @Override // n0.a.a.a.u0.h.p
        public p.a d() {
            C0162b bVar = new C0162b();
            bVar.q(this);
            return bVar;
        }

        @Override // n0.a.a.a.u0.h.p
        public void e(e eVar) {
            b();
            if ((this.g & 1) == 1) {
                eVar.n(1, this.h.f);
            }
            if ((this.g & 2) == 2) {
                eVar.r(2, this.i);
            }
            if ((this.g & 4) == 4) {
                eVar.p(3, this.j);
            }
            eVar.u(this.f);
        }

        public boolean h() {
            return (this.g & 2) == 2;
        }

        @Override // n0.a.a.a.u0.h.p
        public p.a j() {
            return new C0162b();
        }

        @Override // n0.a.a.a.u0.h.q
        public final boolean k() {
            byte b = this.k;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            if (!h() || this.i.k()) {
                this.k = 1;
                return true;
            }
            this.k = 0;
            return false;
        }

        public b(h.b bVar, a aVar) {
            super(bVar);
            this.k = -1;
            this.l = -1;
            this.f = bVar.f;
        }
    }

    public q(h.c cVar, a aVar) {
        super(cVar);
        this.w = -1;
        this.x = -1;
        this.g = cVar.f;
    }
}
