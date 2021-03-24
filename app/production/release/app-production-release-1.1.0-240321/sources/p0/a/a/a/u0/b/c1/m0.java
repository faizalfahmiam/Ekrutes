package p0.a.a.a.u0.b.c1;

import java.util.Objects;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.c1.s;
import p0.a.a.a.u0.b.d;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.d1;
import p0.a.j;
import p0.q;
import p0.z.c.f;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public final class m0 extends s implements l0 {
    public static final /* synthetic */ j[] L = {u.c(new p(u.a(m0.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};
    public static final a M = new a(null);
    public d I;
    public final p0.a.a.a.u0.l.j J;
    public final q0 K;

    public static final class a {
        public a(f fVar) {
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<m0> {
        public final /* synthetic */ m0 g;
        public final /* synthetic */ d h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(m0 m0Var, d dVar) {
            super(0);
            this.g = m0Var;
            this.h = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public m0 invoke() {
            m0 m0Var = this.g;
            p0.a.a.a.u0.l.j jVar = m0Var.J;
            q0 q0Var = m0Var.K;
            d dVar = this.h;
            h r = dVar.r();
            b.a o = this.h.o();
            i.b(o, "underlyingConstructorDescriptor.kind");
            p0.a.a.a.u0.b.m0 v = this.g.K.v();
            i.b(v, "typeAliasDescriptor.source");
            m0 m0Var2 = new m0(jVar, q0Var, dVar, m0Var, r, o, v);
            a aVar = m0.M;
            q0 q0Var2 = this.g.K;
            Objects.requireNonNull(aVar);
            i0 i0Var = null;
            d1 d = q0Var2.k() == null ? null : d1.d(q0Var2.E0());
            if (d == null) {
                return null;
            }
            i0 I = this.h.I();
            if (I != null) {
                i0Var = I.e(d);
            }
            m0Var2.V0(null, i0Var, this.g.K.z(), this.g.j(), this.g.i(), v.FINAL, this.g.K.h());
            return m0Var2;
        }
    }

    public m0(p0.a.a.a.u0.l.j jVar, q0 q0Var, d dVar, l0 l0Var, h hVar, b.a aVar, p0.a.a.a.u0.b.m0 m0Var) {
        super(q0Var, l0Var, hVar, p0.a.a.a.u0.f.d.t("<init>"), aVar, m0Var);
        this.J = jVar;
        this.K = q0Var;
        this.w = q0Var.I0();
        jVar.c(new b(this, dVar));
        this.I = dVar;
    }

    @Override // p0.a.a.a.u0.b.c1.s
    public s J0(k kVar, s sVar, b.a aVar, p0.a.a.a.u0.f.d dVar, h hVar, p0.a.a.a.u0.b.m0 m0Var) {
        if (kVar == null) {
            i.f("newOwner");
            throw null;
        } else if (aVar == null) {
            i.f("kind");
            throw null;
        } else if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (m0Var != null) {
            return new m0(this.J, this.K, this.I, this, hVar, b.a.DECLARATION, m0Var);
        } else {
            i.f("source");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.j
    public boolean Q() {
        return this.I.Q();
    }

    @Override // p0.a.a.a.u0.b.j
    public e R() {
        e R = this.I.R();
        i.b(R, "underlyingConstructorDescriptor.constructedClass");
        return R;
    }

    @Override // p0.a.a.a.u0.b.c1.l0
    public d X() {
        return this.I;
    }

    /* renamed from: b1 */
    public l0 v0(k kVar, v vVar, z0 z0Var, b.a aVar, boolean z) {
        if (kVar == null) {
            i.f("newOwner");
            throw null;
        } else if (vVar == null) {
            i.f("modality");
            throw null;
        } else if (z0Var == null) {
            i.f("visibility");
            throw null;
        } else if (aVar != null) {
            s.c cVar = (s.c) w();
            cVar.l(kVar);
            cVar.n(vVar);
            cVar.i(z0Var);
            cVar.o(aVar);
            cVar.w(z);
            p0.a.a.a.u0.b.s g = cVar.g();
            if (g != null) {
                return (l0) g;
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        } else {
            i.f("kind");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.s, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.j, p0.a.a.a.u0.b.l
    public p0.a.a.a.u0.b.i c() {
        return this.K;
    }

    /* renamed from: c1 */
    public l0 g0() {
        p0.a.a.a.u0.b.s a2 = super.g0();
        if (a2 != null) {
            return (l0) a2;
        }
        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
    }

    /* renamed from: d1 */
    public l0 e(d1 d1Var) {
        if (d1Var != null) {
            p0.a.a.a.u0.b.s e = super.e(d1Var);
            if (e != null) {
                m0 m0Var = (m0) e;
                d1 d = d1.d(m0Var.i());
                i.b(d, "TypeSubstitutor.create(s…asConstructor.returnType)");
                d e2 = this.I.a().e(d);
                if (e2 == null) {
                    return null;
                }
                m0Var.I = e2;
                return m0Var;
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        }
        i.f("substitutor");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.c1.s, p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.j
    public d0 i() {
        d0 d0Var = this.l;
        if (d0Var != null) {
            return d0Var;
        }
        i.e();
        throw null;
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.s, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.j, p0.a.a.a.u0.b.l
    /* renamed from: c  reason: collision with other method in class */
    public k m8c() {
        return this.K;
    }
}
