package n0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.List;
import m0.b.a.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.p0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.g;
import n0.a.a.a.u0.j.u.b;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.j1;
import n0.z.b.l;

public class n0 extends g {
    public final l<d0, Void> p;
    public final List<d0> q;
    public boolean r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n0(k kVar, h hVar, boolean z, j1 j1Var, d dVar, int i, m0 m0Var, l<d0, Void> lVar, p0 p0Var, j jVar) {
        super(jVar, kVar, hVar, dVar, j1Var, z, i, m0Var, p0Var);
        if (kVar == null) {
            Z(19);
            throw null;
        } else if (hVar == null) {
            Z(20);
            throw null;
        } else if (j1Var == null) {
            Z(21);
            throw null;
        } else if (dVar == null) {
            Z(22);
            throw null;
        } else if (m0Var == null) {
            Z(23);
            throw null;
        } else if (p0Var == null) {
            Z(24);
            throw null;
        } else if (jVar != null) {
            this.q = new ArrayList(1);
            this.r = false;
            this.p = lVar;
        } else {
            Z(25);
            throw null;
        }
    }

    public static n0 V0(k kVar, h hVar, boolean z, j1 j1Var, d dVar, int i, m0 m0Var, j jVar) {
        if (kVar == null) {
            Z(6);
            throw null;
        } else if (hVar == null) {
            Z(7);
            throw null;
        } else if (j1Var == null) {
            Z(8);
            throw null;
        } else if (dVar == null) {
            Z(9);
            throw null;
        } else if (jVar != null) {
            return new n0(kVar, hVar, z, j1Var, dVar, i, m0Var, null, p0.a.a, jVar);
        } else {
            Z(11);
            throw null;
        }
    }

    public static r0 W0(k kVar, h hVar, boolean z, j1 j1Var, d dVar, int i, j jVar) {
        if (kVar == null) {
            Z(0);
            throw null;
        } else if (hVar == null) {
            Z(1);
            throw null;
        } else if (jVar != null) {
            n0 V0 = V0(kVar, hVar, z, j1Var, dVar, i, m0.a, jVar);
            V0.P0(b.f(kVar).l());
            V0.R0();
            V0.r = true;
            return V0;
        } else {
            Z(4);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 5 || i == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 5 || i == 28) ? 2 : 3)];
        switch (i) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 5 || i == 28) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // n0.a.a.a.u0.b.c1.g
    public List<d0> J0() {
        if (this.r) {
            List<d0> list = this.q;
            if (list != null) {
                return list;
            }
            Z(28);
            throw null;
        }
        StringBuilder s = a.s("Type parameter descriptor is not initialized: ");
        s.append(X0());
        throw new IllegalStateException(s.toString());
    }

    public void P0(d0 d0Var) {
        if (d0Var != null) {
            R0();
            if (!m0.k.a.a.A1(d0Var)) {
                this.q.add(d0Var);
                return;
            }
            return;
        }
        Z(26);
        throw null;
    }

    public final void R0() {
        if (this.r) {
            StringBuilder s = a.s("Type parameter descriptor is already initialized: ");
            s.append(X0());
            throw new IllegalStateException(s.toString());
        }
    }

    public final String X0() {
        return d() + " declared in " + g.g(c());
    }

    @Override // n0.a.a.a.u0.b.c1.g
    public void v0(d0 d0Var) {
        if (d0Var != null) {
            l<d0, Void> lVar = this.p;
            if (lVar != null) {
                lVar.i(d0Var);
                return;
            }
            return;
        }
        Z(27);
        throw null;
    }
}
