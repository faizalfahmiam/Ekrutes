package p0.a.a.a.u0.e;

import com.karumi.dexter.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p0.a.a.a.u0.e.t;
import p0.a.a.a.u0.e.w;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.e;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.i;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class c extends h.d<c> implements Object {
    public static final c D;
    public static r<c> E = new a();
    public w A;
    public byte B;
    public int C;
    public final p0.a.a.a.u0.h.c g;
    public int h;
    public int i;
    public int j;
    public int k;
    public List<s> l;
    public List<q> m;
    public List<Integer> n;
    public int o;
    public List<Integer> p;
    public int q;
    public List<d> r;
    public List<i> s;
    public List<n> t;
    public List<r> u;
    public List<g> v;
    public List<Integer> w;
    public int x;
    public t y;
    public List<Integer> z;

    public static class a extends p0.a.a.a.u0.h.b<c> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new c(dVar, fVar);
        }
    }

    public static final class b extends h.c<c, b> implements Object {
        public int i;
        public int j = 6;
        public int k;
        public int l;
        public List<s> m = Collections.emptyList();
        public List<q> n = Collections.emptyList();
        public List<Integer> o = Collections.emptyList();
        public List<Integer> p = Collections.emptyList();
        public List<d> q = Collections.emptyList();
        public List<i> r = Collections.emptyList();
        public List<n> s = Collections.emptyList();
        public List<r> t = Collections.emptyList();
        public List<g> u = Collections.emptyList();
        public List<Integer> v = Collections.emptyList();
        public t w = t.l;
        public List<Integer> x = Collections.emptyList();
        public w y = w.j;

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
            c q2 = q();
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
            r((c) hVar);
            return this;
        }

        public c q() {
            c cVar = new c(this, (a) null);
            int i2 = this.i;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            cVar.i = this.j;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            cVar.j = this.k;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            cVar.k = this.l;
            if ((i2 & 8) == 8) {
                this.m = Collections.unmodifiableList(this.m);
                this.i &= -9;
            }
            cVar.l = this.m;
            if ((this.i & 16) == 16) {
                this.n = Collections.unmodifiableList(this.n);
                this.i &= -17;
            }
            cVar.m = this.n;
            if ((this.i & 32) == 32) {
                this.o = Collections.unmodifiableList(this.o);
                this.i &= -33;
            }
            cVar.n = this.o;
            if ((this.i & 64) == 64) {
                this.p = Collections.unmodifiableList(this.p);
                this.i &= -65;
            }
            cVar.p = this.p;
            if ((this.i & 128) == 128) {
                this.q = Collections.unmodifiableList(this.q);
                this.i &= -129;
            }
            cVar.r = this.q;
            if ((this.i & 256) == 256) {
                this.r = Collections.unmodifiableList(this.r);
                this.i &= -257;
            }
            cVar.s = this.r;
            if ((this.i & 512) == 512) {
                this.s = Collections.unmodifiableList(this.s);
                this.i &= -513;
            }
            cVar.t = this.s;
            if ((this.i & 1024) == 1024) {
                this.t = Collections.unmodifiableList(this.t);
                this.i &= -1025;
            }
            cVar.u = this.t;
            if ((this.i & 2048) == 2048) {
                this.u = Collections.unmodifiableList(this.u);
                this.i &= -2049;
            }
            cVar.v = this.u;
            if ((this.i & 4096) == 4096) {
                this.v = Collections.unmodifiableList(this.v);
                this.i &= -4097;
            }
            cVar.w = this.v;
            if ((i2 & 8192) == 8192) {
                i3 |= 8;
            }
            cVar.y = this.w;
            if ((this.i & 16384) == 16384) {
                this.x = Collections.unmodifiableList(this.x);
                this.i &= -16385;
            }
            cVar.z = this.x;
            if ((i2 & 32768) == 32768) {
                i3 |= 16;
            }
            cVar.A = this.y;
            cVar.h = i3;
            return cVar;
        }

        public b r(c cVar) {
            w wVar;
            t tVar;
            if (cVar == c.D) {
                return this;
            }
            int i2 = cVar.h;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = cVar.i;
                this.i |= 1;
                this.j = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = cVar.j;
                this.i = 2 | this.i;
                this.k = i4;
            }
            if ((i2 & 4) == 4) {
                int i5 = cVar.k;
                this.i = 4 | this.i;
                this.l = i5;
            }
            if (!cVar.l.isEmpty()) {
                if (this.m.isEmpty()) {
                    this.m = cVar.l;
                    this.i &= -9;
                } else {
                    if ((this.i & 8) != 8) {
                        this.m = new ArrayList(this.m);
                        this.i |= 8;
                    }
                    this.m.addAll(cVar.l);
                }
            }
            if (!cVar.m.isEmpty()) {
                if (this.n.isEmpty()) {
                    this.n = cVar.m;
                    this.i &= -17;
                } else {
                    if ((this.i & 16) != 16) {
                        this.n = new ArrayList(this.n);
                        this.i |= 16;
                    }
                    this.n.addAll(cVar.m);
                }
            }
            if (!cVar.n.isEmpty()) {
                if (this.o.isEmpty()) {
                    this.o = cVar.n;
                    this.i &= -33;
                } else {
                    if ((this.i & 32) != 32) {
                        this.o = new ArrayList(this.o);
                        this.i |= 32;
                    }
                    this.o.addAll(cVar.n);
                }
            }
            if (!cVar.p.isEmpty()) {
                if (this.p.isEmpty()) {
                    this.p = cVar.p;
                    this.i &= -65;
                } else {
                    if ((this.i & 64) != 64) {
                        this.p = new ArrayList(this.p);
                        this.i |= 64;
                    }
                    this.p.addAll(cVar.p);
                }
            }
            if (!cVar.r.isEmpty()) {
                if (this.q.isEmpty()) {
                    this.q = cVar.r;
                    this.i &= -129;
                } else {
                    if ((this.i & 128) != 128) {
                        this.q = new ArrayList(this.q);
                        this.i |= 128;
                    }
                    this.q.addAll(cVar.r);
                }
            }
            if (!cVar.s.isEmpty()) {
                if (this.r.isEmpty()) {
                    this.r = cVar.s;
                    this.i &= -257;
                } else {
                    if ((this.i & 256) != 256) {
                        this.r = new ArrayList(this.r);
                        this.i |= 256;
                    }
                    this.r.addAll(cVar.s);
                }
            }
            if (!cVar.t.isEmpty()) {
                if (this.s.isEmpty()) {
                    this.s = cVar.t;
                    this.i &= -513;
                } else {
                    if ((this.i & 512) != 512) {
                        this.s = new ArrayList(this.s);
                        this.i |= 512;
                    }
                    this.s.addAll(cVar.t);
                }
            }
            if (!cVar.u.isEmpty()) {
                if (this.t.isEmpty()) {
                    this.t = cVar.u;
                    this.i &= -1025;
                } else {
                    if ((this.i & 1024) != 1024) {
                        this.t = new ArrayList(this.t);
                        this.i |= 1024;
                    }
                    this.t.addAll(cVar.u);
                }
            }
            if (!cVar.v.isEmpty()) {
                if (this.u.isEmpty()) {
                    this.u = cVar.v;
                    this.i &= -2049;
                } else {
                    if ((this.i & 2048) != 2048) {
                        this.u = new ArrayList(this.u);
                        this.i |= 2048;
                    }
                    this.u.addAll(cVar.v);
                }
            }
            if (!cVar.w.isEmpty()) {
                if (this.v.isEmpty()) {
                    this.v = cVar.w;
                    this.i &= -4097;
                } else {
                    if ((this.i & 4096) != 4096) {
                        this.v = new ArrayList(this.v);
                        this.i |= 4096;
                    }
                    this.v.addAll(cVar.w);
                }
            }
            if ((cVar.h & 8) == 8) {
                t tVar2 = cVar.y;
                if ((this.i & 8192) == 8192 && (tVar = this.w) != t.l) {
                    t.b h = t.h(tVar);
                    h.q(tVar2);
                    tVar2 = h.p();
                }
                this.w = tVar2;
                this.i |= 8192;
            }
            if (!cVar.z.isEmpty()) {
                if (this.x.isEmpty()) {
                    this.x = cVar.z;
                    this.i &= -16385;
                } else {
                    if ((this.i & 16384) != 16384) {
                        this.x = new ArrayList(this.x);
                        this.i |= 16384;
                    }
                    this.x.addAll(cVar.z);
                }
            }
            if ((cVar.h & 16) == 16) {
                z = true;
            }
            if (z) {
                w wVar2 = cVar.A;
                if ((this.i & 32768) == 32768 && (wVar = this.y) != w.j) {
                    w.b h2 = w.h(wVar);
                    h2.q(wVar2);
                    wVar2 = h2.p();
                }
                this.y = wVar2;
                this.i |= 32768;
            }
            p(cVar);
            this.f = this.f.g(cVar.g);
            return this;
        }

        public b s(d dVar, f fVar) {
            Throwable th;
            c cVar;
            c cVar2 = null;
            try {
                c a = c.E.a(dVar, fVar);
                if (a != null) {
                    r(a);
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
                r(cVar2);
            }
            throw th;
        }
    }

    /* renamed from: p0.a.a.a.u0.e.c$c  reason: collision with other inner class name */
    public enum EnumC0174c implements i.a {
        CLASS(0),
        INTERFACE(1),
        ENUM_CLASS(2),
        ENUM_ENTRY(3),
        ANNOTATION_CLASS(4),
        OBJECT(5),
        COMPANION_OBJECT(6);
        
        public final int f;

        /* access modifiers changed from: public */
        EnumC0174c(int i) {
            this.f = i;
        }

        @Override // p0.a.a.a.u0.h.i.a
        public final int g() {
            return this.f;
        }
    }

    static {
        c cVar = new c();
        D = cVar;
        cVar.r();
    }

    public c() {
        this.o = -1;
        this.q = -1;
        this.x = -1;
        this.B = -1;
        this.C = -1;
        this.g = p0.a.a.a.u0.h.c.f;
    }

    public c(d dVar, f fVar) {
        List list;
        int d;
        Object obj;
        this.o = -1;
        this.q = -1;
        this.x = -1;
        this.B = -1;
        this.C = -1;
        r();
        c.b t2 = p0.a.a.a.u0.h.c.t();
        e k2 = e.k(t2, 1);
        boolean z2 = false;
        boolean z3 = false;
        while (!z2) {
            try {
                int o2 = dVar.o();
                t.b bVar = null;
                w.b i2 = null;
                switch (o2) {
                    case 0:
                        z2 = true;
                        break;
                    case 8:
                        this.h |= 1;
                        this.i = dVar.g();
                        break;
                    case 16:
                        if (!(z3 & true)) {
                            this.n = new ArrayList();
                            z3 |= true;
                        }
                        list = this.n;
                        obj = Integer.valueOf(dVar.g());
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 18:
                        d = dVar.d(dVar.l());
                        if (!(z3 & true) && dVar.b() > 0) {
                            this.n = new ArrayList();
                            z3 |= true;
                        }
                        while (dVar.b() > 0) {
                            this.n.add(Integer.valueOf(dVar.g()));
                        }
                        dVar.c(d);
                        break;
                    case 24:
                        this.h |= 2;
                        this.j = dVar.g();
                        break;
                    case 32:
                        this.h |= 4;
                        this.k = dVar.g();
                        break;
                    case 42:
                        if (!(z3 & true)) {
                            this.l = new ArrayList();
                            z3 |= true;
                        }
                        list = this.l;
                        obj = dVar.h(s.s, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 50:
                        if (!(z3 & true)) {
                            this.m = new ArrayList();
                            z3 |= true;
                        }
                        list = this.m;
                        obj = dVar.h(q.z, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 56:
                        if (!(z3 & true)) {
                            this.p = new ArrayList();
                            z3 |= true;
                        }
                        list = this.p;
                        obj = Integer.valueOf(dVar.g());
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 58:
                        d = dVar.d(dVar.l());
                        if (!(z3 & true) && dVar.b() > 0) {
                            this.p = new ArrayList();
                            z3 |= true;
                        }
                        while (dVar.b() > 0) {
                            this.p.add(Integer.valueOf(dVar.g()));
                        }
                        dVar.c(d);
                        break;
                    case R.styleable.AppCompatTheme_editTextBackground:
                        if (!(z3 & true)) {
                            this.r = new ArrayList();
                            z3 |= true;
                        }
                        list = this.r;
                        obj = dVar.h(d.o, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case R.styleable.AppCompatTheme_listDividerAlertDialog:
                        if (!(z3 & true)) {
                            this.s = new ArrayList();
                            z3 |= true;
                        }
                        list = this.s;
                        obj = dVar.h(i.x, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
                        if (!(z3 & true)) {
                            this.t = new ArrayList();
                            z3 |= true;
                        }
                        list = this.t;
                        obj = dVar.h(n.x, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case R.styleable.AppCompatTheme_ratingBarStyle:
                        if (!(z3 & true)) {
                            this.u = new ArrayList();
                            z3 |= true;
                        }
                        list = this.u;
                        obj = dVar.h(r.u, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case R.styleable.AppCompatTheme_textAppearanceSearchResultTitle:
                        if (!(z3 & true)) {
                            this.v = new ArrayList();
                            z3 |= true;
                        }
                        list = this.v;
                        obj = dVar.h(g.m, fVar);
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 128:
                        if (!(z3 & true)) {
                            this.w = new ArrayList();
                            z3 |= true;
                        }
                        list = this.w;
                        obj = Integer.valueOf(dVar.g());
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 130:
                        d = dVar.d(dVar.l());
                        if (!(z3 & true) && dVar.b() > 0) {
                            this.w = new ArrayList();
                            z3 |= true;
                        }
                        while (dVar.b() > 0) {
                            this.w.add(Integer.valueOf(dVar.g()));
                        }
                        dVar.c(d);
                        break;
                    case 242:
                        bVar = (this.h & 8) == 8 ? this.y.i() : bVar;
                        t tVar = (t) dVar.h(t.m, fVar);
                        this.y = tVar;
                        if (bVar != null) {
                            bVar.q(tVar);
                            this.y = bVar.p();
                        }
                        this.h |= 8;
                        break;
                    case 248:
                        if (!(z3 & true)) {
                            this.z = new ArrayList();
                            z3 |= true;
                        }
                        list = this.z;
                        obj = Integer.valueOf(dVar.g());
                        list.add(obj == 1 ? 1 : 0);
                        break;
                    case 250:
                        int d2 = dVar.d(dVar.l());
                        if (!(z3 & true) && dVar.b() > 0) {
                            this.z = new ArrayList();
                            z3 |= true;
                        }
                        while (dVar.b() > 0) {
                            this.z.add(Integer.valueOf(dVar.g()));
                        }
                        dVar.c(d2);
                        break;
                    case 258:
                        i2 = (this.h & 16) == 16 ? this.A.i() : i2;
                        w wVar = (w) dVar.h(w.k, fVar);
                        this.A = wVar;
                        if (i2 != null) {
                            i2.q(wVar);
                            this.A = i2.p();
                        }
                        this.h |= 16;
                        break;
                    default:
                        if (p(dVar, k2, fVar, o2)) {
                            break;
                        }
                        z2 = true;
                        break;
                }
            } catch (j e) {
                e.c(this);
                throw e;
            } catch (IOException e2) {
                j jVar = new j(e2.getMessage());
                jVar.c(this);
                throw jVar;
            } catch (Throwable th) {
                if (z3 & true) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if (z3 & true) {
                    this.l = Collections.unmodifiableList(this.l);
                }
                if (z3 & true) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if (z3 & true) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                if (z3 & true) {
                    this.r = Collections.unmodifiableList(this.r);
                }
                if (z3 & true) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                if (z3 & true) {
                    this.t = Collections.unmodifiableList(this.t);
                }
                if (z3 & true) {
                    this.u = Collections.unmodifiableList(this.u);
                }
                if (z3 & true) {
                    this.v = Collections.unmodifiableList(this.v);
                }
                if (z3 & true) {
                    this.w = Collections.unmodifiableList(this.w);
                }
                if (z3 & true) {
                    this.z = Collections.unmodifiableList(this.z);
                }
                try {
                    k2.j();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.g = t2.g();
                    throw th2;
                }
                this.g = t2.g();
                n();
                throw th;
            }
        }
        if (z3 & true) {
            this.n = Collections.unmodifiableList(this.n);
        }
        if (z3 & true) {
            this.l = Collections.unmodifiableList(this.l);
        }
        if (z3 & true) {
            this.m = Collections.unmodifiableList(this.m);
        }
        if (z3 & true) {
            this.p = Collections.unmodifiableList(this.p);
        }
        if (z3 & true) {
            this.r = Collections.unmodifiableList(this.r);
        }
        if (z3 & true) {
            this.s = Collections.unmodifiableList(this.s);
        }
        if (z3 & true) {
            this.t = Collections.unmodifiableList(this.t);
        }
        if (z3 & true) {
            this.u = Collections.unmodifiableList(this.u);
        }
        if (z3 & true) {
            this.v = Collections.unmodifiableList(this.v);
        }
        if (z3 & true) {
            this.w = Collections.unmodifiableList(this.w);
        }
        if (z3 & true) {
            this.z = Collections.unmodifiableList(this.z);
        }
        try {
            k2.j();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.g = t2.g();
            throw th3;
        }
        this.g = t2.g();
        n();
    }

    public c(h.c cVar, a aVar) {
        super(cVar);
        this.o = -1;
        this.q = -1;
        this.x = -1;
        this.B = -1;
        this.C = -1;
        this.g = cVar.f;
    }

    @Override // p0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.C;
        if (i2 != -1) {
            return i2;
        }
        int c = (this.h & 1) == 1 ? e.c(1, this.i) + 0 : 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.n.size(); i4++) {
            i3 += e.d(this.n.get(i4).intValue());
        }
        int i5 = c + i3;
        if (!this.n.isEmpty()) {
            i5 = i5 + 1 + e.d(i3);
        }
        this.o = i3;
        if ((this.h & 2) == 2) {
            i5 += e.c(3, this.j);
        }
        if ((this.h & 4) == 4) {
            i5 += e.c(4, this.k);
        }
        for (int i6 = 0; i6 < this.l.size(); i6++) {
            i5 += e.e(5, this.l.get(i6));
        }
        for (int i7 = 0; i7 < this.m.size(); i7++) {
            i5 += e.e(6, this.m.get(i7));
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.p.size(); i9++) {
            i8 += e.d(this.p.get(i9).intValue());
        }
        int i10 = i5 + i8;
        if (!this.p.isEmpty()) {
            i10 = i10 + 1 + e.d(i8);
        }
        this.q = i8;
        for (int i11 = 0; i11 < this.r.size(); i11++) {
            i10 += e.e(8, this.r.get(i11));
        }
        for (int i12 = 0; i12 < this.s.size(); i12++) {
            i10 += e.e(9, this.s.get(i12));
        }
        for (int i13 = 0; i13 < this.t.size(); i13++) {
            i10 += e.e(10, this.t.get(i13));
        }
        for (int i14 = 0; i14 < this.u.size(); i14++) {
            i10 += e.e(11, this.u.get(i14));
        }
        for (int i15 = 0; i15 < this.v.size(); i15++) {
            i10 += e.e(13, this.v.get(i15));
        }
        int i16 = 0;
        for (int i17 = 0; i17 < this.w.size(); i17++) {
            i16 += e.d(this.w.get(i17).intValue());
        }
        int i18 = i10 + i16;
        if (!this.w.isEmpty()) {
            i18 = i18 + 2 + e.d(i16);
        }
        this.x = i16;
        if ((this.h & 8) == 8) {
            i18 += e.e(30, this.y);
        }
        int i19 = 0;
        for (int i20 = 0; i20 < this.z.size(); i20++) {
            i19 += e.d(this.z.get(i20).intValue());
        }
        int size = (this.z.size() * 2) + i18 + i19;
        if ((this.h & 16) == 16) {
            size += e.e(32, this.A);
        }
        int size2 = this.g.size() + i() + size;
        this.C = size2;
        return size2;
    }

    @Override // p0.a.a.a.u0.h.q
    public p c() {
        return D;
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a d() {
        b bVar = new b();
        bVar.r(this);
        return bVar;
    }

    @Override // p0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        h.d<MessageType>.a o2 = o();
        if ((this.h & 1) == 1) {
            eVar.p(1, this.i);
        }
        if (this.n.size() > 0) {
            eVar.y(18);
            eVar.y(this.o);
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            eVar.q(this.n.get(i2).intValue());
        }
        if ((this.h & 2) == 2) {
            eVar.p(3, this.j);
        }
        if ((this.h & 4) == 4) {
            eVar.p(4, this.k);
        }
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            eVar.r(5, this.l.get(i3));
        }
        for (int i4 = 0; i4 < this.m.size(); i4++) {
            eVar.r(6, this.m.get(i4));
        }
        if (this.p.size() > 0) {
            eVar.y(58);
            eVar.y(this.q);
        }
        for (int i5 = 0; i5 < this.p.size(); i5++) {
            eVar.q(this.p.get(i5).intValue());
        }
        for (int i6 = 0; i6 < this.r.size(); i6++) {
            eVar.r(8, this.r.get(i6));
        }
        for (int i7 = 0; i7 < this.s.size(); i7++) {
            eVar.r(9, this.s.get(i7));
        }
        for (int i8 = 0; i8 < this.t.size(); i8++) {
            eVar.r(10, this.t.get(i8));
        }
        for (int i9 = 0; i9 < this.u.size(); i9++) {
            eVar.r(11, this.u.get(i9));
        }
        for (int i10 = 0; i10 < this.v.size(); i10++) {
            eVar.r(13, this.v.get(i10));
        }
        if (this.w.size() > 0) {
            eVar.y(130);
            eVar.y(this.x);
        }
        for (int i11 = 0; i11 < this.w.size(); i11++) {
            eVar.q(this.w.get(i11).intValue());
        }
        if ((this.h & 8) == 8) {
            eVar.r(30, this.y);
        }
        for (int i12 = 0; i12 < this.z.size(); i12++) {
            eVar.p(31, this.z.get(i12).intValue());
        }
        if ((this.h & 16) == 16) {
            eVar.r(32, this.A);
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
        byte b2 = this.B;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!((this.h & 2) == 2)) {
            this.B = 0;
            return false;
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (!this.l.get(i2).k()) {
                this.B = 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            if (!this.m.get(i3).k()) {
                this.B = 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.r.size(); i4++) {
            if (!this.r.get(i4).k()) {
                this.B = 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.s.size(); i5++) {
            if (!this.s.get(i5).k()) {
                this.B = 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.t.size(); i6++) {
            if (!this.t.get(i6).k()) {
                this.B = 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.u.size(); i7++) {
            if (!this.u.get(i7).k()) {
                this.B = 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.v.size(); i8++) {
            if (!this.v.get(i8).k()) {
                this.B = 0;
                return false;
            }
        }
        if (((this.h & 8) == 8) && !this.y.k()) {
            this.B = 0;
            return false;
        } else if (!h()) {
            this.B = 0;
            return false;
        } else {
            this.B = 1;
            return true;
        }
    }

    public final void r() {
        this.i = 6;
        this.j = 0;
        this.k = 0;
        this.l = Collections.emptyList();
        this.m = Collections.emptyList();
        this.n = Collections.emptyList();
        this.p = Collections.emptyList();
        this.r = Collections.emptyList();
        this.s = Collections.emptyList();
        this.t = Collections.emptyList();
        this.u = Collections.emptyList();
        this.v = Collections.emptyList();
        this.w = Collections.emptyList();
        this.y = t.l;
        this.z = Collections.emptyList();
        this.A = w.j;
    }
}
