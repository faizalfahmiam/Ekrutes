package p0.a.a.a.u0.k.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.b.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.c1.g0;
import p0.a.a.a.u0.b.c1.h0;
import p0.a.a.a.u0.b.c1.o0;
import p0.a.a.a.u0.b.c1.r;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.e.s;
import p0.a.a.a.u0.e.u;
import p0.a.a.a.u0.e.v;
import p0.a.a.a.u0.e.x;
import p0.a.a.a.u0.e.z.b;
import p0.a.a.a.u0.e.z.f;
import p0.a.a.a.u0.e.z.g;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.j.s.g;
import p0.a.a.a.u0.k.b.g0.g;
import p0.a.a.a.u0.k.b.y;
import p0.a.a.a.u0.m.d0;
import p0.v.f;
import p0.v.l;
import p0.v.m;
import p0.z.c.i;
import p0.z.c.j;

public final class v {
    public final e a;
    public final l b;

    public static final class a extends j implements p0.z.b.a<List<? extends p0.a.a.a.u0.b.a1.c>> {
        public final /* synthetic */ v g;
        public final /* synthetic */ p h;
        public final /* synthetic */ b i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(v vVar, p pVar, b bVar) {
            super(0);
            this.g = vVar;
            this.h = pVar;
            this.i = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends p0.a.a.a.u0.b.a1.c> invoke() {
            v vVar = this.g;
            y a = vVar.a(vVar.b.e);
            List V = a != null ? f.V(this.g.b.c.f.h(a, this.h, this.i)) : null;
            return V != null ? V : l.f;
        }
    }

    public static final class b extends j implements p0.z.b.a<List<? extends p0.a.a.a.u0.b.a1.c>> {
        public final /* synthetic */ v g;
        public final /* synthetic */ boolean h;
        public final /* synthetic */ n i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(v vVar, boolean z, n nVar) {
            super(0);
            this.g = vVar;
            this.h = z;
            this.i = nVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends p0.a.a.a.u0.b.a1.c> invoke() {
            List list;
            List<p0.a.a.a.u0.b.a1.c> list2;
            v vVar = this.g;
            y a = vVar.a(vVar.b.e);
            if (a != null) {
                if (this.h) {
                    list2 = this.g.b.c.f.e(a, this.i);
                } else {
                    list2 = this.g.b.c.f.b(a, this.i);
                }
                list = f.V(list2);
            } else {
                list = null;
            }
            return list != null ? list : l.f;
        }
    }

    public static final class c extends j implements p0.z.b.a<g<?>> {
        public final /* synthetic */ v g;
        public final /* synthetic */ n h;
        public final /* synthetic */ p0.a.a.a.u0.k.b.g0.j i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(v vVar, n nVar, p0.a.a.a.u0.k.b.g0.j jVar) {
            super(0);
            this.g = vVar;
            this.h = nVar;
            this.i = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public g<?> invoke() {
            v vVar = this.g;
            y a = vVar.a(vVar.b.e);
            if (a != null) {
                c<p0.a.a.a.u0.b.a1.c, g<?>> cVar = this.g.b.c.f;
                n nVar = this.h;
                d0 i2 = this.i.i();
                i.b(i2, "property.returnType");
                return cVar.i(a, nVar, i2);
            }
            i.e();
            throw null;
        }
    }

    public static final class d extends j implements p0.z.b.a<List<? extends p0.a.a.a.u0.b.a1.c>> {
        public final /* synthetic */ int g;
        public final /* synthetic */ u h;
        public final /* synthetic */ v i;
        public final /* synthetic */ y j;
        public final /* synthetic */ p k;
        public final /* synthetic */ b l;
        public final /* synthetic */ p0.a.a.a.u0.b.a m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(int i2, u uVar, v vVar, y yVar, p pVar, b bVar, p0.a.a.a.u0.b.a aVar) {
            super(0);
            this.g = i2;
            this.h = uVar;
            this.i = vVar;
            this.j = yVar;
            this.k = pVar;
            this.l = bVar;
            this.m = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends p0.a.a.a.u0.b.a1.c> invoke() {
            return f.V(this.i.b.c.f.d(this.j, this.k, this.l, this.g, this.h));
        }
    }

    public v(l lVar) {
        this.b = lVar;
        j jVar = lVar.c;
        this.a = new e(jVar.c, jVar.l);
    }

    public final y a(k kVar) {
        if (kVar instanceof y) {
            p0.a.a.a.u0.f.b f = ((y) kVar).f();
            l lVar = this.b;
            return new y.b(f, lVar.d, lVar.f, lVar.i);
        } else if (kVar instanceof p0.a.a.a.u0.k.b.g0.d) {
            return ((p0.a.a.a.u0.k.b.g0.d) kVar).x;
        } else {
            return null;
        }
    }

