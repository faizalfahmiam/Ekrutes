package n0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.x0;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.g;
import n0.q;
import n0.z.c.i;
import n0.z.c.j;

public class o0 extends p0 implements w0 {
    public final w0 k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final d0 p;

    public static final class a extends o0 {
        public final g q;

        /* renamed from: n0.a.a.a.u0.b.c1.o0$a$a  reason: collision with other inner class name */
        public static final class C0127a extends j implements n0.z.b.a<List<? extends x0>> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0127a(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public List<? extends x0> invoke() {
                return (List) this.g.q.getValue();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(n0.a.a.a.u0.b.a aVar, w0 w0Var, int i, h hVar, d dVar, d0 d0Var, boolean z, boolean z2, boolean z3, d0 d0Var2, m0 m0Var, n0.z.b.a<? extends List<? extends x0>> aVar2) {
            super(aVar, w0Var, i, hVar, dVar, d0Var, z, z2, z3, d0Var2, m0Var);
            if (m0Var == null) {
                i.f("source");
                throw null;
            } else if (aVar2 != null) {
                this.q = m0.k.a.a.Y1(aVar2);
            } else {
                i.f("destructuringVariables");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.b.w0, n0.a.a.a.u0.b.c1.o0
        public w0 M0(n0.a.a.a.u0.b.a aVar, d dVar, int i) {
            h r = r();
            i.b(r, "annotations");
            d0 b = b();
            i.b(b, "type");
            boolean h0 = h0();
            boolean z = this.n;
            boolean z2 = this.o;
            d0 d0Var = this.p;
            m0 m0Var = m0.a;
            i.b(m0Var, "SourceElement.NO_SOURCE");
            return new a(aVar, null, i, r, dVar, b, h0, z, z2, d0Var, m0Var, new C0127a(this));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0(n0.a.a.a.u0.b.a aVar, w0 w0Var, int i, h hVar, d dVar, d0 d0Var, boolean z, boolean z2, boolean z3, d0 d0Var2, m0 m0Var) {
        super(aVar, hVar, dVar, d0Var, m0Var);
        if (aVar == null) {
            i.f("containingDeclaration");
            throw null;
        } else if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (dVar == null) {
            i.f("name");
            throw null;
        } else if (d0Var == null) {
            i.f("outType");
            throw null;
        } else if (m0Var != null) {
            this.l = i;
            this.m = z;
            this.n = z2;
            this.o = z3;
            this.p = d0Var2;
            this.k = w0Var != null ? w0Var : this;
        } else {
            i.f("source");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.w0
    public boolean D() {
        return this.n;
    }

    @Override // n0.a.a.a.u0.b.x0
    public /* bridge */ /* synthetic */ n0.a.a.a.u0.j.s.g G0() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.w0
    public boolean H0() {
        return this.o;
    }

    @Override // n0.a.a.a.u0.b.w0
    public w0 M0(n0.a.a.a.u0.b.a aVar, d dVar, int i) {
        h r = r();
        i.b(r, "annotations");
        d0 b = b();
        i.b(b, "type");
        boolean h0 = h0();
        boolean z = this.n;
        boolean z2 = this.o;
        d0 d0Var = this.p;
        m0 m0Var = m0.a;
        i.b(m0Var, "SourceElement.NO_SOURCE");
        return new o0(aVar, null, i, r, dVar, b, h0, z, z2, d0Var, m0Var);
    }

    @Override // n0.a.a.a.u0.b.x0
    public boolean O() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.w0
    public d0 P() {
        return this.p;
    }

    @Override // n0.a.a.a.u0.b.c1.n, n0.a.a.a.u0.b.c1.m, n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.w0, n0.a.a.a.u0.b.c1.p0, n0.a.a.a.u0.b.c1.p0, n0.a.a.a.u0.b.k
    /* renamed from: a */
    public w0 v0() {
        w0 w0Var = this.k;
        return w0Var == this ? this : w0Var.a();
    }

    @Override // n0.a.a.a.u0.b.l, n0.a.a.a.u0.b.c1.n, n0.a.a.a.u0.b.v0, n0.a.a.a.u0.b.w0, n0.a.a.a.u0.b.k
    public n0.a.a.a.u0.b.a c() {
        k c = super.c();
        if (c != null) {
            return (n0.a.a.a.u0.b.a) c;
        }
        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
    }

    /* Return type fixed from 'n0.a.a.a.u0.b.l' to match base method */
    @Override // n0.a.a.a.u0.b.o0
    public n0.a.a.a.u0.b.a e(d1 d1Var) {
        if (d1Var == null) {
            i.f("substitutor");
            throw null;
        } else if (d1Var.h()) {
            return this;
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.w0, n0.a.a.a.u0.b.c1.p0
    public Collection<w0> g() {
        Collection<? extends n0.a.a.a.u0.b.a> g = c().g();
        i.b(g, "containingDeclaration.overriddenDescriptors");
        ArrayList arrayList = new ArrayList(m0.k.a.a.A(g, 10));
        for (T t : g) {
            i.b(t, "it");
            arrayList.add(t.j().get(this.l));
        }
        return arrayList;
    }

    @Override // n0.a.a.a.u0.b.o
    public z0 h() {
        z0 z0Var = y0.f;
        i.b(z0Var, "Visibilities.LOCAL");
        return z0Var;
    }

    @Override // n0.a.a.a.u0.b.w0
    public boolean h0() {
        if (this.m) {
            b.a o2 = ((b) c()).o();
            i.b(o2, "(containingDeclaration a…bleMemberDescriptor).kind");
            if (o2.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        if (mVar != null) {
            return mVar.h(this, d);
        }
        i.f("visitor");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.w0
    public int s() {
        return this.l;
    }
}
