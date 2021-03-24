package n0.a.a.a.u0.b.c1;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.m.d0;

public class j0 extends s implements l0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j0(k kVar, l0 l0Var, h hVar, d dVar, b.a aVar, m0 m0Var) {
        super(kVar, l0Var, hVar, dVar, aVar, m0Var);
        if (kVar == null) {
            Z(0);
            throw null;
        } else if (hVar == null) {
            Z(1);
            throw null;
        } else if (dVar == null) {
            Z(2);
            throw null;
        } else if (aVar == null) {
            Z(3);
            throw null;
        } else if (m0Var != null) {
        } else {
            Z(4);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 13 || i == 17 || i == 18 || i == 23 || i == 24) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 13 || i == 17 || i == 18 || i == 23 || i == 24) ? 2 : 3)];
        switch (i) {
            case 1:
            case 6:
            case 21:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 20:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 22:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 15:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 16:
                objArr[0] = "visibility";
                break;
            case 13:
            case 17:
            case 18:
            case 23:
            case 24:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 19:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 13 || i == 17) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "getOriginal";
        } else if (i == 23) {
            objArr[1] = "copy";
        } else if (i != 24) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
                objArr[2] = "initialize";
                break;
            case 13:
            case 17:
            case 18:
            case 23:
            case 24:
                break;
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 13 || i == 17 || i == 18 || i == 23 || i == 24) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    public static j0 c1(k kVar, h hVar, d dVar, b.a aVar, m0 m0Var) {
        if (kVar == null) {
            Z(5);
            throw null;
        } else if (hVar == null) {
            Z(6);
            throw null;
        } else if (dVar == null) {
            Z(7);
            throw null;
        } else if (m0Var != null) {
            return new j0(kVar, null, hVar, dVar, aVar, m0Var);
        } else {
            Z(9);
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.c1.s
    public s J0(k kVar, s sVar, b.a aVar, d dVar, h hVar, m0 m0Var) {
        if (kVar == null) {
            Z(19);
            throw null;
        } else if (aVar == null) {
            Z(20);
            throw null;
        } else if (hVar == null) {
            Z(21);
            throw null;
        } else if (m0Var != null) {
            l0 l0Var = (l0) sVar;
            if (dVar == null) {
                dVar = d();
            }
            return new j0(kVar, l0Var, hVar, dVar, aVar, m0Var);
        } else {
            Z(22);
            throw null;
        }
    }

    /* renamed from: b1 */
    public l0 v0(k kVar, v vVar, z0 z0Var, b.a aVar, boolean z) {
        l0 l0Var = (l0) super.O0(kVar, vVar, z0Var, aVar, z);
        if (l0Var != null) {
            return l0Var;
        }
        Z(23);
        throw null;
    }

    /* renamed from: d1 */
    public l0 g0() {
        l0 l0Var = (l0) super.g0();
        if (l0Var != null) {
            return l0Var;
        }
        Z(18);
        throw null;
    }

    /* renamed from: e1 */
    public j0 V0(i0 i0Var, i0 i0Var2, List<? extends r0> list, List<w0> list2, d0 d0Var, v vVar, z0 z0Var) {
        if (list == null) {
            Z(10);
            throw null;
        } else if (list2 == null) {
            Z(11);
            throw null;
        } else if (z0Var != null) {
            j0 f1 = f1(i0Var, i0Var2, list, list2, d0Var, vVar, z0Var, null);
            if (f1 != null) {
                return f1;
            }
            Z(13);
            throw null;
        } else {
            Z(12);
            throw null;
        }
    }

    public j0 f1(i0 i0Var, i0 i0Var2, List<? extends r0> list, List<w0> list2, d0 d0Var, v vVar, z0 z0Var, Map<? extends a.AbstractC0123a<?>, ?> map) {
        if (list == null) {
            Z(14);
            throw null;
        } else if (list2 == null) {
            Z(15);
            throw null;
        } else if (z0Var != null) {
            super.V0(i0Var, i0Var2, list, list2, d0Var, vVar, z0Var);
            if (map != null && !map.isEmpty()) {
                this.H = new LinkedHashMap(map);
            }
            return this;
        } else {
            Z(16);
            throw null;
        }
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: n0.a.a.a.u0.b.s$a<? extends n0.a.a.a.u0.b.s>, n0.a.a.a.u0.b.s$a<? extends n0.a.a.a.u0.b.l0> */
    @Override // n0.a.a.a.u0.b.l0, n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.c1.s
    public s.a<? extends l0> w() {
        return super.w();
    }
}
