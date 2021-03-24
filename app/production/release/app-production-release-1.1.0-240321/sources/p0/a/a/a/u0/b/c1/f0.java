package p0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.e0;
import p0.a.a.a.u0.b.g0;
import p0.a.a.a.u0.b.h0;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.p;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.s.g;
import p0.a.a.a.u0.l.h;
import p0.a.a.a.u0.m.b1;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.d1;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.o.m;

public class f0 extends q0 implements p0.a.a.a.u0.b.f0 {
    public g0 A;
    public h0 B;
    public boolean C;
    public p D;
    public p E;
    public final v m;
    public z0 n;
    public Collection<? extends p0.a.a.a.u0.b.f0> o;
    public final p0.a.a.a.u0.b.f0 p;
    public final b.a q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public i0 x;
    public i0 y;
    public List<r0> z;

    public class a {
        public k a;
        public v b;
        public z0 c;
        public p0.a.a.a.u0.b.f0 d = null;
        public b.a e;
        public b1 f;
        public boolean g;
        public i0 h;
        public d i;

        public a() {
            f0.this = r2;
            this.a = r2.c();
            this.b = r2.m();
            this.c = r2.h();
            this.e = r2.o();
            this.f = b1.a;
            this.g = true;
            this.h = r2.x;
            this.i = r2.d();
        }

