package n0.a.a.a.u0.i;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.b0;
import n0.a.a.a.u0.b.c1.u;
import n0.a.a.a.u0.b.e0;
import n0.a.a.a.u0.b.f;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.g0;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.h0;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.n;
import n0.a.a.a.u0.b.p;
import n0.a.a.a.u0.b.q0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.x;
import n0.a.a.a.u0.b.x0;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.i.c;
import n0.a.a.a.u0.j.s.s;
import n0.a.a.a.u0.k.b.g0.l;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.f1;
import n0.a.a.a.u0.m.h1;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.y0;
import n0.g;
import n0.j;
import n0.q;
import n0.t;
import n0.z.c.i;

public final class d extends c implements j {
    public final g c = m0.k.a.a.Y1(new c(this));
    public final g d = m0.k.a.a.Y1(new C0171d(this));
    public final k e;

    public final class a implements m<t, StringBuilder> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.e, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t a(n0.a.a.a.u0.b.e eVar, StringBuilder sb) {
            n0.a.a.a.u0.b.d w02;
            String str;
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                d dVar = d.this;
                Objects.requireNonNull(dVar);
                boolean z = eVar.o() == f.ENUM_ENTRY;
                if (!dVar.K()) {
                    dVar.S(sb2, eVar, null);
                    if (!z) {
                        z0 h = eVar.h();
                        i.b(h, "klass.visibility");
                        dVar.w0(h, sb2);
                    }
                    if (!(eVar.o() == f.INTERFACE && eVar.m() == v.ABSTRACT)) {
                        f o = eVar.o();
                        i.b(o, "klass.kind");
                        if (!o.f() || eVar.m() != v.FINAL) {
                            v m = eVar.m();
                            i.b(m, "klass.modality");
                            dVar.c0(m, sb2, dVar.Q(eVar));
                        }
                    }
                    dVar.a0(eVar, sb2);
                    dVar.e0(sb2, dVar.H().contains(i.INNER) && eVar.k0(), "inner");
                    dVar.e0(sb2, dVar.H().contains(i.DATA) && eVar.S0(), "data");
                    dVar.e0(sb2, dVar.H().contains(i.INLINE) && eVar.u(), "inline");
                    if (eVar instanceof q0) {
                        str = "typealias";
                    } else if (eVar.L()) {
                        str = "companion object";
                    } else {
                        int ordinal = eVar.o().ordinal();
                        if (ordinal == 0) {
                            str = "class";
                        } else if (ordinal == 1) {
                            str = "interface";
                        } else if (ordinal == 2) {
                            str = "enum class";
                        } else if (ordinal == 3) {
                            str = "enum entry";
                        } else if (ordinal == 4) {
                            str = "annotation class";
                        } else if (ordinal == 5) {
                            str = "object";
                        } else {
                            throw new j();
                        }
                    }
                    sb2.append(dVar.Y(str));
                }
                if (!n0.a.a.a.u0.j.g.p(eVar)) {
                    if (!dVar.K()) {
                        dVar.n0(sb2);
                    }
                    dVar.f0(eVar, sb2, true);
                } else {
                    k kVar = dVar.e;
                    if (((Boolean) kVar.F.b(kVar, k.W[30])).booleanValue()) {
                        if (dVar.K()) {
                            sb2.append("companion object");
                        }
                        dVar.n0(sb2);
                        k c = eVar.c();
                        if (c != null) {
                            sb2.append("of ");
                            n0.a.a.a.u0.f.d d = c.d();
                            i.b(d, "containingDeclaration.name");
                            sb2.append(dVar.v(d, false));
                        }
                    }
                    if (dVar.N() || (!i.a(eVar.d(), n0.a.a.a.u0.f.f.b))) {
                        if (!dVar.K()) {
                            dVar.n0(sb2);
                        }
                        n0.a.a.a.u0.f.d d2 = eVar.d();
                        i.b(d2, "descriptor.name");
                        sb2.append(dVar.v(d2, true));
                    }
                }
                if (!z) {
                    List<r0> z2 = eVar.z();
                    i.b(z2, "klass.declaredTypeParameters");
                    dVar.s0(z2, sb2, false);
                    dVar.U(eVar, sb2);
                    f o2 = eVar.o();
                    i.b(o2, "klass.kind");
                    if (!o2.f()) {
                        k kVar2 = dVar.e;
                        if (((Boolean) kVar2.i.b(kVar2, k.W[7])).booleanValue() && (w02 = eVar.w0()) != null) {
                            sb2.append(" ");
                            dVar.S(sb2, w02, null);
                            z0 h2 = w02.h();
                            i.b(h2, "primaryConstructor.visibility");
                            dVar.w0(h2, sb2);
                            sb2.append(dVar.Y("constructor"));
                            List<w0> j = w02.j();
                            i.b(j, "primaryConstructor.valueParameters");
                            dVar.v0(j, w02.Y(), sb2);
                        }
                    }
                    k kVar3 = dVar.e;
                    if (!((Boolean) kVar3.w.b(kVar3, k.W[21])).booleanValue() && !n0.a.a.a.u0.a.g.G(eVar.p())) {
                        v0 l = eVar.l();
                        i.b(l, "klass.typeConstructor");
                        Collection<d0> e = l.e();
                        i.b(e, "klass.typeConstructor.supertypes");
                        if (!e.isEmpty() && (e.size() != 1 || !n0.a.a.a.u0.a.g.z(e.iterator().next()))) {
                            dVar.n0(sb2);
                            sb2.append(": ");
                            n0.v.f.v(e, sb2, ", ", null, null, 0, null, new h(dVar), 60);
                        }
                    }
                    dVar.x0(z2, sb2);
                }
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.g0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t b(g0 g0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                o(g0Var, sb2, "getter");
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.s, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public /* bridge */ /* synthetic */ t c(s sVar, StringBuilder sb) {
            n(sVar, sb);
            return t.a;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.b0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t d(b0 b0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                d dVar = d.this;
                Objects.requireNonNull(dVar);
                u uVar = (u) b0Var;
                dVar.j0(uVar.k, "package", sb2);
                if (dVar.m()) {
                    sb2.append(" in context of ");
                    dVar.f0(uVar.j, sb2, false);
                }
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.j, java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x003a, code lost:
            if (r2.m() != n0.a.a.a.u0.b.v.SEALED) goto L_0x003c;
         */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0077  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0094  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00f4  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x0117  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x0140  */
        @Override // n0.a.a.a.u0.b.m
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public n0.t e(n0.a.a.a.u0.b.j r21, java.lang.StringBuilder r22) {
            /*
            // Method dump skipped, instructions count: 341
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.i.d.a.e(n0.a.a.a.u0.b.j, java.lang.Object):java.lang.Object");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.h0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t f(h0 h0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                o(h0Var, sb2, "setter");
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.w, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t g(w wVar, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (wVar == null) {
                i.f("descriptor");
                throw null;
            } else if (sb2 != null) {
                d.this.f0(wVar, sb2, true);
                return t.a;
            } else {
                i.f("builder");
                throw null;
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.w0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t h(w0 w0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                d.this.u0(w0Var, true, sb2, true);
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.f0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t i(f0 f0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                d.z(d.this, f0Var, sb2);
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.q0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t j(q0 q0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                d dVar = d.this;
                dVar.S(sb2, q0Var, null);
                n0.a.a.a.u0.b.c1.f fVar = (n0.a.a.a.u0.b.c1.f) q0Var;
                z0 z0Var = fVar.l;
                i.b(z0Var, "typeAlias.visibility");
                dVar.w0(z0Var, sb2);
                dVar.a0(q0Var, sb2);
                sb2.append(dVar.Y("typealias"));
                sb2.append(" ");
                dVar.f0(q0Var, sb2, true);
                List<r0> z = fVar.z();
                i.b(z, "typeAlias.declaredTypeParameters");
                dVar.s0(z, sb2, false);
                dVar.U(q0Var, sb2);
                sb2.append(" = ");
                sb2.append(dVar.w(((l) q0Var).J()));
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.i0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t k(i0 i0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                sb2.append(((n0.a.a.a.u0.b.c1.m) i0Var).d());
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.r0, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t l(r0 r0Var, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                d.this.q0(r0Var, sb2, true);
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [n0.a.a.a.u0.b.y, java.lang.Object] */
        @Override // n0.a.a.a.u0.b.m
        public t m(y yVar, StringBuilder sb) {
            StringBuilder sb2 = sb;
            if (sb2 != null) {
                d dVar = d.this;
                Objects.requireNonNull(dVar);
                n0.a.a.a.u0.b.c1.d0 d0Var = (n0.a.a.a.u0.b.c1.d0) yVar;
                dVar.j0(d0Var.j, "package-fragment", sb2);
                if (dVar.m()) {
                    sb2.append(" in ");
                    dVar.f0(d0Var.c(), sb2, false);
                }
                return t.a;
            }
            i.f("builder");
            throw null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:30:0x0082  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void n(n0.a.a.a.u0.b.s r10, java.lang.StringBuilder r11) {
            /*
            // Method dump skipped, instructions count: 398
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.i.d.a.n(n0.a.a.a.u0.b.s, java.lang.StringBuilder):void");
        }

        public final void o(e0 e0Var, StringBuilder sb, String str) {
            k kVar = d.this.e;
            int ordinal = ((q) kVar.G.b(kVar, k.W[31])).ordinal();
            if (ordinal == 0) {
                d.this.a0(e0Var, sb);
                sb.append(str + " for ");
                d dVar = d.this;
                f0 y02 = e0Var.y0();
                i.b(y02, "descriptor.correspondingProperty");
                d.z(dVar, y02, sb);
            } else if (ordinal == 1) {
                n(e0Var, sb);
            }
        }
    }

    public static final class b extends n0.z.c.j implements n0.z.b.l<y0, CharSequence> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(1);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public CharSequence i(y0 y0Var) {
            y0 y0Var2 = y0Var;
            if (y0Var2 == null) {
                i.f("it");
                throw null;
            } else if (y0Var2.d()) {
                return "*";
            } else {
                d dVar = this.g;
                d0 b = y0Var2.b();
                i.b(b, "it.type");
                String w = dVar.w(b);
                if (y0Var2.c() == j1.INVARIANT) {
                    return w;
                }
                return y0Var2.c() + ' ' + w;
            }
        }
    }

    public static final class c extends n0.z.c.j implements n0.z.b.a<d> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public d invoke() {
            return (d) this.g.y(e.g);
        }
    }

    /* renamed from: n0.a.a.a.u0.i.d$d  reason: collision with other inner class name */
    public static final class C0171d extends n0.z.c.j implements n0.z.b.a<c> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0171d(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public c invoke() {
            return this.g.y(f.g);
        }
    }

    public static final class e extends n0.z.c.j implements n0.z.b.l<n0.a.a.a.u0.j.s.g<?>, String> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(1);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public String i(n0.a.a.a.u0.j.s.g<?> gVar) {
            n0.a.a.a.u0.j.s.g<?> gVar2 = gVar;
            if (gVar2 != null) {
                return this.g.V(gVar2);
            }
            i.f("it");
            throw null;
        }
    }

    public d(k kVar) {
        this.e = kVar;
    }

    public static /* synthetic */ void T(d dVar, StringBuilder sb, n0.a.a.a.u0.b.a1.a aVar, n0.a.a.a.u0.b.a1.e eVar, int i) {
        int i2 = i & 2;
        dVar.S(sb, aVar, null);
    }

    public static final void z(d dVar, f0 f0Var, StringBuilder sb) {
        if (!dVar.K()) {
            if (!dVar.J()) {
                if (dVar.H().contains(i.ANNOTATIONS)) {
                    dVar.S(sb, f0Var, null);
                    p a0 = f0Var.a0();
                    if (a0 != null) {
                        i.b(a0, "it");
                        dVar.S(sb, a0, n0.a.a.a.u0.b.a1.e.FIELD);
                    }
                    p T = f0Var.T();
                    if (T != null) {
                        i.b(T, "it");
                        dVar.S(sb, T, n0.a.a.a.u0.b.a1.e.PROPERTY_DELEGATE_FIELD);
                    }
                    k kVar = dVar.e;
                    if (((q) kVar.G.b(kVar, k.W[31])) == q.NONE) {
                        g0 q = f0Var.q();
                        if (q != null) {
                            i.b(q, "it");
                            dVar.S(sb, q, n0.a.a.a.u0.b.a1.e.PROPERTY_GETTER);
                        }
                        h0 L0 = f0Var.L0();
                        if (L0 != null) {
                            i.b(L0, "it");
                            dVar.S(sb, L0, n0.a.a.a.u0.b.a1.e.PROPERTY_SETTER);
                            i.b(L0, "setter");
                            List<w0> j = L0.j();
                            i.b(j, "setter.valueParameters");
                            w0 w0Var = (w0) n0.v.f.O(j);
                            i.b(w0Var, "it");
                            dVar.S(sb, w0Var, n0.a.a.a.u0.b.a1.e.SETTER_PARAMETER);
                        }
                    }
                }
                z0 h = f0Var.h();
                i.b(h, "property.visibility");
                dVar.w0(h, sb);
                dVar.e0(sb, dVar.H().contains(i.CONST) && f0Var.M(), "const");
                dVar.a0(f0Var, sb);
                dVar.d0(f0Var, sb);
                dVar.i0(f0Var, sb);
                dVar.e0(sb, dVar.H().contains(i.LATEINIT) && f0Var.e0(), "lateinit");
                dVar.Z(f0Var, sb);
            }
            dVar.t0(f0Var, sb, false);
            List<r0> A = f0Var.A();
            i.b(A, "property.typeParameters");
            dVar.s0(A, sb, true);
            dVar.l0(f0Var, sb);
        }
        dVar.f0(f0Var, sb, true);
        sb.append(": ");
        d0 b2 = f0Var.b();
        i.b(b2, "property.type");
        sb.append(dVar.w(b2));
        dVar.m0(f0Var, sb);
        dVar.X(f0Var, sb);
        List<r0> A2 = f0Var.A();
        i.b(A2, "property.typeParameters");
        dVar.x0(A2, sb);
    }

    public final void A(StringBuilder sb, List<? extends y0> list) {
        n0.v.f.v(list, sb, ", ", null, null, 0, null, new b(this), 60);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002c, code lost:
        if (n0.z.c.i.a(r5 + '?', r6) == false) goto L_0x002e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean B(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "?"
            java.lang.String r1 = ""
            r2 = 0
            r3 = 4
            java.lang.String r1 = n0.d0.g.w(r6, r0, r1, r2, r3)
            boolean r1 = n0.z.c.i.a(r5, r1)
            if (r1 != 0) goto L_0x004a
            r1 = 2
            boolean r0 = n0.d0.g.d(r6, r0, r2, r1)
            if (r0 == 0) goto L_0x002e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r1 = 63
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            boolean r0 = n0.z.c.i.a(r0, r6)
            if (r0 != 0) goto L_0x004a
        L_0x002e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 40
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = ")?"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            boolean r5 = n0.z.c.i.a(r5, r6)
            if (r5 == 0) goto L_0x004b
        L_0x004a:
            r2 = 1
        L_0x004b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.i.d.B(java.lang.String, java.lang.String):boolean");
    }

    public final String C(String str) {
        return L().f(str);
    }

    public boolean D() {
        k kVar = this.e;
        return ((Boolean) kVar.N.b(kVar, k.W[38])).booleanValue();
    }

    public boolean E() {
        k kVar = this.e;
        return ((Boolean) kVar.U.b(kVar, k.W[46])).booleanValue();
    }

    public b F() {
        k kVar = this.e;
        return (b) kVar.b.b(kVar, k.W[0]);
    }

    public boolean G() {
        k kVar = this.e;
        return ((Boolean) kVar.R.b(kVar, k.W[42])).booleanValue();
    }

    public Set<i> H() {
        k kVar = this.e;
        return (Set) kVar.e.b(kVar, k.W[3]);
    }

    public boolean I() {
        k kVar = this.e;
        return ((Boolean) kVar.z.b(kVar, k.W[24])).booleanValue();
    }

    public boolean J() {
        k kVar = this.e;
        return ((Boolean) kVar.g.b(kVar, k.W[5])).booleanValue();
    }

    public boolean K() {
        k kVar = this.e;
        return ((Boolean) kVar.f.b(kVar, k.W[4])).booleanValue();
    }

    public r L() {
        k kVar = this.e;
        return (r) kVar.C.b(kVar, k.W[27]);
    }

    public c.l M() {
        k kVar = this.e;
        return (c.l) kVar.B.b(kVar, k.W[26]);
    }

    public boolean N() {
        k kVar = this.e;
        return ((Boolean) kVar.j.b(kVar, k.W[8])).booleanValue();
    }

    public boolean O() {
        k kVar = this.e;
        return ((Boolean) kVar.v.b(kVar, k.W[20])).booleanValue();
    }

    public final String P() {
        return L().f(">");
    }

    public final v Q(n0.a.a.a.u0.b.u uVar) {
        v vVar = v.OPEN;
        v vVar2 = v.ABSTRACT;
        f fVar = f.INTERFACE;
        v vVar3 = v.FINAL;
        if (uVar instanceof n0.a.a.a.u0.b.e) {
            return ((n0.a.a.a.u0.b.e) uVar).o() == fVar ? vVar2 : vVar3;
        }
        k c2 = uVar.c();
        if (!(c2 instanceof n0.a.a.a.u0.b.e)) {
            c2 = null;
        }
        n0.a.a.a.u0.b.e eVar = (n0.a.a.a.u0.b.e) c2;
        if (eVar == null || !(uVar instanceof n0.a.a.a.u0.b.b)) {
            return vVar3;
        }
        n0.a.a.a.u0.b.b bVar = (n0.a.a.a.u0.b.b) uVar;
        Collection<? extends n0.a.a.a.u0.b.b> g = bVar.g();
        i.b(g, "this.overriddenDescriptors");
        return (!(g.isEmpty() ^ true) || eVar.m() == vVar3) ? (eVar.o() != fVar || !(i.a(bVar.h(), n0.a.a.a.u0.b.y0.a) ^ true)) ? vVar3 : bVar.m() == vVar2 ? vVar2 : vVar : vVar;
    }

    public final String R() {
        return L().f("<");
    }

    public final void S(StringBuilder sb, n0.a.a.a.u0.b.a1.a aVar, n0.a.a.a.u0.b.a1.e eVar) {
        Set<n0.a.a.a.u0.f.b> set;
        if (H().contains(i.ANNOTATIONS)) {
            if (aVar instanceof d0) {
                set = l();
            } else {
                k kVar = this.e;
                set = (Set) kVar.J.b(kVar, k.W[34]);
            }
            k kVar2 = this.e;
            n0.z.b.l lVar = (n0.z.b.l) kVar2.L.b(kVar2, k.W[36]);
            for (n0.a.a.a.u0.b.a1.c cVar : aVar.r()) {
                if (!n0.v.f.e(set, cVar.f()) && (lVar == null || ((Boolean) lVar.i(cVar)).booleanValue())) {
                    sb.append(r(cVar, eVar));
                    k kVar3 = this.e;
                    if (((Boolean) kVar3.I.b(kVar3, k.W[33])).booleanValue()) {
                        sb.append(n0.d0.l.a);
                        i.b(sb, "append(SystemProperties.LINE_SEPARATOR)");
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }

    public final void U(n0.a.a.a.u0.b.i iVar, StringBuilder sb) {
        List<r0> z = iVar.z();
        i.b(z, "classifier.declaredTypeParameters");
        v0 l = iVar.l();
        i.b(l, "classifier.typeConstructor");
        List<r0> f = l.f();
        i.b(f, "classifier.typeConstructor.parameters");
        if (N() && iVar.k0() && f.size() > z.size()) {
            sb.append(" /*captured type parameters: ");
            r0(sb, f.subList(z.size(), f.size()));
            sb.append("*/");
        }
    }

    public final String V(n0.a.a.a.u0.j.s.g<?> gVar) {
        if (gVar instanceof n0.a.a.a.u0.j.s.b) {
            return n0.v.f.x(((n0.a.a.a.u0.j.s.b) gVar).a, ", ", "{", "}", 0, null, new e(this), 24);
        }
        if (gVar instanceof n0.a.a.a.u0.j.s.a) {
            return n0.d0.g.u(c.s(this, ((n0.a.a.a.u0.j.s.a) gVar).a, null, 2, null), "@");
        }
        if (!(gVar instanceof n0.a.a.a.u0.j.s.s)) {
            return gVar.toString();
        }
        T t = ((n0.a.a.a.u0.j.s.s) gVar).a;
        if (t instanceof s.a.C0172a) {
            return t.a + "::class";
        } else if (t instanceof s.a.b) {
            T t2 = t;
            String b2 = t2.a.a.b().b();
            i.b(b2, "classValue.classId.asSingleFqName().asString()");
            for (int i = 0; i < t2.a.b; i++) {
                b2 = "kotlin.Array<" + b2 + '>';
            }
            return m0.b.a.a.a.h(b2, "::class");
        } else {
            throw new j();
        }
    }

    public final void W(StringBuilder sb, d0 d0Var) {
        String str;
        n0.a.a.a.u0.b.i iVar = null;
        S(sb, d0Var, null);
        if (m0.k.a.a.A1(d0Var)) {
            if (d0Var instanceof h1) {
                k kVar = this.e;
                if (((Boolean) kVar.T.b(kVar, k.W[45])).booleanValue()) {
                    str = ((h1) d0Var).l;
                    sb.append(str);
                    sb.append(o0(d0Var.V0()));
                }
            }
            if (d0Var instanceof n0.a.a.a.u0.m.v) {
                k kVar2 = this.e;
                if (!((Boolean) kVar2.V.b(kVar2, k.W[47])).booleanValue()) {
                    str = ((n0.a.a.a.u0.m.v) d0Var).f1();
                    sb.append(str);
                    sb.append(o0(d0Var.V0()));
                }
            }
            str = d0Var.W0().toString();
            sb.append(str);
            sb.append(o0(d0Var.V0()));
        } else {
            v0 W0 = d0Var.W0();
            h d2 = d0Var.W0().d();
            if (d2 instanceof n0.a.a.a.u0.b.i) {
                iVar = d2;
            }
            n0.a.a.a.u0.b.d0 t = m0.k.a.a.t(d0Var, iVar, 0);
            if (t == null) {
                sb.append(p0(W0));
                sb.append(o0(d0Var.V0()));
            } else {
                k0(sb, t);
            }
        }
        if (d0Var.X0()) {
            sb.append("?");
        }
        if (((i1) d0Var) instanceof n0.a.a.a.u0.m.p) {
            sb.append("!!");
        }
    }

    public final void X(x0 x0Var, StringBuilder sb) {
        n0.a.a.a.u0.j.s.g<?> G0;
        k kVar = this.e;
        if (((Boolean) kVar.u.b(kVar, k.W[19])).booleanValue() && (G0 = x0Var.G0()) != null) {
            sb.append(" = ");
            i.b(G0, "constant");
            sb.append(C(V(G0)));
        }
    }

    public final String Y(String str) {
        int ordinal = L().ordinal();
        if (ordinal == 0) {
            return str;
        }
        if (ordinal == 1) {
            return E() ? str : m0.b.a.a.a.i("<b>", str, "</b>");
        }
        throw new j();
    }

    public final void Z(n0.a.a.a.u0.b.b bVar, StringBuilder sb) {
        if (H().contains(i.MEMBER_KIND) && N() && bVar.o() != b.a.DECLARATION) {
            sb.append("/*");
            String name = bVar.o().name();
            if (name != null) {
                String lowerCase = name.toLowerCase();
                i.b(lowerCase, "(this as java.lang.String).toLowerCase()");
                sb.append(lowerCase);
                sb.append("*/ ");
                return;
            }
            throw new q("null cannot be cast to non-null type java.lang.String");
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void a(boolean z) {
        k kVar = this.e;
        kVar.h.a(kVar, k.W[6], Boolean.valueOf(z));
    }

    public final void a0(n0.a.a.a.u0.b.u uVar, StringBuilder sb) {
        e0(sb, uVar.H(), "external");
        boolean z = false;
        e0(sb, H().contains(i.EXPECT) && uVar.j0(), "expect");
        if (H().contains(i.ACTUAL) && uVar.I0()) {
            z = true;
        }
        e0(sb, z, "actual");
    }

    @Override // n0.a.a.a.u0.i.j
    public void b(boolean z) {
        k kVar = this.e;
        kVar.F.a(kVar, k.W[30], Boolean.valueOf(z));
    }

    public String b0(String str) {
        int ordinal = L().ordinal();
        if (ordinal == 0) {
            return str;
        }
        if (ordinal == 1) {
            return m0.b.a.a.a.i("<i>", str, "</i>");
        }
        throw new j();
    }

    @Override // n0.a.a.a.u0.i.j
    public void c(boolean z) {
        k kVar = this.e;
        kVar.E.a(kVar, k.W[29], Boolean.valueOf(z));
    }

    public final void c0(v vVar, StringBuilder sb, v vVar2) {
        k kVar = this.e;
        if (((Boolean) kVar.p.b(kVar, k.W[14])).booleanValue() || vVar != vVar2) {
            boolean contains = H().contains(i.MODALITY);
            String name = vVar.name();
            if (name != null) {
                String lowerCase = name.toLowerCase();
                i.b(lowerCase, "(this as java.lang.String).toLowerCase()");
                e0(sb, contains, lowerCase);
                return;
            }
            throw new q("null cannot be cast to non-null type java.lang.String");
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void d(r rVar) {
        this.e.d(rVar);
    }

    public final void d0(n0.a.a.a.u0.b.b bVar, StringBuilder sb) {
        if (!n0.a.a.a.u0.j.g.y(bVar) || bVar.m() != v.FINAL) {
            k kVar = this.e;
            if (((o) kVar.A.b(kVar, k.W[25])) != o.f || bVar.m() != v.OPEN || !(!bVar.g().isEmpty())) {
                v m = bVar.m();
                i.b(m, "callable.modality");
                c0(m, sb, Q(bVar));
            }
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void e(Set<n0.a.a.a.u0.f.b> set) {
        this.e.e(set);
    }

    public final void e0(StringBuilder sb, boolean z, String str) {
        if (z) {
            sb.append(Y(str));
            sb.append(" ");
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void f(boolean z) {
        k kVar = this.e;
        kVar.f.a(kVar, k.W[4], Boolean.valueOf(z));
    }

    public final void f0(k kVar, StringBuilder sb, boolean z) {
        n0.a.a.a.u0.f.d d2 = kVar.d();
        i.b(d2, "descriptor.name");
        sb.append(v(d2, z));
    }

    @Override // n0.a.a.a.u0.i.j
    public void g(Set<? extends i> set) {
        if (set != null) {
            this.e.g(set);
        } else {
            i.f("<set-?>");
            throw null;
        }
    }

    public final void g0(StringBuilder sb, d0 d0Var) {
        i1 Z0 = d0Var.Z0();
        if (!(Z0 instanceof n0.a.a.a.u0.m.a)) {
            Z0 = null;
        }
        n0.a.a.a.u0.m.a aVar = (n0.a.a.a.u0.m.a) Z0;
        if (aVar != null) {
            k kVar = this.e;
            n0.a0.b bVar = kVar.Q;
            n0.a.j<?>[] jVarArr = k.W;
            if (((Boolean) bVar.b(kVar, jVarArr[41])).booleanValue()) {
                h0(sb, aVar.g);
                return;
            }
            h0(sb, aVar.h);
            k kVar2 = this.e;
            if (((Boolean) kVar2.P.b(kVar2, jVarArr[40])).booleanValue()) {
                r L = L();
                r rVar = r.g;
                if (L == rVar) {
                    sb.append("<font color=\"808080\"><i>");
                }
                sb.append(" /* = ");
                h0(sb, aVar.g);
                sb.append(" */");
                if (L() == rVar) {
                    sb.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        h0(sb, d0Var);
    }

    @Override // n0.a.a.a.u0.i.j
    public void h(p pVar) {
        this.e.h(pVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:84:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0146  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h0(java.lang.StringBuilder r14, n0.a.a.a.u0.m.d0 r15) {
        /*
        // Method dump skipped, instructions count: 506
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.i.d.h0(java.lang.StringBuilder, n0.a.a.a.u0.m.d0):void");
    }

    @Override // n0.a.a.a.u0.i.j
    public void i(a aVar) {
        this.e.i(aVar);
    }

    public final void i0(n0.a.a.a.u0.b.b bVar, StringBuilder sb) {
        if (H().contains(i.OVERRIDE) && (!bVar.g().isEmpty())) {
            k kVar = this.e;
            if (((o) kVar.A.b(kVar, k.W[25])) != o.g) {
                e0(sb, true, "override");
                if (N()) {
                    sb.append("/*");
                    sb.append(bVar.g().size());
                    sb.append("*/ ");
                }
            }
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void j(boolean z) {
        this.e.j(z);
    }

    public final void j0(n0.a.a.a.u0.f.b bVar, String str, StringBuilder sb) {
        sb.append(Y(str));
        n0.a.a.a.u0.f.c i = bVar.i();
        i.b(i, "fqName.toUnsafe()");
        String u = u(i);
        if (u.length() > 0) {
            sb.append(" ");
            sb.append(u);
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public boolean k() {
        k kVar = this.e;
        return ((Boolean) kVar.m.b(kVar, k.W[11])).booleanValue();
    }

    public final void k0(StringBuilder sb, n0.a.a.a.u0.b.d0 d0Var) {
        String str;
        n0.a.a.a.u0.b.d0 d0Var2 = d0Var.c;
        if (d0Var2 != null) {
            k0(sb, d0Var2);
            sb.append('.');
            n0.a.a.a.u0.f.d d2 = d0Var.a.d();
            i.b(d2, "possiblyInnerType.classifierDescriptor.name");
            str = v(d2, false);
        } else {
            v0 l = d0Var.a.l();
            i.b(l, "possiblyInnerType.classi…escriptor.typeConstructor");
            str = p0(l);
        }
        sb.append(str);
        sb.append(o0(d0Var.b));
    }

    @Override // n0.a.a.a.u0.i.j
    public Set<n0.a.a.a.u0.f.b> l() {
        return this.e.l();
    }

    public final void l0(n0.a.a.a.u0.b.a aVar, StringBuilder sb) {
        i0 S = aVar.S();
        if (S != null) {
            S(sb, S, n0.a.a.a.u0.b.a1.e.RECEIVER);
            d0 b2 = S.b();
            i.b(b2, "receiver.type");
            String w = w(b2);
            if (z0(b2) && !f1.g(b2)) {
                w = '(' + w + ')';
            }
            sb.append(w);
            sb.append(".");
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public boolean m() {
        return this.e.m();
    }

    public final void m0(n0.a.a.a.u0.b.a aVar, StringBuilder sb) {
        i0 S;
        k kVar = this.e;
        if (((Boolean) kVar.E.b(kVar, k.W[29])).booleanValue() && (S = aVar.S()) != null) {
            sb.append(" on ");
            d0 b2 = S.b();
            i.b(b2, "receiver.type");
            sb.append(w(b2));
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void n(b bVar) {
        this.e.n(bVar);
    }

    public final void n0(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void o(boolean z) {
        k kVar = this.e;
        kVar.v.a(kVar, k.W[20], Boolean.valueOf(z));
    }

    public String o0(List<? extends y0> list) {
        if (list == null) {
            i.f("typeArguments");
            throw null;
        } else if (list.isEmpty()) {
            return BuildConfig.FLAVOR;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(R());
            A(sb, list);
            sb.append(P());
            String sb2 = sb.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
    }

    @Override // n0.a.a.a.u0.i.j
    public void p(boolean z) {
        this.e.p(z);
    }

    public String p0(v0 v0Var) {
        if (v0Var != null) {
            h d2 = v0Var.d();
            if (!(d2 instanceof r0) && !(d2 instanceof n0.a.a.a.u0.b.e) && !(d2 instanceof q0)) {
                if (d2 == null) {
                    return v0Var.toString();
                }
                StringBuilder s = m0.b.a.a.a.s("Unexpected classifier: ");
                s.append(d2.getClass());
                throw new IllegalStateException(s.toString().toString());
            } else if (d2 != null) {
                return n0.a.a.a.u0.m.w.j(d2) ? d2.l().toString() : F().a(d2, this);
            } else {
                i.f("klass");
                throw null;
            }
        } else {
            i.f("typeConstructor");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.i.c
    public String q(k kVar) {
        if (kVar != null) {
            StringBuilder sb = new StringBuilder();
            kVar.i0(new a(), sb);
            k kVar2 = this.e;
            n0.a0.b bVar = kVar2.c;
            n0.a.j<?>[] jVarArr = k.W;
            if (((Boolean) bVar.b(kVar2, jVarArr[1])).booleanValue() && !(kVar instanceof y) && !(kVar instanceof b0)) {
                if (kVar instanceof w) {
                    sb.append(" is a module");
                } else {
                    k c2 = kVar.c();
                    if (c2 != null && !(c2 instanceof w)) {
                        sb.append(" ");
                        sb.append(b0("defined in"));
                        sb.append(" ");
                        n0.a.a.a.u0.f.c g = n0.a.a.a.u0.j.g.g(c2);
                        i.b(g, "DescriptorUtils.getFqName(containingDeclaration)");
                        sb.append(g.e() ? "root package" : u(g));
                        k kVar3 = this.e;
                        if (((Boolean) kVar3.d.b(kVar3, jVarArr[2])).booleanValue() && (c2 instanceof y) && (kVar instanceof n)) {
                            m0 v = ((n) kVar).v();
                            i.b(v, "descriptor.source");
                            i.b(v.a(), "descriptor.source.containingFile");
                        }
                    }
                }
            }
            String sb2 = sb.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        i.f("declarationDescriptor");
        throw null;
    }

    public final void q0(r0 r0Var, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(R());
        }
        if (N()) {
            sb.append("/*");
            sb.append(r0Var.s());
            sb.append("*/ ");
        }
        e0(sb, r0Var.W(), "reified");
        String str = r0Var.l0().f;
        boolean z2 = true;
        e0(sb, str.length() > 0, str);
        S(sb, r0Var, null);
        f0(r0Var, sb, z);
        int size = r0Var.getUpperBounds().size();
        if ((size > 1 && !z) || size == 1) {
            d0 next = r0Var.getUpperBounds().iterator().next();
            if (next == null) {
                n0.a.a.a.u0.a.g.a(132);
                throw null;
            } else if (!n0.a.a.a.u0.a.g.H(next)) {
                sb.append(" : ");
                i.b(next, "upperBound");
                sb.append(w(next));
            }
        } else if (z) {
            for (d0 d0Var : r0Var.getUpperBounds()) {
                if (d0Var == null) {
                    n0.a.a.a.u0.a.g.a(132);
                    throw null;
                } else if (!n0.a.a.a.u0.a.g.H(d0Var)) {
                    if (z2) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    i.b(d0Var, "upperBound");
                    sb.append(w(d0Var));
                    z2 = false;
                }
            }
        }
        if (z) {
            sb.append(P());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v31, resolved type: java.util.ArrayList */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // n0.a.a.a.u0.i.c
    public String r(n0.a.a.a.u0.b.a1.c cVar, n0.a.a.a.u0.b.a1.e eVar) {
        List c2;
        n0.a.a.a.u0.b.d w02;
        List<w0> j;
        n0.v.l lVar = null;
        if (cVar != null) {
            StringBuilder q = m0.b.a.a.a.q('@');
            if (eVar != null) {
                q.append(eVar.f + ":");
            }
            d0 b2 = cVar.b();
            q.append(w(b2));
            if (this.e.q().f) {
                Map<n0.a.a.a.u0.f.d, n0.a.a.a.u0.j.s.g<?>> a2 = cVar.a();
                k kVar = this.e;
                n0.a.a.a.u0.b.e e2 = ((Boolean) kVar.H.b(kVar, k.W[32])).booleanValue() ? n0.a.a.a.u0.j.u.b.e(cVar) : null;
                if (!(e2 == null || (w02 = e2.w0()) == null || (j = w02.j()) == null)) {
                    ArrayList arrayList = new ArrayList();
                    for (T t : j) {
                        if (t.h0()) {
                            arrayList.add(t);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        w0 w0Var = (w0) it.next();
                        i.b(w0Var, "it");
                        arrayList2.add(w0Var.d());
                    }
                    lVar = arrayList2;
                }
                if (lVar == null) {
                    lVar = n0.v.l.f;
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : lVar) {
                    if (true ^ a2.containsKey((n0.a.a.a.u0.f.d) obj)) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = new ArrayList(m0.k.a.a.A(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((n0.a.a.a.u0.f.d) it2.next()).j() + " = ...");
                }
                Set<Map.Entry<n0.a.a.a.u0.f.d, n0.a.a.a.u0.j.s.g<?>>> entrySet = a2.entrySet();
                ArrayList arrayList5 = new ArrayList(m0.k.a.a.A(entrySet, 10));
                for (T t2 : entrySet) {
                    n0.a.a.a.u0.f.d dVar = (n0.a.a.a.u0.f.d) t2.getKey();
                    n0.a.a.a.u0.j.s.g<?> gVar = (n0.a.a.a.u0.j.s.g) t2.getValue();
                    StringBuilder sb = new StringBuilder();
                    sb.append(dVar.j());
                    sb.append(" = ");
                    sb.append(!lVar.contains(dVar) ? V(gVar) : "...");
                    arrayList5.add(sb.toString());
                }
                List I = n0.v.f.I(arrayList4, arrayList5);
                ArrayList arrayList6 = (ArrayList) I;
                if (arrayList6.size() <= 1) {
                    c2 = n0.v.f.V(I);
                } else {
                    Object[] array = arrayList6.toArray(new Comparable[0]);
                    if (array != null) {
                        Comparable[] comparableArr = (Comparable[]) array;
                        if (comparableArr.length > 1) {
                            Arrays.sort(comparableArr);
                        }
                        c2 = n0.v.f.c(comparableArr);
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                if (this.e.q().g || (!c2.isEmpty())) {
                    n0.v.f.v(c2, q, ", ", "(", ")", 0, null, null, R.styleable.AppCompatTheme_tooltipForegroundColor);
                }
            }
            if (N() && (m0.k.a.a.A1(b2) || (b2.W0().d() instanceof x.b))) {
                q.append(" /* annotation class not found */");
            }
            String sb2 = q.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        i.f("annotation");
        throw null;
    }

    public final void r0(StringBuilder sb, List<? extends r0> list) {
        Iterator<? extends r0> it = list.iterator();
        while (it.hasNext()) {
            q0((r0) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    public final void s0(List<? extends r0> list, StringBuilder sb, boolean z) {
        if (!O() && (!list.isEmpty())) {
            sb.append(R());
            r0(sb, list);
            sb.append(P());
            if (z) {
                sb.append(" ");
            }
        }
    }

    @Override // n0.a.a.a.u0.i.c
    public String t(String str, String str2, n0.a.a.a.u0.a.g gVar) {
        StringBuilder sb;
        if (str == null) {
            i.f("lowerRendered");
            throw null;
        } else if (str2 != null) {
            if (!B(str, str2)) {
                b F = F();
                n0.a.a.a.u0.b.e i = gVar.i(n0.a.a.a.u0.a.g.k.I);
                if (i != null) {
                    i.b(i, "builtIns.collection");
                    String H = n0.d0.g.H(F.a(i, this), "Collection", null, 2);
                    String h = m0.b.a.a.a.h(H, "Mutable");
                    String y02 = y0(str, h, str2, H, H + '(' + "Mutable" + ')');
                    if (y02 != null) {
                        return y02;
                    }
                    String y03 = y0(str, m0.b.a.a.a.h(H, "MutableMap.MutableEntry"), str2, m0.b.a.a.a.h(H, "Map.Entry"), m0.b.a.a.a.h(H, "(Mutable)Map.(Mutable)Entry"));
                    if (y03 != null) {
                        return y03;
                    }
                    b F2 = F();
                    n0.a.a.a.u0.b.e j = gVar.j("Array");
                    i.b(j, "builtIns.array");
                    String H2 = n0.d0.g.H(F2.a(j, this), "Array", null, 2);
                    StringBuilder s = m0.b.a.a.a.s(H2);
                    s.append(L().f("Array<"));
                    String sb2 = s.toString();
                    StringBuilder s2 = m0.b.a.a.a.s(H2);
                    s2.append(L().f("Array<out "));
                    String sb3 = s2.toString();
                    StringBuilder s3 = m0.b.a.a.a.s(H2);
                    s3.append(L().f("Array<(out) "));
                    String y04 = y0(str, sb2, str2, sb3, s3.toString());
                    if (y04 != null) {
                        return y04;
                    }
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append('(');
                    sb4.append(str);
                    sb4.append("..");
                    sb4.append(str2);
                    sb4.append(')');
                    sb = sb4;
                } else {
                    n0.a.a.a.u0.a.g.a(33);
                    throw null;
                }
            } else if (n0.d0.g.C(str2, "(", false)) {
                sb = new StringBuilder();
                sb.append('(');
                sb.append(str);
                sb.append(")!");
            } else {
                sb = new StringBuilder();
                sb.append(str);
                sb.append('!');
            }
            return sb.toString();
        } else {
            i.f("upperRendered");
            throw null;
        }
    }

    public final void t0(x0 x0Var, StringBuilder sb, boolean z) {
        if (z || !(x0Var instanceof w0)) {
            sb.append(Y(x0Var.O() ? "var" : "val"));
            sb.append(" ");
        }
    }

    @Override // n0.a.a.a.u0.i.c
    public String u(n0.a.a.a.u0.f.c cVar) {
        List<n0.a.a.a.u0.f.d> g = cVar.g();
        i.b(g, "fqName.pathSegments()");
        return L().f(m0.k.a.a.u2(g));
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:51:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u0(n0.a.a.a.u0.b.w0 r10, boolean r11, java.lang.StringBuilder r12, boolean r13) {
        /*
        // Method dump skipped, instructions count: 296
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.i.d.u0(n0.a.a.a.u0.b.w0, boolean, java.lang.StringBuilder, boolean):void");
    }

    @Override // n0.a.a.a.u0.i.c
    public String v(n0.a.a.a.u0.f.d dVar, boolean z) {
        if (dVar != null) {
            String C = C(m0.k.a.a.t2(dVar));
            return (!E() || L() != r.g || !z) ? C : m0.b.a.a.a.i("<b>", C, "</b>");
        }
        i.f("name");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0024, code lost:
        if (r8 == false) goto L_0x0029;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0040 A[LOOP:0: B:11:0x003a->B:13:0x0040, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v0(java.util.Collection<? extends n0.a.a.a.u0.b.w0> r7, boolean r8, java.lang.StringBuilder r9) {
        /*
            r6 = this;
            n0.a.a.a.u0.i.k r0 = r6.e
            n0.a0.b r1 = r0.D
            n0.a.j[] r2 = n0.a.a.a.u0.i.k.W
            r3 = 28
            r2 = r2[r3]
            java.lang.Object r0 = r1.b(r0, r2)
            n0.a.a.a.u0.i.p r0 = (n0.a.a.a.u0.i.p) r0
            int r0 = r0.ordinal()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0029
            if (r0 == r1) goto L_0x0024
            r8 = 2
            if (r0 != r8) goto L_0x001e
            goto L_0x0027
        L_0x001e:
            n0.j r7 = new n0.j
            r7.<init>()
            throw r7
        L_0x0024:
            if (r8 != 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r8 = 0
            goto L_0x002a
        L_0x0029:
            r8 = 1
        L_0x002a:
            int r0 = r7.size()
            n0.a.a.a.u0.i.c$l r3 = r6.M()
            r3.b(r0, r9)
            java.util.Iterator r7 = r7.iterator()
            r3 = 0
        L_0x003a:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L_0x0059
            java.lang.Object r4 = r7.next()
            n0.a.a.a.u0.b.w0 r4 = (n0.a.a.a.u0.b.w0) r4
            n0.a.a.a.u0.i.c$l r5 = r6.M()
            r5.a(r4, r3, r0, r9)
            r6.u0(r4, r8, r9, r2)
            n0.a.a.a.u0.i.c$l r5 = r6.M()
            r5.d(r4, r3, r0, r9)
            int r3 = r3 + r1
            goto L_0x003a
        L_0x0059:
            n0.a.a.a.u0.i.c$l r7 = r6.M()
            r7.c(r0, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.i.d.v0(java.util.Collection, boolean, java.lang.StringBuilder):void");
    }

    @Override // n0.a.a.a.u0.i.c
    public String w(d0 d0Var) {
        if (d0Var != null) {
            StringBuilder sb = new StringBuilder();
            k kVar = this.e;
            g0(sb, (d0) ((n0.z.b.l) kVar.x.b(kVar, k.W[22])).i(d0Var));
            String sb2 = sb.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        i.f("type");
        throw null;
    }

    public final boolean w0(z0 z0Var, StringBuilder sb) {
        if (!H().contains(i.VISIBILITY)) {
            return false;
        }
        k kVar = this.e;
        n0.a0.b bVar = kVar.n;
        n0.a.j<?>[] jVarArr = k.W;
        if (((Boolean) bVar.b(kVar, jVarArr[12])).booleanValue()) {
            z0Var = z0Var.d();
        }
        k kVar2 = this.e;
        if (!((Boolean) kVar2.o.b(kVar2, jVarArr[13])).booleanValue() && i.a(z0Var, n0.a.a.a.u0.b.y0.k)) {
            return false;
        }
        sb.append(Y(z0Var.b()));
        sb.append(" ");
        return true;
    }

    @Override // n0.a.a.a.u0.i.c
    public String x(y0 y0Var) {
        if (y0Var != null) {
            StringBuilder sb = new StringBuilder();
            A(sb, m0.k.a.a.c2(y0Var));
            String sb2 = sb.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        i.f("typeProjection");
        throw null;
    }

    public final void x0(List<? extends r0> list, StringBuilder sb) {
        if (!O()) {
            ArrayList arrayList = new ArrayList(0);
            for (r0 r0Var : list) {
                List<d0> upperBounds = r0Var.getUpperBounds();
                i.b(upperBounds, "typeParameter.upperBounds");
                for (d0 d0Var : n0.v.f.j(upperBounds, 1)) {
                    StringBuilder sb2 = new StringBuilder();
                    n0.a.a.a.u0.f.d d2 = r0Var.d();
                    i.b(d2, "typeParameter.name");
                    sb2.append(v(d2, false));
                    sb2.append(" : ");
                    i.b(d0Var, "it");
                    sb2.append(w(d0Var));
                    arrayList.add(sb2.toString());
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" ");
                sb.append(Y("where"));
                sb.append(" ");
                n0.v.f.v(arrayList, sb, ", ", null, null, 0, null, null, R.styleable.AppCompatTheme_windowNoTitle);
            }
        }
    }

    public final String y0(String str, String str2, String str3, String str4, String str5) {
        if (!n0.d0.g.C(str, str2, false) || !n0.d0.g.C(str3, str4, false)) {
            return null;
        }
        String substring = str.substring(str2.length());
        i.b(substring, "(this as java.lang.String).substring(startIndex)");
        String substring2 = str3.substring(str4.length());
        i.b(substring2, "(this as java.lang.String).substring(startIndex)");
        String str6 = str5 + substring;
        if (i.a(substring, substring2)) {
            return str6;
        }
        if (!B(substring, substring2)) {
            return null;
        }
        return str6 + '!';
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean z0(n0.a.a.a.u0.m.d0 r4) {
        /*
            r3 = this;
            boolean r0 = n0.a.a.a.u0.a.f.g(r4)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0032
            java.util.List r4 = r4.V0()
            boolean r0 = r4 instanceof java.util.Collection
            if (r0 == 0) goto L_0x0018
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x0018
        L_0x0016:
            r4 = 1
            goto L_0x002f
        L_0x0018:
            java.util.Iterator r4 = r4.iterator()
        L_0x001c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x0016
            java.lang.Object r0 = r4.next()
            n0.a.a.a.u0.m.y0 r0 = (n0.a.a.a.u0.m.y0) r0
            boolean r0 = r0.d()
            if (r0 == 0) goto L_0x001c
            r4 = 0
        L_0x002f:
            if (r4 == 0) goto L_0x0032
            r1 = 1
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.i.d.z0(n0.a.a.a.u0.m.d0):boolean");
    }
}
