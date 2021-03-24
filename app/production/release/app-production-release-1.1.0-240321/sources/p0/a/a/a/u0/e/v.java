package p0.a.a.a.u0.e;

import java.io.IOException;
import java.util.Objects;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.c;
import p0.a.a.a.u0.h.e;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.i;
import p0.a.a.a.u0.h.j;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.h.q;
import p0.a.a.a.u0.h.r;

public final class v extends h implements q {
    public static final v p;
    public static r<v> q = new a();
    public final p0.a.a.a.u0.h.c f;
    public int g;
    public int h;
    public int i;
    public c j;
    public int k;
    public int l;
    public d m;
    public byte n;
    public int o;

    public static class a extends p0.a.a.a.u0.h.b<v> {
        @Override // p0.a.a.a.u0.h.r
        public Object a(p0.a.a.a.u0.h.d dVar, f fVar) {
            return new v(dVar, fVar, null);
        }
    }

    public static final class b extends h.b<v, b> implements Object {
        public int g;
        public int h;
        public int i;
        public c j = c.ERROR;
        public int k;
        public int l;
        public d m = d.LANGUAGE_VERSION;

        @Override // p0.a.a.a.u0.h.a.AbstractC0180a, p0.a.a.a.u0.h.p.a
        public /* bridge */ /* synthetic */ p.a D(p0.a.a.a.u0.h.d dVar, f fVar) {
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
            v p = p();
            if (p.k()) {
                return p;
            }
            throw new p0.a.a.a.u0.h.v();
        }

        @Override // p0.a.a.a.u0.h.a.AbstractC0180a
        public /* bridge */ /* synthetic */ a.AbstractC0180a m(p0.a.a.a.u0.h.d dVar, f fVar) {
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
        public /* bridge */ /* synthetic */ b o(v vVar) {
            q(vVar);
            return this;
        }

        public v p() {
            v vVar = new v(this, null);
            int i2 = this.g;
            int i3 = 1;
            if ((i2 & 1) != 1) {
                i3 = 0;
            }
            vVar.h = this.h;
            if ((i2 & 2) == 2) {
                i3 |= 2;
            }
            vVar.i = this.i;
            if ((i2 & 4) == 4) {
                i3 |= 4;
            }
            vVar.j = this.j;
            if ((i2 & 8) == 8) {
                i3 |= 8;
            }
            vVar.k = this.k;
            if ((i2 & 16) == 16) {
                i3 |= 16;
            }
            vVar.l = this.l;
            if ((i2 & 32) == 32) {
                i3 |= 32;
            }
            vVar.m = this.m;
            vVar.g = i3;
            return vVar;
        }

        public b q(v vVar) {
            if (vVar == v.p) {
                return this;
            }
            int i2 = vVar.g;
            boolean z = false;
            if ((i2 & 1) == 1) {
                int i3 = vVar.h;
                this.g |= 1;
                this.h = i3;
            }
            if ((i2 & 2) == 2) {
                int i4 = vVar.i;
                this.g = 2 | this.g;
                this.i = i4;
            }
            if ((i2 & 4) == 4) {
                c cVar = vVar.j;
                Objects.requireNonNull(cVar);
                this.g = 4 | this.g;
                this.j = cVar;
            }
            int i5 = vVar.g;
            if ((i5 & 8) == 8) {
                int i6 = vVar.k;
                this.g = 8 | this.g;
                this.k = i6;
            }
            if ((i5 & 16) == 16) {
                int i7 = vVar.l;
                this.g = 16 | this.g;
                this.l = i7;
            }
            if ((i5 & 32) == 32) {
                z = true;
            }
            if (z) {
                d dVar = vVar.m;
                Objects.requireNonNull(dVar);
                this.g = 32 | this.g;
                this.m = dVar;
            }
            this.f = this.f.g(vVar.f);
            return this;
        }

        public b r(p0.a.a.a.u0.h.d dVar, f fVar) {
            Throwable th;
            v vVar;
            v vVar2 = null;
            try {
                v a = v.q.a(dVar, fVar);
                if (a != null) {
                    q(a);
                }
                return this;
            } catch (j e) {
                vVar = (v) e.f;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                vVar2 = vVar;
            }
            if (vVar2 != null) {
                q(vVar2);
            }
            throw th;
        }
    }