        public static /* synthetic */ void a(int i2) {
            String str = (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 17 || i2 == 11 || i2 == 12 || i2 == 14 || i2 == 15) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 17 || i2 == 11 || i2 == 12 || i2 == 14 || i2 == 15) ? 2 : 3)];
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 12:
                case 14:
                case 15:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "modality";
                    break;
                case 6:
                    objArr[0] = "visibility";
                    break;
                case 8:
                    objArr[0] = "kind";
                    break;
                case 10:
                    objArr[0] = "typeParameters";
                    break;
                case 13:
                    objArr[0] = "substitution";
                    break;
                case 16:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i2 == 1) {
                objArr[1] = "setOwner";
            } else if (i2 == 2) {
                objArr[1] = "setOriginal";
            } else if (i2 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i2 == 5) {
                objArr[1] = "setModality";
            } else if (i2 == 7) {
                objArr[1] = "setVisibility";
            } else if (i2 == 9) {
                objArr[1] = "setKind";
            } else if (i2 == 17) {
                objArr[1] = "setName";
            } else if (i2 == 11) {
                objArr[1] = "setTypeParameters";
            } else if (i2 == 12) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i2 == 14) {
                objArr[1] = "setSubstitution";
            } else if (i2 != 15) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 12:
                case 14:
                case 15:
                case 17:
                    break;
                case 4:
                    objArr[2] = "setModality";
                    break;
                case 6:
                    objArr[2] = "setVisibility";
                    break;
                case 8:
                    objArr[2] = "setKind";
                    break;
                case 10:
                    objArr[2] = "setTypeParameters";
                    break;
                case 13:
                    objArr[2] = "setSubstitution";
                    break;
                case 16:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String format = String.format(str, objArr);
            if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 17 || i2 == 11 || i2 == 12 || i2 == 14 || i2 == 15) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: p0.a.a.a.u0.b.i0 */
        /* JADX WARN: Multi-variable type inference failed */
        public p0.a.a.a.u0.b.f0 b() {
            i0 i0Var;
            i0 i0Var2;
            g0 g0Var;
            h0 h0Var;
            h<g<?>> hVar;
            f0 f0Var = f0.this;
            Objects.requireNonNull(f0Var);
            b.a aVar = b.a.FAKE_OVERRIDE;
            k kVar = this.a;
            v vVar = this.b;
            z0 z0Var = this.c;
            p0.a.a.a.u0.b.f0 f0Var2 = this.d;
            b.a aVar2 = this.e;
            d dVar = this.i;
            m0 m0Var = m0.a;
            f0 P0 = f0Var.P0(kVar, vVar, z0Var, f0Var2, aVar2, dVar, m0Var);
            List<r0> A = f0Var.A();
            ArrayList arrayList = new ArrayList(A.size());
            d1 R2 = o0.k.a.a.R2(A, this.f, P0, arrayList);
            d0 b2 = f0Var.b();
            j1 j1Var = j1.OUT_VARIANCE;
            d0 k = R2.k(b2, j1Var);
            if (k == null) {
                return null;
            }
            i0 i0Var3 = this.h;
            if (i0Var3 != 0) {
                i0Var = i0Var3.e(R2);
                if (i0Var == null) {
                    return null;
                }
            } else {
                i0Var = null;
            }
            i0 i0Var4 = f0Var.y;
            if (i0Var4 != null) {
                d0 k2 = R2.k(i0Var4.b(), j1.IN_VARIANCE);
                if (k2 == null) {
                    return null;
                }
                i0Var2 = new i0(P0, new p0.a.a.a.u0.j.w.o.b(P0, k2, f0Var.y.getValue()), f0Var.y.r());
            } else {
                i0Var2 = null;
            }
            P0.W0(k, arrayList, i0Var, i0Var2);
            g0 g0Var2 = f0Var.A;
            if (g0Var2 == null) {
                g0Var = null;
            } else {
                p0.a.a.a.u0.b.a1.h r = g0Var2.r();
                v vVar2 = this.b;
                z0 h2 = f0Var.A.h();
                if (this.e == aVar && y0.e(h2.d())) {
                    h2 = y0.h;
                }
                g0 g0Var3 = f0Var.A;
                boolean z = g0Var3.j;
                boolean z2 = g0Var3.k;
                boolean z3 = g0Var3.n;
                b.a aVar3 = this.e;
                p0.a.a.a.u0.b.f0 f0Var3 = this.d;
                g0Var = new g0(P0, r, vVar2, h2, z, z2, z3, aVar3, f0Var3 == null ? null : f0Var3.q(), m0Var);
            }
            if (g0Var != null) {
                g0 g0Var4 = f0Var.A;
                d0 d0Var = g0Var4.r;
                g0Var.q = f0.R0(R2, g0Var4);
                g0Var.R0(d0Var != null ? R2.k(d0Var, j1Var) : null);
            }
            h0 h0Var2 = f0Var.B;
            if (h0Var2 == null) {
                h0Var = null;
            } else {
                p0.a.a.a.u0.b.a1.h r2 = h0Var2.r();
                v vVar3 = this.b;
                z0 h3 = f0Var.B.h();
                if (this.e == aVar && y0.e(h3.d())) {
                    h3 = y0.h;
                }
                boolean B0 = f0Var.B.B0();
                boolean H = f0Var.B.H();
                boolean u = f0Var.B.u();
                b.a aVar4 = this.e;
                p0.a.a.a.u0.b.f0 f0Var4 = this.d;
                h0Var = new h0(P0, r2, vVar3, h3, B0, H, u, aVar4, f0Var4 == null ? null : f0Var4.L0(), m0Var);
            }
            if (h0Var != null) {
                List<w0> R0 = s.R0(h0Var, f0Var.B.j(), R2, false, false, null);
                if (R0 == null) {
                    P0.C = true;
                    R0 = Collections.singletonList(h0.P0(h0Var, p0.a.a.a.u0.j.u.b.f(this.a).o(), f0Var.B.j().get(0).r()));
                }
                if (R0.size() == 1) {
                    h0Var.q = f0.R0(R2, f0Var.B);
                    h0Var.V0(R0.get(0));
                } else {
                    throw new IllegalStateException();
                }
            }
            p pVar = f0Var.D;
            r rVar = pVar == null ? null : new r(pVar.r(), P0);
            p pVar2 = f0Var.E;
            P0.V0(g0Var, h0Var, rVar, pVar2 == null ? null : new r(pVar2.r(), P0));
            if (this.g) {
                m mVar = new m(null);
                for (p0.a.a.a.u0.b.f0 f0Var5 : f0Var.g()) {
                    mVar.add(f0Var5.e(R2));
                }
                P0.r0(mVar);
            }
            if (f0Var.M() && (hVar = f0Var.l) != null) {
                P0.J0(hVar);
            }
            return P0;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f0(k kVar, p0.a.a.a.u0.b.f0 f0Var, p0.a.a.a.u0.b.a1.h hVar, v vVar, z0 z0Var, boolean z2, d dVar, b.a aVar, m0 m0Var, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        super(kVar, hVar, dVar, null, z2, m0Var);
        if (kVar == null) {
            Z(0);
            throw null;
        } else if (hVar == null) {
            Z(1);
            throw null;
        } else if (vVar == null) {
            Z(2);
            throw null;
        } else if (z0Var == null) {
            Z(3);
            throw null;
        } else if (dVar == null) {
            Z(4);
            throw null;
        } else if (aVar == null) {
            Z(5);
            throw null;
        } else if (m0Var != null) {
            this.o = null;
            this.m = vVar;
            this.n = z0Var;
            this.p = f0Var == null ? this : f0Var;
            this.q = aVar;
            this.r = z3;
            this.s = z4;
            this.t = z5;
            this.u = z6;
            this.v = z7;
            this.w = z8;
        } else {
            Z(6);
            throw null;
        }
    }

    public static s R0(d1 d1Var, e0 e0Var) {
        if (e0Var == null) {
            Z(26);
            throw null;
        } else if (e0Var.E() != null) {
            return e0Var.E().e(d1Var);
        } else {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0113  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void Z(int r11) {
        /*
        // Method dump skipped, instructions count: 488
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.b.c1.f0.Z(int):void");
    }

    @Override // p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.c1.p0
    public List<r0> A() {
        List<r0> list = this.z;
        if (list != null) {
            return list;
        }
        Z(17);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.f0
    public List<e0> C() {
        ArrayList arrayList = new ArrayList(2);
        g0 g0Var = this.A;
        if (g0Var != null) {
            arrayList.add(g0Var);
        }
        h0 h0Var = this.B;
        if (h0Var != null) {
            arrayList.add(h0Var);
        }
        return arrayList;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean H() {
        return this.v;
    }

    @Override // p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.c1.p0
    public i0 I() {
        return this.x;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean I0() {
        return this.u;
    }

    @Override // p0.a.a.a.u0.b.f0
    public h0 L0() {
        return this.B;
    }

    @Override // p0.a.a.a.u0.b.x0
    public boolean M() {
        return this.s;
    }

    @Override // p0.a.a.a.u0.b.b
    public b O0(k kVar, v vVar, z0 z0Var, b.a aVar, boolean z2) {
        a aVar2 = new a();
        aVar2.a = kVar;
        aVar2.d = null;
        if (vVar != null) {
            aVar2.b = vVar;
            if (z0Var != null) {
                aVar2.c = z0Var;
                aVar2.e = aVar;
                aVar2.g = z2;
                p0.a.a.a.u0.b.f0 b = aVar2.b();
                if (b != null) {
                    return b;
                }
                Z(37);
                throw null;
            }
            a.a(6);
            throw null;
        }
        a.a(4);
        throw null;
    }

    public f0 P0(k kVar, v vVar, z0 z0Var, p0.a.a.a.u0.b.f0 f0Var, b.a aVar, d dVar, m0 m0Var) {
        if (kVar == null) {
            Z(27);
            throw null;
        } else if (vVar == null) {
            Z(28);
            throw null;
        } else if (z0Var == null) {
            Z(29);
            throw null;
        } else if (aVar == null) {
            Z(30);
            throw null;
        } else if (dVar != null) {
            return new f0(kVar, f0Var, r(), vVar, z0Var, this.k, dVar, aVar, m0Var, this.r, M(), this.t, this.u, H(), this.w);
        } else {
            Z(31);
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.c1.p0
    public i0 S() {
        return this.y;
    }

    @Override // p0.a.a.a.u0.b.f0
    public p T() {
        return this.E;
    }

    public void V0(g0 g0Var, h0 h0Var, p pVar, p pVar2) {
        this.A = g0Var;
        this.B = h0Var;
        this.D = pVar;
        this.E = pVar2;
    }

    public void W0(d0 d0Var, List<? extends r0> list, i0 i0Var, i0 i0Var2) {
        if (d0Var == null) {
            Z(14);
            throw null;
        } else if (list != null) {
            this.j = d0Var;
            this.z = new ArrayList(list);
            this.y = i0Var2;
            this.x = i0Var;
        } else {
            Z(15);
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.f0, p0.a.a.a.u0.b.b, p0.a.a.a.u0.b.c1.m, p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.c1.p0, p0.a.a.a.u0.b.c1.p0, p0.a.a.a.u0.b.k
    /* renamed from: a */
    public p0.a.a.a.u0.b.f0 v0() {
        p0.a.a.a.u0.b.f0 f0Var = this.p;
        p0.a.a.a.u0.b.f0 a2 = f0Var == this ? this : f0Var.a();
        if (a2 != null) {
            return a2;
        }
        Z(33);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.f0
    public p a0() {
        return this.D;
    }

    @Override // p0.a.a.a.u0.b.f0, p0.a.a.a.u0.b.o0
    public p0.a.a.a.u0.b.a e(d1 d1Var) {
        if (d1Var == null) {
            Z(22);
            throw null;
        } else if (d1Var.h()) {
            return this;
        } else {
            a aVar = new a();
            b1 g = d1Var.g();
            if (g != null) {
                aVar.f = g;
                aVar.d = v0();
                return aVar.b();
            }
            a.a(13);
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.x0
    public boolean e0() {
        return this.r;
    }

    @Override // p0.a.a.a.u0.b.f0, p0.a.a.a.u0.b.b, p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.c1.p0
    public Collection<? extends p0.a.a.a.u0.b.f0> g() {
        Collection<? extends p0.a.a.a.u0.b.f0> collection = this.o;
        if (collection == null) {
            collection = Collections.emptyList();
        }
        if (collection != null) {
            return collection;
        }
        Z(36);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.u, p0.a.a.a.u0.b.o
    public z0 h() {
        z0 z0Var = this.n;
        if (z0Var != null) {
            return z0Var;
        }
        Z(20);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.c1.p0
    public d0 i() {
        d0 b = b();
        if (b != null) {
            return b;
        }
        Z(18);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.k
    public <R, D> R i0(p0.a.a.a.u0.b.m<R, D> mVar, D d) {
        return mVar.i(this, d);
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean j0() {
        return this.t;
    }

    @Override // p0.a.a.a.u0.b.u
    public v m() {
        v vVar = this.m;
        if (vVar != null) {
            return vVar;
        }
        Z(19);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.b
    public b.a o() {
        b.a aVar = this.q;
        if (aVar != null) {
            return aVar;
        }
        Z(34);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.f0
    public boolean o0() {
        return this.w;
    }

    @Override // p0.a.a.a.u0.b.f0
    public g0 q() {
        return this.A;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends p0.a.a.a.u0.b.b> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p0.a.a.a.u0.b.b
    public void r0(Collection<? extends b> collection) {
        if (collection != 0) {
            this.o = collection;
        } else {
            Z(35);
            throw null;
        }
    }
}
