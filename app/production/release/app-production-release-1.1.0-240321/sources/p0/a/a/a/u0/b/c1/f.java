package p0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.List;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.n;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.f1;
import p0.a.a.a.u0.m.i1;
import p0.a.a.a.u0.m.v0;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public abstract class f extends n implements q0 {
    public List<? extends r0> j;
    public final b k = new b(this);
    public final z0 l;

    public static final class a extends j implements l<i1, Boolean> {
        public final /* synthetic */ f g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(f fVar) {
            super(1);
            this.g = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Boolean i(i1 i1Var) {
            i1 i1Var2 = i1Var;
            i.b(i1Var2, "type");
            boolean z = false;
            if (!o0.k.a.a.A1(i1Var2)) {
                h d = i1Var2.W0().d();
                if ((d instanceof r0) && (i.a(((r0) d).c(), this.g) ^ true)) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class b implements v0 {
        public final /* synthetic */ f a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(f fVar) {
            this.a = fVar;
        }

        @Override // p0.a.a.a.u0.m.v0
        public v0 a(p0.a.a.a.u0.m.l1.f fVar) {
            return this;
        }

        @Override // p0.a.a.a.u0.m.v0
        public boolean b() {
            return true;
        }

        @Override // p0.a.a.a.u0.m.v0
        public h d() {
            return this.a;
        }

        @Override // p0.a.a.a.u0.m.v0
        public Collection<d0> e() {
            Collection<d0> e = ((p0.a.a.a.u0.k.b.g0.l) this.a).J().W0().e();
            i.b(e, "declarationDescriptor.un…pe.constructor.supertypes");
            return e;
        }

        /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.util.List<? extends p0.a.a.a.u0.b.r0>, java.util.List<p0.a.a.a.u0.b.r0> */
        @Override // p0.a.a.a.u0.m.v0
        public List<r0> f() {
            List list = ((p0.a.a.a.u0.k.b.g0.l) this.a).p;
            if (list != null) {
                return list;
            }
            i.g("typeConstructorParameters");
            throw null;
        }

        @Override // p0.a.a.a.u0.m.v0
        public g t() {
            return p0.a.a.a.u0.j.u.b.f(this.a);
        }

        public String toString() {
            StringBuilder s = o0.b.a.a.a.s("[typealias ");
            s.append(this.a.d().j());
            s.append(']');
            return s.toString();
        }
    }

    public f(k kVar, p0.a.a.a.u0.b.a1.h hVar, d dVar, m0 m0Var, z0 z0Var) {
        super(kVar, hVar, dVar, m0Var);
        this.l = z0Var;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean H() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean I0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.c1.m, p0.a.a.a.u0.b.k
    public h a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.c1.m, p0.a.a.a.u0.b.k
    /* renamed from: a  reason: collision with other method in class */
    public k m5a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.c1.n
    public n g0() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.u, p0.a.a.a.u0.b.o
    public z0 h() {
        return this.l;
    }

    @Override // p0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        if (mVar != null) {
            return mVar.j(this, d);
        }
        i.f("visitor");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean j0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.i
    public boolean k0() {
        return f1.c(((p0.a.a.a.u0.k.b.g0.l) this).J(), new a(this));
    }

    @Override // p0.a.a.a.u0.b.h
    public v0 l() {
        return this.k;
    }

    @Override // p0.a.a.a.u0.b.c1.m
    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("typealias ");
        s.append(d().j());
        return s.toString();
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: java.util.List<? extends p0.a.a.a.u0.b.r0>, java.util.List<p0.a.a.a.u0.b.r0> */
    @Override // p0.a.a.a.u0.b.i
    public List<r0> z() {
        List list = this.j;
        if (list != null) {
            return list;
        }
        i.g("declaredTypeParametersImpl");
        throw null;
    }
}
