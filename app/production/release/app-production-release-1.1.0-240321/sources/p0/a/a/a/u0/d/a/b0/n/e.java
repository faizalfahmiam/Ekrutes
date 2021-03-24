package p0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.b.c1.j;
import p0.a.a.a.u0.b.f;
import p0.a.a.a.u0.b.j0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.p0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.d.a.a0.d;
import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.d.a.d0.w;
import p0.a.a.a.u0.d.a.r;
import p0.a.a.a.u0.d.a.z.g;
import p0.a.a.a.u0.j.w.g;
import p0.a.a.a.u0.m.v0;
import p0.q;
import p0.z.b.l;
import p0.z.c.i;

public final class e extends j implements d {
    public final p0.a.a.a.u0.b.e A;
    public final h m;
    public final f n;
    public final v o;
    public final z0 p;
    public final boolean q;
    public final a r;
    public final g s;
    public final j0<g> t;
    public final g u;
    public final n v;
    public final p0.a.a.a.u0.b.a1.h w;
    public final p0.a.a.a.u0.l.g<List<r0>> x;
    public final h y;
    public final p0.a.a.a.u0.d.a.d0.g z;

    public final class a extends p0.a.a.a.u0.m.b {
        public final p0.a.a.a.u0.l.g<List<r0>> c;