    public final g.a b(p0.a.a.a.u0.k.b.g0.g gVar, c0 c0Var) {
        g.a aVar = g.a.COMPATIBLE;
        if (!l(gVar)) {
            return aVar;
        }
        Iterator<T> it = c0Var.c().iterator();
        while (it.hasNext()) {
            it.next().getUpperBounds();
        }
        return c0Var.h ? g.a.INCOMPATIBLE : aVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:95:0x012f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Comparable, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x00a4 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.k.b.g0.g.a c(p0.a.a.a.u0.k.b.g0.b r8, p0.a.a.a.u0.b.i0 r9, java.util.Collection<? extends p0.a.a.a.u0.b.w0> r10, java.util.Collection<? extends p0.a.a.a.u0.b.r0> r11, p0.a.a.a.u0.m.d0 r12, boolean r13) {
        /*
        // Method dump skipped, instructions count: 341
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.k.b.v.c(p0.a.a.a.u0.k.b.g0.b, p0.a.a.a.u0.b.i0, java.util.Collection, java.util.Collection, p0.a.a.a.u0.m.d0, boolean):p0.a.a.a.u0.k.b.g0.g$a");
    }

    public final boolean d(d0 d0Var) {
        return p0.a.a.a.u0.m.o1.c.t(d0Var, u.i);
    }

    public final h e(p pVar, int i, b bVar) {
        if (p0.a.a.a.u0.e.z.b.b.d(i).booleanValue()) {
            return new p0.a.a.a.u0.k.b.g0.n(this.b.c.b, new a(this, pVar, bVar));
        }
        Objects.requireNonNull(h.c);
        return h.a.a;
    }

    public final i0 f() {
        k kVar = this.b.e;
        if (!(kVar instanceof e)) {
            kVar = null;
        }
        e eVar = (e) kVar;
        if (eVar != null) {
            return eVar.U0();
        }
        return null;
    }

    public final h g(n nVar, boolean z) {
        if (p0.a.a.a.u0.e.z.b.b.d(nVar.i).booleanValue()) {
            return new p0.a.a.a.u0.k.b.g0.n(this.b.c.b, new b(this, z, nVar));
        }
        Objects.requireNonNull(h.c);
        return h.a.a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ba  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.b.d h(p0.a.a.a.u0.e.d r21, boolean r22) {
        /*
        // Method dump skipped, instructions count: 228
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.k.b.v.h(p0.a.a.a.u0.e.d, boolean):p0.a.a.a.u0.b.d");
    }

    public final l0 i(p0.a.a.a.u0.e.i iVar) {
        int i;
        h hVar;
        p0.a.a.a.u0.e.z.g gVar;
        d0 e;
        boolean z = true;
        if ((iVar.h & 1) != 1) {
            z = false;
        }
        if (z) {
            i = iVar.i;
        } else {
            int i2 = iVar.j;
            i = ((i2 >> 8) << 6) + (i2 & 63);
        }
        b bVar = b.FUNCTION;
        h e2 = e(iVar, i, bVar);
        if (o0.k.a.a.j1(iVar)) {
            hVar = new p0.a.a.a.u0.k.b.g0.a(this.b.c.b, new w(this, iVar, bVar));
        } else {
            Objects.requireNonNull(h.c);
            hVar = h.a.a;
        }
        if (i.a(p0.a.a.a.u0.j.u.b.h(this.b.e).c(o0.k.a.a.P0(this.b.d, iVar.k)), a0.a)) {
            g.a aVar = p0.a.a.a.u0.e.z.g.c;
            p0.a.a.a.u0.e.z.g gVar2 = p0.a.a.a.u0.e.z.g.b;
            gVar = p0.a.a.a.u0.e.z.g.b;
        } else {
            gVar = this.b.g;
        }
        l lVar = this.b;
        k kVar = lVar.e;
        p0.a.a.a.u0.f.d P0 = o0.k.a.a.P0(lVar.d, iVar.k);
        b.a a2 = z.a(p0.a.a.a.u0.e.z.b.l.d(i));
        l lVar2 = this.b;
        p0.a.a.a.u0.k.b.g0.k kVar2 = new p0.a.a.a.u0.k.b.g0.k(kVar, null, e2, P0, a2, iVar, lVar2.d, lVar2.f, gVar, lVar2.i, null);
        l lVar3 = this.b;
        List<s> list = iVar.n;
        i.b(list, "proto.typeParameterList");
        l b2 = l.b(lVar3, kVar2, list, null, null, null, null, 60);
        q q2 = o0.k.a.a.q2(iVar, this.b.f);
        i0 U = (q2 == null || (e = b2.a.e(q2)) == null) ? null : o0.k.a.a.U(kVar2, e, hVar);
        i0 f = f();
        List<r0> c2 = b2.a.c();
        v vVar = b2.b;
        List<u> list2 = iVar.q;
        i.b(list2, "proto.valueParameterList");
        List<w0> k = vVar.k(list2, iVar, bVar);
        d0 e3 = b2.a.e(o0.k.a.a.E2(iVar, this.b.f));
        p0.a.a.a.u0.b.v b3 = z.b(p0.a.a.a.u0.e.z.b.d.d(i));
        z0 c3 = z.c(p0.a.a.a.u0.e.z.b.c.d(i));
        m mVar = m.f;
        b.C0178b bVar2 = p0.a.a.a.u0.e.z.b.r;
        g.a c4 = c(kVar2, U, k, c2, e3, o0.b.a.a.a.F(bVar2, i, "Flags.IS_SUSPEND.get(flags)"));
        kVar2.f1(U, f, c2, k, e3, b3, c3, mVar);
        kVar2.I = c4;
        i.b(kVar2, "super.initialize(\n      …easeEnvironment\n        }");
        kVar2.q = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.m, i, "Flags.IS_OPERATOR.get(flags)");
        kVar2.r = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.n, i, "Flags.IS_INFIX.get(flags)");
        kVar2.s = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.q, i, "Flags.IS_EXTERNAL_FUNCTION.get(flags)");
        kVar2.t = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.o, i, "Flags.IS_INLINE.get(flags)");
        kVar2.u = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.p, i, "Flags.IS_TAILREC.get(flags)");
        kVar2.z = o0.b.a.a.a.F(bVar2, i, "Flags.IS_SUSPEND.get(flags)");
        kVar2.v = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.s, i, "Flags.IS_EXPECT_FUNCTION.get(flags)");
        l lVar4 = this.b;
        p0.l<a.AbstractC0137a<?>, Object> a3 = lVar4.c.m.a(iVar, kVar2, lVar4.f, lVar4.a);
        if (a3 != null) {
            kVar2.X0(a3.f, a3.g);
        }
        return kVar2;
    }

    public final f0 j(n nVar) {
        int i;
        b bVar;
        h hVar;
        q qVar;
        p0.a.a.a.u0.k.b.g0.j jVar;
        i0 i0Var;
        b.d<x> dVar;
        b.d<p0.a.a.a.u0.e.k> dVar2;
        b.C0178b bVar2;
        b.C0178b bVar3;
        l lVar;
        b.C0178b bVar4;
        g0 g0Var;
        g0 g0Var2;
        h0 h0Var;
        d0 e;
        m0 m0Var = m0.a;
        b bVar5 = b.PROPERTY_GETTER;
        if ((nVar.h & 1) == 1) {
            i = nVar.i;
        } else {
            int i2 = nVar.j;
            i = ((i2 >> 8) << 6) + (i2 & 63);
        }
        k kVar = this.b.e;
        h e2 = e(nVar, i, b.PROPERTY);
        b.d<p0.a.a.a.u0.e.k> dVar3 = p0.a.a.a.u0.e.z.b.d;
        p0.a.a.a.u0.b.v b2 = z.b(dVar3.d(i));
        b.d<x> dVar4 = p0.a.a.a.u0.e.z.b.c;
        z0 c2 = z.c(dVar4.d(i));
        boolean F = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.t, i, "Flags.IS_VAR.get(flags)");
        p0.a.a.a.u0.f.d P0 = o0.k.a.a.P0(this.b.d, nVar.k);
        b.a a2 = z.a(p0.a.a.a.u0.e.z.b.l.d(i));
        boolean F2 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.x, i, "Flags.IS_LATEINIT.get(flags)");
        boolean F3 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.w, i, "Flags.IS_CONST.get(flags)");
        boolean F4 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.z, i, "Flags.IS_EXTERNAL_PROPERTY.get(flags)");
        boolean F5 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.A, i, "Flags.IS_DELEGATED.get(flags)");
        boolean F6 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.B, i, "Flags.IS_EXPECT_PROPERTY.get(flags)");
        l lVar2 = this.b;
        p0.a.a.a.u0.k.b.g0.j jVar2 = new p0.a.a.a.u0.k.b.g0.j(kVar, null, e2, b2, c2, F, P0, a2, F2, F3, F4, F5, F6, nVar, lVar2.d, lVar2.f, lVar2.g, lVar2.i);
        l lVar3 = this.b;
        List<s> list = nVar.n;
        i.b(list, "proto.typeParameterList");
        l b3 = l.b(lVar3, jVar2, list, null, null, null, null, 60);
        boolean F7 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.u, i, "Flags.HAS_GETTER.get(flags)");
        if (!F7 || !o0.k.a.a.k1(nVar)) {
            bVar = bVar5;
            Objects.requireNonNull(h.c);
            hVar = h.a.a;
        } else {
            bVar = bVar5;
            hVar = new p0.a.a.a.u0.k.b.g0.a(this.b.c.b, new w(this, nVar, bVar));
        }
        d0 e3 = b3.a.e(o0.k.a.a.F2(nVar, this.b.f));
        List<r0> c3 = b3.a.c();
        i0 f = f();
        p0.a.a.a.u0.e.z.e eVar = this.b.f;
        if (eVar != null) {
            if (nVar.r()) {
                qVar = nVar.o;
            } else {
                qVar = nVar.s() ? eVar.a(nVar.p) : null;
            }
            if (qVar == null || (e = b3.a.e(qVar)) == null) {
                jVar = jVar2;
                i0Var = null;
            } else {
                jVar = jVar2;
                i0Var = o0.k.a.a.U(jVar, e, hVar);
            }
            jVar.W0(e3, c3, f, i0Var);
            b.C0178b bVar6 = p0.a.a.a.u0.e.z.b.b;
            boolean F8 = o0.b.a.a.a.F(bVar6, i, "Flags.HAS_ANNOTATIONS.get(flags)");
            x d2 = dVar4.d(i);
            p0.a.a.a.u0.e.k d3 = dVar3.d(i);
            if (d2 == null) {
                p0.a.a.a.u0.e.z.b.a(10);
                throw null;
            } else if (d3 != null) {
                int g = bVar6.e(Boolean.valueOf(F8)) | dVar3.e(d3) | dVar4.e(d2);
                b.C0178b bVar7 = p0.a.a.a.u0.e.z.b.F;
                Boolean bool = Boolean.FALSE;
                b.C0178b bVar8 = p0.a.a.a.u0.e.z.b.G;
                b.C0178b bVar9 = p0.a.a.a.u0.e.z.b.H;
                int g2 = g | bVar7.e(bool) | bVar8.e(bool) | bVar9.e(bool);
                if (F7) {
                    int i3 = (nVar.h & 256) == 256 ? nVar.r : g2;
                    boolean F9 = o0.b.a.a.a.F(bVar7, i3, "Flags.IS_NOT_DEFAULT.get(getterFlags)");
                    boolean F10 = o0.b.a.a.a.F(bVar8, i3, "Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags)");
                    boolean F11 = o0.b.a.a.a.F(bVar9, i3, "Flags.IS_INLINE_ACCESSOR.get(getterFlags)");
                    h e4 = e(nVar, i3, bVar);
                    if (F9) {
                        bVar3 = bVar9;
                        bVar2 = bVar8;
                        lVar = b3;
                        bVar4 = bVar7;
                        dVar2 = dVar3;
                        dVar = dVar4;
                        g0Var = new g0(jVar, e4, z.b(dVar3.d(i3)), z.c(dVar4.d(i3)), !F9, F10, F11, jVar.o(), null, m0Var);
                    } else {
                        bVar3 = bVar9;
                        bVar2 = bVar8;
                        dVar2 = dVar3;
                        dVar = dVar4;
                        lVar = b3;
                        bVar4 = bVar7;
                        g0Var = o0.k.a.a.Q(jVar, e4);
                        i.b(g0Var, "DescriptorFactory.create…er(property, annotations)");
                    }
                    g0Var.R0(jVar.i());
                } else {
                    bVar3 = bVar9;
                    bVar2 = bVar8;
                    dVar2 = dVar3;
                    dVar = dVar4;
                    lVar = b3;
                    bVar4 = bVar7;
                    g0Var = null;
                }
                if (o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.v, i, "Flags.HAS_SETTER.get(flags)")) {
                    int i4 = (nVar.h & 512) == 512 ? nVar.s : g2;
                    boolean F12 = o0.b.a.a.a.F(bVar4, i4, "Flags.IS_NOT_DEFAULT.get(setterFlags)");
                    boolean F13 = o0.b.a.a.a.F(bVar2, i4, "Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags)");
                    boolean F14 = o0.b.a.a.a.F(bVar3, i4, "Flags.IS_INLINE_ACCESSOR.get(setterFlags)");
                    b bVar10 = b.PROPERTY_SETTER;
                    h e5 = e(nVar, i4, bVar10);
                    if (F12) {
                        g0Var2 = g0Var;
                        h0 h0Var2 = new h0(jVar, e5, z.b(dVar2.d(i4)), z.c(dVar.d(i4)), !F12, F13, F14, jVar.o(), null, m0Var);
                        h0Var2.V0((w0) f.O(l.b(lVar, h0Var2, l.f, null, null, null, null, 60).b.k(o0.k.a.a.c2(nVar.q), nVar, bVar10)));
                        h0Var = h0Var2;
                    } else {
                        g0Var2 = g0Var;
                        Objects.requireNonNull(h.c);
                        h0Var = o0.k.a.a.R(jVar, e5, h.a.a);
                        i.b(h0Var, "DescriptorFactory.create…ptor */\n                )");
                    }
                } else {
                    g0Var2 = g0Var;
                    h0Var = null;
                }
                if (o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.y, i, "Flags.HAS_CONSTANT.get(flags)")) {
                    jVar.J0(this.b.c.b.c(new c(this, nVar, jVar)));
                }
                r rVar = new r(g(nVar, false), jVar);
                r rVar2 = new r(g(nVar, true), jVar);
                b(jVar, lVar.a);
                jVar.A = g0Var2;
                jVar.B = h0Var;
                jVar.D = rVar;
                jVar.E = rVar2;
                return jVar;
            } else {
                p0.a.a.a.u0.e.z.b.a(11);
                throw null;
            }
        } else {
            i.f("typeTable");
            throw null;
        }
    }

    public final List<w0> k(List<u> list, p pVar, b bVar) {
        p0.a.a.a.u0.k.b.g0.n nVar;
        q qVar;
        k kVar = this.b.e;
        if (kVar != null) {
            p0.a.a.a.u0.b.a aVar = (p0.a.a.a.u0.b.a) kVar;
            k c2 = aVar.c();
            i.b(c2, "callableDescriptor.containingDeclaration");
            y a2 = a(c2);
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(list, 10));
            int i = 0;
            for (T t : list) {
                int i2 = i + 1;
                if (i >= 0) {
                    T t2 = t;
                    int i3 = (t2.h & 1) == 1 ? t2.i : 0;
                    if (a2 == null || !o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.b, i3, "Flags.HAS_ANNOTATIONS.get(flags)")) {
                        Objects.requireNonNull(h.c);
                        nVar = h.a.a;
                    } else {
                        nVar = new p0.a.a.a.u0.k.b.g0.n(this.b.c.b, new d(i, t2, this, a2, pVar, bVar, aVar));
                    }
                    p0.a.a.a.u0.f.d P0 = o0.k.a.a.P0(this.b.d, t2.j);
                    l lVar = this.b;
                    d0 e = lVar.a.e(o0.k.a.a.d3(t2, lVar.f));
                    boolean F = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.C, i3, "Flags.DECLARES_DEFAULT_VALUE.get(flags)");
                    boolean F2 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.D, i3, "Flags.IS_CROSSINLINE.get(flags)");
                    boolean F3 = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.E, i3, "Flags.IS_NOINLINE.get(flags)");
                    p0.a.a.a.u0.e.z.e eVar = this.b.f;
                    if (eVar != null) {
                        if (t2.s()) {
                            qVar = t2.m;
                        } else {
                            qVar = (t2.h & 32) == 32 ? eVar.a(t2.n) : null;
                        }
                        d0 e2 = qVar != null ? this.b.a.e(qVar) : null;
                        m0 m0Var = m0.a;
                        i.b(m0Var, "SourceElement.NO_SOURCE");
                        arrayList.add(new o0(aVar, null, i, nVar, P0, e, F, F2, F3, e2, m0Var));
                        arrayList = arrayList;
                        i = i2;
                    } else {
                        i.f("typeTable");
                        throw null;
                    }
                } else {
                    f.T();
                    throw null;
                }
            }
            return f.V(arrayList);
        }
        throw new p0.q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
    }

    public final boolean l(p0.a.a.a.u0.k.b.g0.g gVar) {
        boolean z;
        boolean z2;
        if (!this.b.c.d.c()) {
            return false;
        }
        List<p0.a.a.a.u0.e.z.f> T0 = gVar.T0();
        if (!(T0 instanceof Collection) || !T0.isEmpty()) {
            Iterator<T> it = T0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                if (!i.a(next.a, new f.a(1, 3, 0, 4)) || next.b != v.d.LANGUAGE_VERSION) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (z) {
            return true;
        }
        return false;
    }
}
