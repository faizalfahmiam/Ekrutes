package n0.a.a.a.u0.d.a.a0;

import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.a.n;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.f0;
import n0.a.a.a.u0.b.c1.g0;
import n0.a.a.a.u0.b.c1.h0;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.d.a.e0.y;
import n0.a.a.a.u0.d.a.t;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.f1;
import n0.l;
import n0.z.c.i;

public class g extends f0 implements b {
    public final boolean F;
    public final l<a.AbstractC0123a<?>, ?> G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(k kVar, h hVar, v vVar, z0 z0Var, boolean z, d dVar, m0 m0Var, n0.a.a.a.u0.b.f0 f0Var, b.a aVar, boolean z2, l<a.AbstractC0123a<?>, ?> lVar) {
        super(kVar, f0Var, hVar, vVar, z0Var, z, dVar, aVar, m0Var, false, false, false, false, false, false);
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
        } else if (m0Var == null) {
            Z(5);
            throw null;
        } else if (aVar != null) {
            this.F = z2;
            this.G = lVar;
        } else {
            Z(6);
            throw null;
        }
    }

    public static g X0(k kVar, h hVar, v vVar, z0 z0Var, boolean z, d dVar, m0 m0Var, boolean z2) {
        if (kVar == null) {
            Z(7);
            throw null;
        } else if (vVar == null) {
            Z(9);
            throw null;
        } else if (z0Var == null) {
            Z(10);
            throw null;
        } else if (dVar == null) {
            Z(11);
            throw null;
        } else if (m0Var != null) {
            return new g(kVar, hVar, vVar, z0Var, z, dVar, m0Var, null, b.a.DECLARATION, z2, null);
        } else {
            Z(12);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str = i != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i != 21 ? 3 : 2)];
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParametersData";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
        }
        if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 21) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // n0.a.a.a.u0.d.a.a0.b
    public b F(d0 d0Var, List<k> list, d0 d0Var2, l<a.AbstractC0123a<?>, ?> lVar) {
        g0 g0Var;
        h0 h0Var;
        i0 i0Var;
        if (d0Var2 != null) {
            n0.a.a.a.u0.b.f0 a = v0() == this ? null : v0();
            g gVar = new g(c(), r(), m(), h(), this.k, d(), v(), a, o(), this.F, lVar);
            g0 g0Var2 = this.A;
            if (g0Var2 != null) {
                g0Var = r14;
                g0 g0Var3 = new g0(gVar, g0Var2.r(), g0Var2.m(), g0Var2.h(), g0Var2.j, g0Var2.k, g0Var2.n, o(), a == null ? null : a.q(), g0Var2.v());
                g0Var.q = g0Var2.q;
                g0Var.r = d0Var2;
            } else {
                g0Var = null;
            }
            n0.a.a.a.u0.b.h0 h0Var2 = this.B;
            if (h0Var2 != null) {
                h0 h0Var3 = new h0(gVar, h0Var2.r(), h0Var2.m(), h0Var2.h(), h0Var2.B0(), h0Var2.H(), h0Var2.u(), o(), a == null ? null : a.L0(), h0Var2.v());
                h0Var3.q = h0Var3.q;
                h0Var3.V0(h0Var2.j().get(0));
                h0Var = h0Var3;
            } else {
                h0Var = null;
            }
            gVar.V0(g0Var, h0Var, this.D, this.E);
            gVar.C = this.C;
            n0.a.a.a.u0.l.h<n0.a.a.a.u0.j.s.g<?>> hVar = this.l;
            if (hVar != null) {
                gVar.J0(hVar);
            }
            gVar.r0(g());
            if (d0Var == null) {
                i0Var = null;
            } else {
                Objects.requireNonNull(h.c);
                i0Var = m0.k.a.a.U(this, d0Var, h.a.a);
            }
            gVar.W0(d0Var2, A(), this.x, i0Var);
            return gVar;
        }
        Z(20);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.c1.f0, n0.a.a.a.u0.b.x0
    public boolean M() {
        d0 b = b();
        if (this.F) {
            if (b != null) {
                if (((n0.a.a.a.u0.a.g.J(b) || n.e.a(b)) && !f1.g(b)) || n0.a.a.a.u0.a.g.L(b)) {
                    n0.a.a.a.u0.d.a.e0.b bVar = y.a;
                    n0.a.a.a.u0.f.b bVar2 = t.j;
                    i.b(bVar2, "JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION");
                    if (!m0.k.a.a.g1(b, bVar2) || n0.a.a.a.u0.a.g.L(b)) {
                        return true;
                    }
                }
            } else {
                i.f("type");
                throw null;
            }
        }
        return false;
    }

    @Override // n0.a.a.a.u0.b.c1.f0
    public f0 P0(k kVar, v vVar, z0 z0Var, n0.a.a.a.u0.b.f0 f0Var, b.a aVar, d dVar, m0 m0Var) {
        if (kVar == null) {
            Z(13);
            throw null;
        } else if (vVar == null) {
            Z(14);
            throw null;
        } else if (z0Var == null) {
            Z(15);
            throw null;
        } else if (aVar == null) {
            Z(16);
            throw null;
        } else if (dVar != null) {
            return new g(kVar, r(), vVar, z0Var, this.k, dVar, m0Var, f0Var, aVar, this.F, this.G);
        } else {
            Z(17);
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.c1.p0
    public boolean Y() {
        return false;
    }
}