    public enum c implements i.a {
        WARNING(0),
        ERROR(1),
        HIDDEN(2);
        
        public final int f;

        /* access modifiers changed from: public */
        c(int i) {
            this.f = i;
        }

        public static c f(int i) {
            if (i == 0) {
                return WARNING;
            }
            if (i == 1) {
                return ERROR;
            }
            if (i != 2) {
                return null;
            }
            return HIDDEN;
        }

        @Override // p0.a.a.a.u0.h.i.a
        public final int g() {
            return this.f;
        }
    }

    public enum d implements i.a {
        LANGUAGE_VERSION(0),
        COMPILER_VERSION(1),
        API_VERSION(2);
        
        public final int f;

        /* access modifiers changed from: public */
        d(int i) {
            this.f = i;
        }

        public static d f(int i) {
            if (i == 0) {
                return LANGUAGE_VERSION;
            }
            if (i == 1) {
                return COMPILER_VERSION;
            }
            if (i != 2) {
                return null;
            }
            return API_VERSION;
        }

        @Override // p0.a.a.a.u0.h.i.a
        public final int g() {
            return this.f;
        }
    }

    static {
        v vVar = new v();
        p = vVar;
        vVar.h = 0;
        vVar.i = 0;
        vVar.j = c.ERROR;
        vVar.k = 0;
        vVar.l = 0;
        vVar.m = d.LANGUAGE_VERSION;
    }

    public v() {
        this.n = -1;
        this.o = -1;
        this.f = p0.a.a.a.u0.h.c.f;
    }

    public v(p0.a.a.a.u0.h.d dVar, f fVar, a aVar) {
        int l2;
        this.n = -1;
        this.o = -1;
        boolean z = false;
        this.h = 0;
        this.i = 0;
        this.j = c.ERROR;
        this.k = 0;
        this.l = 0;
        this.m = d.LANGUAGE_VERSION;
        c.b t = p0.a.a.a.u0.h.c.t();
        e k2 = e.k(t, 1);
        while (!z) {
            try {
                int o2 = dVar.o();
                if (o2 != 0) {
                    if (o2 == 8) {
                        this.g |= 1;
                        this.h = dVar.l();
                    } else if (o2 != 16) {
                        if (o2 == 24) {
                            l2 = dVar.l();
                            c f2 = c.f(l2);
                            if (f2 != null) {
                                this.g |= 4;
                                this.j = f2;
                            }
                        } else if (o2 == 32) {
                            this.g |= 8;
                            this.k = dVar.l();
                        } else if (o2 == 40) {
                            this.g |= 16;
                            this.l = dVar.l();
                        } else if (o2 == 48) {
                            l2 = dVar.l();
                            d f3 = d.f(l2);
                            if (f3 != null) {
                                this.g |= 32;
                                this.m = f3;
                            }
                        } else if (!dVar.r(o2, k2)) {
                        }
                        k2.y(o2);
                        k2.y(l2);
                    } else {
                        this.g |= 2;
                        this.i = dVar.l();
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
        int i2 = this.o;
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
        if ((this.g & 8) == 8) {
            i3 += e.c(4, this.k);
        }
        if ((this.g & 16) == 16) {
            i3 += e.c(5, this.l);
        }
        if ((this.g & 32) == 32) {
            i3 += e.b(6, this.m.f);
        }
        int size = this.f.size() + i3;
        this.o = size;
        return size;
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a d() {
        b bVar = new b();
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
            eVar.p(2, this.i);
        }
        if ((this.g & 4) == 4) {
            eVar.n(3, this.j.f);
        }
        if ((this.g & 8) == 8) {
            eVar.p(4, this.k);
        }
        if ((this.g & 16) == 16) {
            eVar.p(5, this.l);
        }
        if ((this.g & 32) == 32) {
            eVar.n(6, this.m.f);
        }
        eVar.u(this.f);
    }

    @Override // p0.a.a.a.u0.h.p
    public p.a j() {
        return new b();
    }

    @Override // p0.a.a.a.u0.h.q
    public final boolean k() {
        byte b2 = this.n;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        this.n = 1;
        return true;
    }

    public v(h.b bVar, a aVar) {
        super(bVar);
        this.n = -1;
        this.o = -1;
        this.f = bVar.f;
    }
}