        /* renamed from: p0.a.a.a.u0.d.a.b0.n.e$a$a  reason: collision with other inner class name */
        public static final class C0147a extends p0.z.c.j implements p0.z.b.a<List<? extends r0>> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0147a(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public List<? extends r0> invoke() {
                return o0.k.a.a.D(e.this);
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            super(e.this.m.c.a);
            this.c = e.this.m.c.a.a(new C0147a(this));
        }

        @Override // p0.a.a.a.u0.m.v0
        public boolean b() {
            return true;
        }

        @Override // p0.a.a.a.u0.m.h, p0.a.a.a.u0.m.v0, p0.a.a.a.u0.m.b
        public p0.a.a.a.u0.b.h d() {
            return e.this;
        }

        @Override // p0.a.a.a.u0.m.v0
        public List<r0> f() {
            return (List) this.c.invoke();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:38:0x009d, code lost:
            if ((!r8.d() && r8.h(p0.a.a.a.u0.a.g.e)) != false) goto L_0x00a1;
         */
        /* JADX WARNING: Removed duplicated region for block: B:101:0x0240  */
        /* JADX WARNING: Removed duplicated region for block: B:102:0x0245  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x008c  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00a3  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00b9  */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x019b  */
        /* JADX WARNING: Removed duplicated region for block: B:87:0x01e4  */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x0201  */
        @Override // p0.a.a.a.u0.m.h
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.util.Collection<p0.a.a.a.u0.m.d0> h() {
            /*
            // Method dump skipped, instructions count: 602
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.b0.n.e.a.h():java.util.Collection");
        }

        @Override // p0.a.a.a.u0.m.h
        public p0 k() {
            return e.this.m.c.m;
        }

        @Override // p0.a.a.a.u0.m.b
        public p0.a.a.a.u0.b.e o() {
            return e.this;
        }

        public String toString() {
            String j = e.this.d().j();
            i.b(j, "name.asString()");
            return j;
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<List<? extends r0>> {
        public final /* synthetic */ e g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(e eVar) {
            super(0);
            this.g = eVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends r0> invoke() {
            List<w> A = this.g.z.A();
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(A, 10));
            for (T t : A) {
                r0 a = this.g.m.d.a(t);
                if (a != null) {
                    arrayList.add(a);
                } else {
                    throw new AssertionError("Parameter " + ((Object) t) + " surely belongs to class " + this.g.z + ", so it must be resolved");
                }
            }
            return arrayList;
        }
    }

    public static final class c extends p0.z.c.j implements l<p0.a.a.a.u0.m.l1.f, g> {
        public final /* synthetic */ e g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(e eVar) {
            super(1);
            this.g = eVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public g i(p0.a.a.a.u0.m.l1.f fVar) {
            if (fVar != null) {
                e eVar = this.g;
                return new g(eVar.m, eVar, eVar.z, eVar.A != null, eVar.s);
            }
            i.f("kotlinTypeRefiner");
            throw null;
        }
    }

    static {
        p0.v.f.M("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(h hVar, k kVar, p0.a.a.a.u0.d.a.d0.g gVar, p0.a.a.a.u0.b.e eVar) {
        super(hVar.c.a, kVar, gVar.d(), hVar.c.j.a(gVar), false);
        v vVar;
        v vVar2 = v.FINAL;
        if (hVar == null) {
            i.f("outerContext");
            throw null;
        } else if (kVar == null) {
            i.f("containingDeclaration");
            throw null;
        } else if (gVar != null) {
            this.y = hVar;
            this.z = gVar;
            this.A = eVar;
            h w2 = o0.k.a.a.w(hVar, this, gVar, 0, 4);
            this.m = w2;
            Objects.requireNonNull((g.a) w2.c.g);
            gVar.G();
            this.n = gVar.C() ? f.ANNOTATION_CLASS : gVar.E() ? f.INTERFACE : gVar.p() ? f.ENUM_CLASS : f.CLASS;
            if (!gVar.C() && !gVar.p()) {
                boolean z2 = gVar.F() || gVar.E();
                boolean z3 = !gVar.x();
                if (z2) {
                    vVar = v.ABSTRACT;
                } else {
                    vVar = z3 ? v.OPEN : vVar;
                }
                vVar2 = vVar;
            }
            this.o = vVar2;
            this.p = gVar.h();
            this.q = gVar.m() != null && !gVar.R();
            this.r = new a();
            g gVar2 = new g(w2, this, gVar, eVar != null, null);
            this.s = gVar2;
            j0.a aVar = j0.f;
            p0.a.a.a.u0.d.a.b0.c cVar = w2.c;
            this.t = aVar.a(this, cVar.a, cVar.u.c(), new c(this));
            this.u = new p0.a.a.a.u0.j.w.g(gVar2);
            this.v = new n(w2, gVar, this);
            this.w = o0.k.a.a.z2(w2, gVar);
            this.x = w2.c.a.a(new b(this));
        } else {
            i.f("jClass");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.e
    public p0.a.a.a.u0.b.e A0() {
        return null;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean I0() {
        return false;
    }

    /* renamed from: J0 */
    public g F0() {
        p0.a.a.a.u0.j.w.i F0 = super.F0();
        if (F0 != null) {
            return (g) F0;
        }
        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean L() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean S0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.c1.w
    public p0.a.a.a.u0.j.w.i b0(p0.a.a.a.u0.m.l1.f fVar) {
        if (fVar != null) {
            return this.t.a(fVar);
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public Collection<p0.a.a.a.u0.b.e> d0() {
        return p0.v.l.f;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.u, p0.a.a.a.u0.b.o
    public z0 h() {
        z0 z0Var = (!i.a(this.p, y0.a) || this.z.m() != null) ? this.p : r.a;
        i.b(z0Var, "if (visibility == Visibi…ISIBILITY else visibility");
        return z0Var;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean j0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.i
    public boolean k0() {
        return this.q;
    }

    @Override // p0.a.a.a.u0.b.h
    public v0 l() {
        return this.r;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.u
    public v m() {
        return this.o;
    }

    @Override // p0.a.a.a.u0.b.e
    public Collection n() {
        return (List) this.s.m.invoke();
    }

    @Override // p0.a.a.a.u0.b.e
    public f o() {
        return this.n;
    }

    @Override // p0.a.a.a.u0.b.a1.a
    public p0.a.a.a.u0.b.a1.h r() {
        return this.w;
    }

    public String toString() {
        StringBuilder s2 = o0.b.a.a.a.s("Lazy Java class ");
        s2.append(p0.a.a.a.u0.j.u.b.i(this));
        return s2.toString();
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean u() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.c1.b
    public p0.a.a.a.u0.j.w.i u0() {
        return this.u;
    }

    @Override // p0.a.a.a.u0.b.e
    public p0.a.a.a.u0.b.d w0() {
        return null;
    }

    @Override // p0.a.a.a.u0.b.e
    public p0.a.a.a.u0.j.w.i x0() {
        return this.v;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.i
    public List<r0> z() {
        return (List) this.x.invoke();
    }
}
