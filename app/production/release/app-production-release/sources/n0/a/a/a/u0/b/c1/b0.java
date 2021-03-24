package n0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.t;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.z;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.g.a;
import n0.a.a.a.u0.l.b;
import n0.a.a.a.u0.l.d;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.m.l1.n;
import n0.g;
import n0.v.f;
import n0.v.l;
import n0.v.m;
import n0.z.c.i;

public final class b0 extends m implements w {
    public final Map<w.a<?>, Object> h;
    public x i;
    public z j;
    public boolean k;
    public final d<b, n0.a.a.a.u0.b.b0> l;
    public final g m;
    public final j n;
    public final n0.a.a.a.u0.a.g o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b0(n0.a.a.a.u0.f.d dVar, j jVar, n0.a.a.a.u0.a.g gVar, a aVar, Map map, n0.a.a.a.u0.f.d dVar2, int i2) {
        super(h.a.a, dVar);
        m mVar = (i2 & 16) != 0 ? m.f : null;
        if (dVar == null) {
            i.f("moduleName");
            throw null;
        } else if (jVar == null) {
            i.f("storageManager");
            throw null;
        } else if (gVar == null) {
            i.f("builtIns");
            throw null;
        } else if (mVar != null) {
            Objects.requireNonNull(h.c);
            this.n = jVar;
            this.o = gVar;
            if (dVar.g) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(mVar);
                this.h = linkedHashMap;
                linkedHashMap.put(n0.a.a.a.u0.m.l1.g.a, new n(null));
                this.k = true;
                this.l = jVar.g(new a0(this));
                this.m = m0.k.a.a.Y1(new z(this));
                return;
            }
            throw new IllegalArgumentException("Module name must be special: " + dVar);
        } else {
            i.f("capabilities");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.w
    public <T> T D0(w.a<T> aVar) {
        if (aVar != null) {
            T t = (T) this.h.get(aVar);
            if (!(t instanceof Object)) {
                return null;
            }
            return t;
        }
        i.f("capability");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.w
    public boolean G(w wVar) {
        if (wVar == null) {
            i.f("targetModule");
            throw null;
        } else if (i.a(this, wVar)) {
            return true;
        } else {
            x xVar = this.i;
            if (xVar != null) {
                return f.e(xVar.a(), wVar) || f0().contains(wVar) || wVar.f0().contains(this);
            }
            i.e();
            throw null;
        }
    }

    public final void J0(b0... b0VarArr) {
        this.i = new y(m0.k.a.a.Y2(b0VarArr), n0.v.n.f, l.f);
    }

    @Override // n0.a.a.a.u0.b.k
    public k c() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.w
    public List<w> f0() {
        x xVar = this.i;
        if (xVar != null) {
            return xVar.c();
        }
        StringBuilder s = m0.b.a.a.a.s("Dependencies of module ");
        s.append(v0());
        s.append(" were not set");
        throw new AssertionError(s.toString());
    }

    public void g0() {
        if (!this.k) {
            throw new t("Accessing invalid module descriptor " + this);
        }
    }

    @Override // n0.a.a.a.u0.b.k
    public <R, D> R i0(n0.a.a.a.u0.b.m<R, D> mVar, D d) {
        if (mVar != null) {
            return mVar.g(this, d);
        }
        i.f("visitor");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.w
    public n0.a.a.a.u0.b.b0 n0(b bVar) {
        if (bVar != null) {
            g0();
            return (n0.a.a.a.u0.b.b0) ((b.m) this.l).i(bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.w
    public n0.a.a.a.u0.a.g t() {
        return this.o;
    }

    public final String v0() {
        String str = d().f;
        i.b(str, "name.toString()");
        return str;
    }

    @Override // n0.a.a.a.u0.b.w
    public Collection<n0.a.a.a.u0.f.b> x(n0.a.a.a.u0.f.b bVar, n0.z.b.l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (bVar != null) {
            g0();
            g0();
            return ((l) this.m.getValue()).x(bVar, lVar);
        }
        i.f("fqName");
        throw null;
    }
}
