package p0.a.a.a.u0.d.a.a0;

import java.util.List;
import java.util.Objects;
import o0.k.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.c1.i;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.d0;
import p0.l;

public class c extends i implements b {
    public Boolean K;
    public Boolean L;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, c cVar, h hVar, boolean z, b.a aVar, m0 m0Var) {
        super(eVar, cVar, hVar, z, aVar, m0Var);
        if (eVar == null) {
            Z(0);
            throw null;
        } else if (hVar == null) {
            Z(1);
            throw null;
        } else if (aVar == null) {
            Z(2);
            throw null;
        } else if (m0Var != null) {
            this.K = null;
            this.L = null;
        } else {
            Z(3);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 11 || i == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 11 || i == 18) ? 2 : 3)];
        switch (i) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParametersData";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 11 || i == 18) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    public static c f1(e eVar, h hVar, boolean z, m0 m0Var) {
        if (eVar == null) {
            Z(4);
            throw null;
        } else if (hVar == null) {
            Z(5);
            throw null;
        } else if (m0Var != null) {
            return new c(eVar, null, hVar, z, b.a.DECLARATION, m0Var);
        } else {
            Z(6);
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.d.a.a0.b
    public b F(d0 d0Var, List list, d0 d0Var2, l lVar) {
        i0 i0Var = null;
        if (d0Var2 != null) {
            c g1 = b1(c(), null, o(), null, r(), v());
            if (d0Var != null) {
                Objects.requireNonNull(h.c);
                i0Var = a.U(g1, d0Var, h.a.a);
            }
            g1.V0(i0Var, this.n, A(), a.M(list, j(), g1), d0Var2, m(), h());
            if (lVar != null) {
                g1.X0(lVar.f, lVar.g);
            }
            return g1;
        }
        Z(17);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.c1.s, p0.a.a.a.u0.b.a
    public boolean Y() {
        return this.L.booleanValue();
    }

    @Override // p0.a.a.a.u0.b.c1.s
    public void Y0(boolean z) {
        this.K = Boolean.valueOf(z);
    }

    @Override // p0.a.a.a.u0.b.c1.s
    public void Z0(boolean z) {
        this.L = Boolean.valueOf(z);
    }

    /* renamed from: g1 */
    public c b1(k kVar, s sVar, b.a aVar, d dVar, h hVar, m0 m0Var) {
        if (kVar == null) {
            Z(7);
            throw null;
        } else if (aVar == null) {
            Z(8);
            throw null;
        } else if (hVar == null) {
            Z(9);
            throw null;
        } else if (m0Var == null) {
            Z(10);
            throw null;
        } else if (aVar == b.a.DECLARATION || aVar == b.a.SYNTHESIZED) {
            e eVar = (e) kVar;
            c cVar = (c) sVar;
            if (eVar == null) {
                Z(12);
                throw null;
            } else if (aVar == null) {
                Z(13);
                throw null;
            } else if (m0Var == null) {
                Z(14);
                throw null;
            } else if (hVar != null) {
                c cVar2 = new c(eVar, cVar, hVar, this.I, aVar, m0Var);
                cVar2.Y0(this.K.booleanValue());
                cVar2.Z0(Y());
                return cVar2;
            } else {
                Z(15);
                throw null;
            }
        } else {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\n" + "newOwner: " + kVar + "\n" + "kind: " + aVar);
        }
    }
}
