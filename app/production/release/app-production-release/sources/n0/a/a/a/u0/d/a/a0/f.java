package n0.a.a.a.u0.d.a.a0;

import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.j0;
import n0.a.a.a.u0.b.c1.s;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.m.d0;
import n0.l;

public class f extends j0 implements b {
    public static final a.AbstractC0123a<w0> J = new a();
    public b I;

    public static class a implements a.AbstractC0123a<w0> {
    }

    public enum b {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);
        
        public final boolean f;
        public final boolean g;

        /* access modifiers changed from: public */
        b(boolean z, boolean z2) {
            this.f = z;
            this.g = z2;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(k kVar, l0 l0Var, h hVar, d dVar, b.a aVar, m0 m0Var) {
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
            this.I = null;
        } else {
            Z(4);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 12 || i == 17 || i == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 12 || i == 17 || i == 20) ? 2 : 3)];
        switch (i) {
            case 1:
            case 6:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 14:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 16:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "typeParameters";
                break;
            case 10:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
                objArr[0] = "visibility";
                break;
            case 12:
            case 17:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 18:
                objArr[0] = "enhancedValueParametersData";
                break;
            case 19:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 12) {
            objArr[1] = "initialize";
        } else if (i == 17) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
                objArr[2] = "initialize";
                break;
            case 12:
            case 17:
            case 20:
                break;
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 18:
            case 19:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 12 || i == 17 || i == 20) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // n0.a.a.a.u0.d.a.a0.b
    public b F(d0 d0Var, List list, d0 d0Var2, l lVar) {
        i0 i0Var;
        if (d0Var2 != null) {
            List<w0> M = m0.k.a.a.M(list, j(), this);
            if (d0Var == null) {
                i0Var = null;
            } else {
                Objects.requireNonNull(h.c);
                i0Var = m0.k.a.a.U(this, d0Var, h.a.a);
            }
            s.c cVar = (s.c) w();
            cVar.h(M);
            cVar.s(d0Var2);
            cVar.h = i0Var;
            cVar.o = true;
            cVar.n = true;
            f fVar = (f) cVar.g();
            if (lVar != null) {
                fVar.X0(lVar.f, lVar.g);
            }
            if (fVar != null) {
                return fVar;
            }
            Z(20);
            throw null;
        }
        Z(19);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.c1.s, n0.a.a.a.u0.b.c1.j0
    public s J0(k kVar, n0.a.a.a.u0.b.s sVar, b.a aVar, d dVar, h hVar, m0 m0Var) {
        if (kVar == null) {
            Z(13);
            throw null;
        } else if (aVar == null) {
            Z(14);
            throw null;
        } else if (hVar == null) {
            Z(15);
            throw null;
        } else if (m0Var != null) {
            l0 l0Var = (l0) sVar;
            if (dVar == null) {
                dVar = d();
            }
            f fVar = new f(kVar, l0Var, hVar, dVar, aVar, m0Var);
            b bVar = this.I;
            fVar.g1(bVar.f, bVar.g);
            return fVar;
        } else {
            Z(16);
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.c1.s, n0.a.a.a.u0.b.a
    public boolean Y() {
        return this.I.g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004b, code lost:
        if (r3.b.a(r4) == false) goto L_0x005c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0060 A[SYNTHETIC] */
    @Override // n0.a.a.a.u0.b.c1.j0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public n0.a.a.a.u0.b.c1.j0 f1(n0.a.a.a.u0.b.i0 r2, n0.a.a.a.u0.b.i0 r3, java.util.List<? extends n0.a.a.a.u0.b.r0> r4, java.util.List<n0.a.a.a.u0.b.w0> r5, n0.a.a.a.u0.m.d0 r6, n0.a.a.a.u0.b.v r7, n0.a.a.a.u0.b.z0 r8, java.util.Map<? extends n0.a.a.a.u0.b.a.AbstractC0123a<?>, ?> r9) {
        /*
        // Method dump skipped, instructions count: 163
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.a0.f.f1(n0.a.a.a.u0.b.i0, n0.a.a.a.u0.b.i0, java.util.List, java.util.List, n0.a.a.a.u0.m.d0, n0.a.a.a.u0.b.v, n0.a.a.a.u0.b.z0, java.util.Map):n0.a.a.a.u0.b.c1.j0");
    }

    public void g1(boolean z, boolean z2) {
        this.I = z ? z2 ? b.STABLE_SYNTHESIZED : b.STABLE_DECLARED : z2 ? b.NON_STABLE_SYNTHESIZED : b.NON_STABLE_DECLARED;
    }
}
