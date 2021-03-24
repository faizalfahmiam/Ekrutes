package p0.a.a.a.u0.e;

import com.karumi.dexter.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.d;
import p0.a.a.a.u0.h.e;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.i;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.q;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.h.v;

public final class b extends h implements q {
    public static final b l;
    public static r<b> m = new a();
    public final p0.a.a.a.u0.h.c f;
    public int g;
    public int h;
    public List<C0170b> i;
    public byte j;
    public int k;

    public static class a extends p0.a.a.a.u0.h.b<b> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(d dVar, f fVar) {
            return new b(dVar, fVar, null);
        }
    }

    public static final class c extends h.b<b, c> implements Object {
        public int g;
        public int h;
        public List<C0170b> i = Collections.emptyList();

        @Override // p0.a.a.a.u0.h.a.AbstractC0180a, p0.a.a.a.u0.h.p.a
        public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
            r(dVar, fVar);
            return this;
        }

        @Override // p0.a.a.a.u0.h.h.b, java.lang.Object
        public Object clone() {
            c cVar = new c();
            cVar.q(p());
            return cVar;
        }

        @Override // p0.a.a.a.u0.h.p.a
        public p g() {
            b p = p();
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
        public c n() {
            c cVar = new c();
            cVar.q(p());
            return cVar;
        }

        /* Return type fixed from 'p0.a.a.a.u0.h.h$b' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [p0.a.a.a.u0.h.h] */
        @Override // p0.a.a.a.u0.h.h.b
        public /* bridge */ /* synthetic */ c o(b bVar) {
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
                this.i = Collections.unmodifiableList(this.i);
                this.g &= -3;
            }
            bVar.i = this.i;
            bVar.g = i3;
            return bVar;
        }

        public c q(b bVar) {
            if (bVar == b.l) {
                return this;
            }
            if ((bVar.g & 1) == 1) {
                int i2 = bVar.h;
                this.g = 1 | this.g;
                this.h = i2;
            }
            if (!bVar.i.isEmpty()) {
                if (this.i.isEmpty()) {
                    this.i = bVar.i;
                    this.g &= -3;
                } else {
                    if ((this.g & 2) != 2) {
                        this.i = new ArrayList(this.i);
                        this.g |= 2;
                    }
                    this.i.addAll(bVar.i);
                }
            }
            this.f = this.f.g(bVar.f);
            return this;
        }

        public c r(d dVar, f fVar) {
            Throwable th;
            b bVar;
            b bVar2 = null;
            try {
                b a = b.m.a(dVar, fVar);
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

    static {
        b bVar = new b();
        l = bVar;
        bVar.h = 0;
        bVar.i = Collections.emptyList();
    }

    public b() {
        this.j = -1;
        this.k = -1;
        this.f = p0.a.a.a.u0.h.c.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.util.List<p0.a.a.a.u0.e.b$b> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(d dVar, f fVar, a aVar) {
        this.j = -1;
        this.k = -1;
        boolean z = false;
        this.h = 0;
        this.i = Collections.emptyList();
        c.b t = p0.a.a.a.u0.h.c.t();
        e k2 = e.k(t, 1);
        boolean z2 = false;
        while (!z) {
            try {
                int o = dVar.o();
                if (o != 0) {
                    if (o == 8) {
                        this.g |= 1;
                        this.h = dVar.l();
                    } else if (o == 18) {
                        if (!(z2 & true)) {
                            this.i = new ArrayList();
                            z2 |= true;
                        }
                        this.i.add(dVar.h(C0170b.m, fVar));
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

    @Override // p0.a.a.a.u0.h.p
    public int b() {
        int i2 = this.k;
        if (i2 != -1) {
            return i2;
        }
        int c2 = (this.g & 1) == 1 ? e.c(1, this.h) + 0 : 0;
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            c2 += e.e(2, this.i.get(i3));
        }
        int size = this.f.size() + c2;
        this.k = size;
        return size;
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a d() {
        c cVar = new c();
        cVar.q(this);
        return cVar;
    }

    @Override // p0.a.a.a.u0.h.p
    public void e(e eVar) {
        b();
        if ((this.g & 1) == 1) {
            eVar.p(1, this.h);
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            eVar.r(2, this.i.get(i2));
        }
        eVar.u(this.f);
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a j() {
        return new c();
    }

    @Override // p0.a.a.a.u0.h.q
    public final boolean k() {
        byte b = this.j;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if (!((this.g & 1) == 1)) {
            this.j = 0;
            return false;
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if (!this.i.get(i2).k()) {
                this.j = 0;
                return false;
            }
        }
        this.j = 1;
        return true;
    }

    public b(h.b bVar, a aVar) {
        super(bVar);
        this.j = -1;
        this.k = -1;
        this.f = bVar.f;
    }

    /* renamed from: p0.a.a.a.u0.e.b$b  reason: collision with other inner class name */
    public static final class C0170b extends h implements q {
        public static final C0170b l;
        public static r<C0170b> m = new a();
        public final p0.a.a.a.u0.h.c f;
        public int g;
        public int h;
        public c i;
        public byte j;
        public int k;

        /* renamed from: p0.a.a.a.u0.e.b$b$a */
        public static class a extends p0.a.a.a.u0.h.b<C0170b> {
            @Override // p0.a.a.a.u0.h.r
            public Object a(d dVar, f fVar) {
                return new C0170b(dVar, fVar, null);
            }
        }

        /* renamed from: p0.a.a.a.u0.e.b$b$b  reason: collision with other inner class name */
        public static final class C0171b extends h.b<C0170b, C0171b> implements Object {
            public int g;
            public int h;
            public c i = c.u;

            @Override // p0.a.a.a.u0.h.a.AbstractC0180a, p0.a.a.a.u0.h.p.a
            public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
                r(dVar, fVar);
                return this;
            }

            @Override // p0.a.a.a.u0.h.h.b, java.lang.Object
            public Object clone() {
                C0171b bVar = new C0171b();
                bVar.q(p());
                return bVar;
            }

            @Override // p0.a.a.a.u0.h.p.a
            public p g() {
                C0170b p = p();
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
            public C0171b n() {
                C0171b bVar = new C0171b();
                bVar.q(p());
                return bVar;
            }

            /* Return type fixed from 'p0.a.a.a.u0.h.h$b' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [p0.a.a.a.u0.h.h] */
            @Override // p0.a.a.a.u0.h.h.b
            public /* bridge */ /* synthetic */ C0171b o(C0170b bVar) {
                q(bVar);
                return this;
            }

            public C0170b p() {
                C0170b bVar = new C0170b(this, null);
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
                bVar.g = i3;
                return bVar;
            }

            public C0171b q(C0170b bVar) {
                c cVar;
                if (bVar == C0170b.l) {
                    return this;
                }
                int i2 = bVar.g;
                boolean z = false;
                if ((i2 & 1) == 1) {
                    int i3 = bVar.h;
                    this.g |= 1;
                    this.h = i3;
                }
                if ((i2 & 2) == 2) {
                    z = true;
                }
                if (z) {
                    c cVar2 = bVar.i;
                    if ((this.g & 2) == 2 && (cVar = this.i) != c.u) {
                        c.C0172b bVar2 = new c.C0172b();
                        bVar2.q(cVar);
                        bVar2.q(cVar2);
                        cVar2 = bVar2.p();
                    }
                    this.i = cVar2;
                    this.g |= 2;
                }
                this.f = this.f.g(bVar.f);
                return this;
            }

            public C0171b r(d dVar, f fVar) {
                Throwable th;
                C0170b bVar;
                C0170b bVar2 = null;
                try {
                    C0170b a = C0170b.m.a(dVar, fVar);
                    if (a != null) {
                        q(a);
                    }
                    return this;
                } catch (j e) {
                    bVar = (C0170b) e.f;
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

        static {
            C0170b bVar = new C0170b();
            l = bVar;
            bVar.h = 0;
            bVar.i = c.u;
        }

        public C0170b() {
            this.j = -1;
            this.k = -1;
            this.f = p0.a.a.a.u0.h.c.f;
        }

        public C0170b(d dVar, f fVar, a aVar) {
            this.j = -1;
            this.k = -1;
            boolean z = false;
            this.h = 0;
            this.i = c.u;
            c.b t = p0.a.a.a.u0.h.c.t();
            e k2 = e.k(t, 1);
            while (!z) {
                try {
                    int o = dVar.o();
                    if (o != 0) {
                        if (o == 8) {
                            this.g |= 1;
                            this.h = dVar.l();
                        } else if (o == 18) {
                            c.C0172b bVar = null;
                            if ((this.g & 2) == 2) {
                                c cVar = this.i;
                                Objects.requireNonNull(cVar);
                                c.C0172b bVar2 = new c.C0172b();
                                bVar2.q(cVar);
                                bVar = bVar2;
                            }
                            c cVar2 = (c) dVar.h(c.v, fVar);
                            this.i = cVar2;
                            if (bVar != null) {
                                bVar.q(cVar2);
                                this.i = bVar.p();
                            }
                            this.g |= 2;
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

        @Override // p0.a.a.a.u0.h.p
        public int b() {
            int i2 = this.k;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            if ((this.g & 1) == 1) {
                i3 = 0 + e.c(1, this.h);
            }
            if ((this.g & 2) == 2) {
                i3 += e.e(2, this.i);
            }
            int size = this.f.size() + i3;
            this.k = size;
            return size;
        }

        @Override // p0.a.a.a.u0.h.p
        public p.a d() {
            C0171b bVar = new C0171b();
            bVar.q(this);
            return bVar;
        }

        @Override // p0.a.a.a.u0.h.p
        public void e(e eVar) {
            b();
            if ((this.g & 1) == 1) {
                eVar.p(1, this.h);
            }
            if ((this.g & 2) == 2) {
                eVar.r(2, this.i);
            }
            eVar.u(this.f);
        }

        @Override // p0.a.a.a.u0.h.p
        public p.a j() {
            return new C0171b();
        }

        @Override // p0.a.a.a.u0.h.q
        public final boolean k() {
            byte b = this.j;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            int i2 = this.g;
            if (!((i2 & 1) == 1)) {
                this.j = 0;
                return false;
            }
            if (!((i2 & 2) == 2)) {
                this.j = 0;
                return false;
            } else if (!this.i.k()) {
                this.j = 0;
                return false;
            } else {
                this.j = 1;
                return true;
            }
        }

        public C0170b(h.b bVar, a aVar) {
            super(bVar);
            this.j = -1;
            this.k = -1;
            this.f = bVar.f;
        }

        /* renamed from: p0.a.a.a.u0.e.b$b$c */
        public static final class c extends h implements q {
            public static final c u;
            public static r<c> v = new a();
            public final p0.a.a.a.u0.h.c f;
            public int g;
            public EnumC0173c h;
            public long i;
            public float j;
            public double k;
            public int l;
            public int m;
            public int n;
            public b o;
            public List<c> p;
            public int q;
            public int r;
            public byte s;
            public int t;

            /* renamed from: p0.a.a.a.u0.e.b$b$c$a */
            public static class a extends p0.a.a.a.u0.h.b<c> {
                @Override // p0.a.a.a.u0.h.r
                public Object a(d dVar, f fVar) {
                    return new c(dVar, fVar, null);
                }
            }

            /* renamed from: p0.a.a.a.u0.e.b$b$c$b  reason: collision with other inner class name */
            public static final class C0172b extends h.b<c, C0172b> implements Object {
                public int g;
                public EnumC0173c h = EnumC0173c.BYTE;
                public long i;
                public float j;
                public double k;
                public int l;
                public int m;
                public int n;
                public b o = b.l;
                public List<c> p = Collections.emptyList();
                public int q;
                public int r;

                @Override // p0.a.a.a.u0.h.a.AbstractC0180a, p0.a.a.a.u0.h.p.a
                public /* bridge */ /* synthetic */ p.a D(d dVar, f fVar) {
                    r(dVar, fVar);
                    return this;
                }

                @Override // p0.a.a.a.u0.h.h.b, java.lang.Object
                public Object clone() {
                    C0172b bVar = new C0172b();
                    bVar.q(p());
                    return bVar;
                }

                @Override // p0.a.a.a.u0.h.p.a
                public p g() {
                    c p2 = p();
                    if (p2.k()) {
                        return p2;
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
                public C0172b n() {
                    C0172b bVar = new C0172b();
                    bVar.q(p());
                    return bVar;
                }

                /* Return type fixed from 'p0.a.a.a.u0.h.h$b' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [p0.a.a.a.u0.h.h] */
                @Override // p0.a.a.a.u0.h.h.b
                public /* bridge */ /* synthetic */ C0172b o(c cVar) {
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
                    if ((i2 & 8) == 8) {
                        i3 |= 8;
                    }
                    cVar.k = this.k;
                    if ((i2 & 16) == 16) {
                        i3 |= 16;
                    }
                    cVar.l = this.l;
                    if ((i2 & 32) == 32) {
                        i3 |= 32;
                    }
                    cVar.m = this.m;
                    if ((i2 & 64) == 64) {
                        i3 |= 64;
                    }
                    cVar.n = this.n;
                    if ((i2 & 128) == 128) {
                        i3 |= 128;
                    }
                    cVar.o = this.o;
                    if ((i2 & 256) == 256) {
                        this.p = Collections.unmodifiableList(this.p);
                        this.g &= -257;
                    }
                    cVar.p = this.p;
                    if ((i2 & 512) == 512) {
                        i3 |= 256;
                    }
                    cVar.q = this.q;
                    if ((i2 & 1024) == 1024) {
                        i3 |= 512;
                    }
                    cVar.r = this.r;
                    cVar.g = i3;
                    return cVar;
                }

                public C0172b q(c cVar) {
                    b bVar;
                    if (cVar == c.u) {
                        return this;
                    }
                    boolean z = true;
                    if ((cVar.g & 1) == 1) {
                        EnumC0173c cVar2 = cVar.h;
                        Objects.requireNonNull(cVar2);
                        this.g |= 1;
                        this.h = cVar2;
                    }
                    int i2 = cVar.g;
                    if ((i2 & 2) == 2) {
                        long j2 = cVar.i;
                        this.g |= 2;
                        this.i = j2;
                    }
                    if ((i2 & 4) == 4) {
                        float f = cVar.j;
                        this.g = 4 | this.g;
                        this.j = f;
                    }
                    if ((i2 & 8) == 8) {
                        double d = cVar.k;
                        this.g |= 8;
                        this.k = d;
                    }
                    if ((i2 & 16) == 16) {
                        int i3 = cVar.l;
                        this.g = 16 | this.g;
                        this.l = i3;
                    }
                    if ((i2 & 32) == 32) {
                        int i4 = cVar.m;
                        this.g = 32 | this.g;
                        this.m = i4;
                    }
                    if ((i2 & 64) == 64) {
                        int i5 = cVar.n;
                        this.g = 64 | this.g;
                        this.n = i5;
                    }
                    if ((i2 & 128) == 128) {
                        b bVar2 = cVar.o;
                        if ((this.g & 128) == 128 && (bVar = this.o) != b.l) {
                            c cVar3 = new c();
                            cVar3.q(bVar);
                            cVar3.q(bVar2);
                            bVar2 = cVar3.p();
                        }
                        this.o = bVar2;
                        this.g |= 128;
                    }
                    if (!cVar.p.isEmpty()) {
                        if (this.p.isEmpty()) {
                            this.p = cVar.p;
                            this.g &= -257;
                        } else {
                            if ((this.g & 256) != 256) {
                                this.p = new ArrayList(this.p);
                                this.g |= 256;
                            }
                            this.p.addAll(cVar.p);
                        }
                    }
                    int i6 = cVar.g;
                    if ((i6 & 256) == 256) {
                        int i7 = cVar.q;
                        this.g |= 512;
                        this.q = i7;
                    }
                    if ((i6 & 512) != 512) {
                        z = false;
                    }
                    if (z) {
                        int i8 = cVar.r;
                        this.g |= 1024;
                        this.r = i8;
                    }
                    this.f = this.f.g(cVar.f);
                    return this;
                }

                public C0172b r(d dVar, f fVar) {
                    Throwable th;
                    c cVar;
                    c cVar2 = null;
                    try {
                        c a = c.v.a(dVar, fVar);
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

            /* renamed from: p0.a.a.a.u0.e.b$b$c$c  reason: collision with other inner class name */
            public enum EnumC0173c implements i.a {
                BYTE(0),
                CHAR(1),
                SHORT(2),
                INT(3),
                LONG(4),
                FLOAT(5),
                DOUBLE(6),
                BOOLEAN(7),
                STRING(8),
                CLASS(9),
                ENUM(10),
                ANNOTATION(11),
                ARRAY(12);
                
                public final int f;

                /* access modifiers changed from: public */
                EnumC0173c(int i) {
                    this.f = i;
                }

                public static EnumC0173c f(int i) {
                    switch (i) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // p0.a.a.a.u0.h.i.a
                public final int g() {
                    return this.f;
                }
            }

            static {
                c cVar = new c();
                u = cVar;
                cVar.h();
            }

            public c() {
                this.s = -1;
                this.t = -1;
                this.f = p0.a.a.a.u0.h.c.f;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r5v34, resolved type: java.util.List<p0.a.a.a.u0.e.b$b$c> */
            /* JADX WARN: Multi-variable type inference failed */
            public c(d dVar, f fVar, a aVar) {
                this.s = -1;
                this.t = -1;
                h();
                c.b t2 = p0.a.a.a.u0.h.c.t();
                e k2 = e.k(t2, 1);
                boolean z = false;
                boolean z2 = false;
                while (!z) {
                    try {
                        int o2 = dVar.o();
                        switch (o2) {
                            case 0:
                                break;
                            case 8:
                                int l2 = dVar.l();
                                EnumC0173c f2 = EnumC0173c.f(l2);
                                if (f2 == null) {
                                    k2.y(o2);
                                    k2.y(l2);
                                    continue;
                                } else {
                                    this.g |= 1;
                                    this.h = f2;
                                }
                            case 16:
                                this.g |= 2;
                                long m2 = dVar.m();
                                this.i = (-(m2 & 1)) ^ (m2 >>> 1);
                                continue;
                            case 29:
                                this.g |= 4;
                                this.j = Float.intBitsToFloat(dVar.j());
                                continue;
                            case 33:
                                this.g |= 8;
                                this.k = Double.longBitsToDouble(dVar.k());
                                continue;
                            case 40:
                                this.g |= 16;
                                this.l = dVar.l();
                                continue;
                            case 48:
                                this.g |= 32;
                                this.m = dVar.l();
                                continue;
                            case 56:
                                this.g |= 64;
                                this.n = dVar.l();
                                continue;
                            case R.styleable.AppCompatTheme_editTextBackground:
                                c cVar = null;
                                if ((this.g & 128) == 128) {
                                    b bVar = this.o;
                                    Objects.requireNonNull(bVar);
                                    c cVar2 = new c();
                                    cVar2.q(bVar);
                                    cVar = cVar2;
                                }
                                b bVar2 = (b) dVar.h(b.m, fVar);
                                this.o = bVar2;
                                if (cVar != null) {
                                    cVar.q(bVar2);
                                    this.o = cVar.p();
                                }
                                this.g |= 128;
                                continue;
                            case R.styleable.AppCompatTheme_listDividerAlertDialog:
                                if (!(z2 & true)) {
                                    this.p = new ArrayList();
                                    z2 |= true;
                                }
                                this.p.add(dVar.h(v, fVar));
                                continue;
                            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
                                this.g |= 512;
                                this.r = dVar.l();
                                continue;
                            case R.styleable.AppCompatTheme_popupWindowStyle:
                                this.g |= 256;
                                this.q = dVar.l();
                                continue;
                            default:
                                if (dVar.r(o2, k2)) {
                                    continue;
                                }
                                break;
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
                            this.p = Collections.unmodifiableList(this.p);
                        }
                        try {
                            k2.j();
                        } catch (IOException unused) {
                        } catch (Throwable th2) {
                            this.f = t2.g();
                            throw th2;
                        }
                        this.f = t2.g();
                        throw th;
                    }
                }
                if (z2 & true) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                try {
                    k2.j();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f = t2.g();
                    throw th3;
                }
                this.f = t2.g();
            }

            @Override // p0.a.a.a.u0.h.p
            public int b() {
                int i2 = this.t;
                if (i2 != -1) {
                    return i2;
                }
                int b = (this.g & 1) == 1 ? e.b(1, this.h.f) + 0 : 0;
                if ((this.g & 2) == 2) {
                    long j2 = this.i;
                    b += e.h((j2 >> 63) ^ (j2 << 1)) + e.i(2);
                }
                if ((this.g & 4) == 4) {
                    b += e.i(3) + 4;
                }
                if ((this.g & 8) == 8) {
                    b += e.i(4) + 8;
                }
                if ((this.g & 16) == 16) {
                    b += e.c(5, this.l);
                }
                if ((this.g & 32) == 32) {
                    b += e.c(6, this.m);
                }
                if ((this.g & 64) == 64) {
                    b += e.c(7, this.n);
                }
                if ((this.g & 128) == 128) {
                    b += e.e(8, this.o);
                }
                for (int i3 = 0; i3 < this.p.size(); i3++) {
                    b += e.e(9, this.p.get(i3));
                }
                if ((this.g & 512) == 512) {
                    b += e.c(10, this.r);
                }
                if ((this.g & 256) == 256) {
                    b += e.c(11, this.q);
                }
                int size = this.f.size() + b;
                this.t = size;
                return size;
            }

            @Override // p0.a.a.a.u0.h.p
            public p.a d() {
                C0172b bVar = new C0172b();
                bVar.q(this);
                return bVar;
            }

            @Override // p0.a.a.a.u0.h.p
            public void e(e eVar) {
                b();
                if ((this.g & 1) == 1) {
                    eVar.n(1, this.h.f);
                }
                if ((this.g & 2) == 2) {
                    long j2 = this.i;
                    eVar.y(16);
                    eVar.z((j2 << 1) ^ (j2 >> 63));
                }
                if ((this.g & 4) == 4) {
                    float f2 = this.j;
                    eVar.y(29);
                    eVar.w(Float.floatToRawIntBits(f2));
                }
                if ((this.g & 8) == 8) {
                    double d = this.k;
                    eVar.y(33);
                    eVar.x(Double.doubleToRawLongBits(d));
                }
                if ((this.g & 16) == 16) {
                    eVar.p(5, this.l);
                }
                if ((this.g & 32) == 32) {
                    eVar.p(6, this.m);
                }
                if ((this.g & 64) == 64) {
                    eVar.p(7, this.n);
                }
                if ((this.g & 128) == 128) {
                    eVar.r(8, this.o);
                }
                for (int i2 = 0; i2 < this.p.size(); i2++) {
                    eVar.r(9, this.p.get(i2));
                }
                if ((this.g & 512) == 512) {
                    eVar.p(10, this.r);
                }
                if ((this.g & 256) == 256) {
                    eVar.p(11, this.q);
                }
                eVar.u(this.f);
            }

            public final void h() {
                this.h = EnumC0173c.BYTE;
                this.i = 0;
                this.j = 0.0f;
                this.k = 0.0d;
                this.l = 0;
                this.m = 0;
                this.n = 0;
                this.o = b.l;
                this.p = Collections.emptyList();
                this.q = 0;
                this.r = 0;
            }

            @Override // p0.a.a.a.u0.h.p
            public p.a j() {
                return new C0172b();
            }

            @Override // p0.a.a.a.u0.h.q
            public final boolean k() {
                byte b = this.s;
                if (b == 1) {
                    return true;
                }
                if (b == 0) {
                    return false;
                }
                if (!((this.g & 128) == 128) || this.o.k()) {
                    for (int i2 = 0; i2 < this.p.size(); i2++) {
                        if (!this.p.get(i2).k()) {
                            this.s = 0;
                            return false;
                        }
                    }
                    this.s = 1;
                    return true;
                }
                this.s = 0;
                return false;
            }

            public c(h.b bVar, a aVar) {
                super(bVar);
                this.s = -1;
                this.t = -1;
                this.f = bVar.f;
            }
        }
    }
}
