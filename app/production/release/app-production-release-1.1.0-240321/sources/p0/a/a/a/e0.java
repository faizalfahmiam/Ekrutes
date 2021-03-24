package p0.a.a.a;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.f1;
import p0.a.a.a.u0.m.y0;
import p0.a.c;
import p0.a.d;
import p0.a.j;
import p0.a.k;
import p0.a.m;
import p0.a.n;
import p0.g;
import p0.h;
import p0.v.f;
import p0.v.l;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public final class e0 implements k {
    public static final /* synthetic */ j[] d = {u.c(new p(u.a(e0.class), "javaType", "getJavaType$kotlin_reflection()Ljava/lang/reflect/Type;")), u.c(new p(u.a(e0.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), u.c(new p(u.a(e0.class), "arguments", "getArguments()Ljava/util/List;"))};
    public final j0 a;
    public final j0 b = o0.k.a.a.b2(new b(this));
    public final d0 c;

    public static final class a extends p0.z.c.j implements p0.z.b.a<List<? extends m>> {
        public final /* synthetic */ e0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(e0 e0Var) {
            super(0);
            this.g = e0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends m> invoke() {
            m mVar;
            List<y0> V0 = this.g.c.V0();
            if (V0.isEmpty()) {
                return l.f;
            }
            g X1 = o0.k.a.a.X1(h.PUBLICATION, new d0(this));
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(V0, 10));
            int i = 0;
            for (T t : V0) {
                int i2 = i + 1;
                if (i >= 0) {
                    T t2 = t;
                    if (t2.d()) {
                        mVar = m.c;
                    } else {
                        d0 b = t2.b();
                        i.b(b, "typeProjection.type");
                        e0 e0Var = new e0(b, new c0(i, this, X1, null));
                        int ordinal = t2.c().ordinal();
                        if (ordinal == 0) {
                            mVar = new m(n.INVARIANT, e0Var);
                        } else if (ordinal == 1) {
                            mVar = new m(n.IN, e0Var);
                        } else if (ordinal == 2) {
                            mVar = new m(n.OUT, e0Var);
                        } else {
                            throw new p0.j();
                        }
                    }
                    arrayList.add(mVar);
                    i = i2;
                } else {
                    f.T();
                    throw null;
                }
            }
            return arrayList;
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<d> {
        public final /* synthetic */ e0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(e0 e0Var) {
            super(0);
            this.g = e0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public d invoke() {
            e0 e0Var = this.g;
            return e0Var.b(e0Var.c);
        }
    }

    public e0(d0 d0Var, p0.z.b.a<? extends Type> aVar) {
        this.c = d0Var;
        this.a = o0.k.a.a.b2(aVar);
        o0.k.a.a.b2(new a(this));
    }

    @Override // p0.a.k
    public d a() {
        j0 j0Var = this.b;
        j jVar = d[1];
        return (d) j0Var.a();
    }

    public final d b(d0 d0Var) {
        d0 b2;
        p0.a.a.a.u0.b.h d2 = d0Var.W0().d();
        if (d2 instanceof e) {
            Class<?> g = r0.g((e) d2);
            if (g == null) {
                return null;
            }
            if (g.isArray()) {
                y0 y0Var = (y0) f.Q(d0Var.V0());
                if (y0Var == null || (b2 = y0Var.b()) == null) {
                    return new a(g);
                }
                i.b(b2, "type.arguments.singleOrN…return KClassImpl(jClass)");
                d b3 = b(b2);
                if (b3 != null) {
                    return new a(p0.a.a.a.u0.b.d1.b.b.a(o0.k.a.a.H0(o0.k.a.a.K0(b3))));
                }
                throw new h0("Cannot determine classifier for array element type: " + this);
            } else if (f1.g(d0Var)) {
                return new a(g);
            } else {
                List<c<? extends Object>> list = p0.a.a.a.u0.b.d1.b.b.a;
                Class<? extends Object> cls = p0.a.a.a.u0.b.d1.b.b.b.get(g);
                if (cls != null) {
                    g = cls;
                }
                return new a(g);
            }
        } else if (d2 instanceof r0) {
            return new g0((r0) d2);
        } else {
            if (!(d2 instanceof q0)) {
                return null;
            }
            throw new p0.k(o0.b.a.a.a.h("An operation is not implemented: ", "Type alias classifiers are not yet supported"));
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof e0) && i.a(this.c, ((e0) obj).c);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        n0 n0Var = n0.b;
        return n0.e(this.c);
    }
}
