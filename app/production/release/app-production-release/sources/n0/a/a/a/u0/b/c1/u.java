package n0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.l.g;
import n0.a.j;
import n0.v.f;
import n0.z.c.p;

public final class u extends m implements b0 {
    public static final /* synthetic */ j[] l = {n0.z.c.u.c(new p(n0.z.c.u.a(u.class), "fragments", "getFragments()Ljava/util/List;"))};
    public final g h;
    public final i i;
    public final b0 j;
    public final n0.a.a.a.u0.f.b k;

    public static final class a extends n0.z.c.j implements n0.z.b.a<List<? extends y>> {
        public final /* synthetic */ u g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(u uVar) {
            super(0);
            this.g = uVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends y> invoke() {
            b0 b0Var = this.g.j;
            b0Var.g0();
            return ((l) b0Var.m.getValue()).a(this.g.k);
        }
    }

    public static final class b extends n0.z.c.j implements n0.z.b.a<i> {
        public final /* synthetic */ u g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(u uVar) {
            super(0);
            this.g = uVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public i invoke() {
            if (this.g.c0().isEmpty()) {
                return i.b.b;
            }
            List<y> c0 = this.g.c0();
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(c0, 10));
            Iterator<T> it = c0.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().y());
            }
            u uVar = this.g;
            List J = f.J(arrayList, new k0(uVar.j, uVar.k));
            StringBuilder s = m0.b.a.a.a.s("package view scope for ");
            s.append(this.g.k);
            s.append(" in ");
            s.append(this.g.j.d());
            return new n0.a.a.a.u0.j.w.b(s.toString(), J);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(b0 b0Var, n0.a.a.a.u0.f.b bVar, n0.a.a.a.u0.l.j jVar) {
        super(h.a.a, bVar.g());
        if (b0Var == null) {
            n0.z.c.i.f("module");
            throw null;
        } else if (jVar != null) {
            Objects.requireNonNull(h.c);
            this.j = b0Var;
            this.k = bVar;
            this.h = jVar.a(new a(this));
            this.i = new n0.a.a.a.u0.j.w.h(jVar.a(new b(this)));
        } else {
            n0.z.c.i.f("storageManager");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.k
    public k c() {
        if (this.k.d()) {
            return null;
        }
        b0 b0Var = this.j;
        n0.a.a.a.u0.f.b e = this.k.e();
        n0.z.c.i.b(e, "fqName.parent()");
        return b0Var.n0(e);
    }

    @Override // n0.a.a.a.u0.b.b0
    public List<y> c0() {
        return (List) m0.k.a.a.b1(this.h, l[0]);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            obj = null;
        }
        b0 b0Var = (b0) obj;
        if (b0Var == null || !n0.z.c.i.a(this.k, b0Var.f()) || !n0.z.c.i.a(this.j, b0Var.m0())) {
            return false;
        }
        return true;
    }

    @Override // n0.a.a.a.u0.b.b0
    public n0.a.a.a.u0.f.b f() {
        return this.k;
    }

    public int hashCode() {
        return this.k.hashCode() + (this.j.hashCode() * 31);
    }

    @Override // n0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        if (mVar != null) {
            return mVar.d(this, d);
        }
        n0.z.c.i.f("visitor");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.b0
    public boolean isEmpty() {
        return c0().isEmpty();
    }

    @Override // n0.a.a.a.u0.b.b0
    public w m0() {
        return this.j;
    }

    @Override // n0.a.a.a.u0.b.b0
    public i y() {
        return this.i;
    }
}
