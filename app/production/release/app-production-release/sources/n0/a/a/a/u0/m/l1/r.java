package n0.a.a.a.u0.m.l1;

import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.j.u.b;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.f1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.y0;

public class r {
    public final q a;

    public enum a {
        IN,
        OUT,
        INV,
        STAR;

        public static /* synthetic */ void f(int i) {
            String str = (i == 1 || i == 2 || i == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 1 || i == 2 || i == 3) ? 2 : 3)];
            if (i == 1 || i == 2 || i == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure$EnrichedProjectionKind";
            } else {
                objArr[0] = "variance";
            }
            if (i == 1 || i == 2 || i == 3) {
                objArr[1] = "fromVariance";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure$EnrichedProjectionKind";
            }
            if (!(i == 1 || i == 2 || i == 3)) {
                objArr[2] = "fromVariance";
            }
            String format = String.format(str, objArr);
            if (i == 1 || i == 2 || i == 3) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }
    }

    public r(q qVar) {
        this.a = qVar;
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 7 || i == 10) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 7 || i == 10) ? 2 : 3)];
        switch (i) {
            case 1:
            case 3:
            case 16:
            case 18:
                objArr[0] = "supertype";
                break;
            case 2:
            case 15:
            case 17:
            default:
                objArr[0] = "subtype";
                break;
            case 4:
                objArr[0] = "typeCheckingProcedureCallbacks";
                break;
            case 5:
            case 8:
            case 21:
                objArr[0] = "parameter";
                break;
            case 6:
            case 9:
                objArr[0] = "argument";
                break;
            case 7:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            case 11:
                objArr[0] = "type1";
                break;
            case 12:
                objArr[0] = "type2";
                break;
            case 13:
                objArr[0] = "typeParameter";
                break;
            case 14:
                objArr[0] = "typeArgument";
                break;
            case 19:
                objArr[0] = "subtypeArgumentProjection";
                break;
            case 20:
                objArr[0] = "supertypeArgumentProjection";
                break;
        }
        if (i == 7) {
            objArr[1] = "getOutType";
        } else if (i != 10) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
        } else {
            objArr[1] = "getInType";
        }
        switch (i) {
            case 5:
            case 6:
                objArr[2] = "getOutType";
                break;
            case 7:
            case 10:
                break;
            case 8:
            case 9:
                objArr[2] = "getInType";
                break;
            case 11:
            case 12:
                objArr[2] = "equalTypes";
                break;
            case 13:
            case 14:
                objArr[2] = "getEffectiveProjectionKind";
                break;
            case 15:
            case 16:
                objArr[2] = "isSubtypeOf";
                break;
            case 17:
            case 18:
                objArr[2] = "checkSubtypeForTheSameConstructor";
                break;
            case 19:
            case 20:
            case 21:
                objArr[2] = "capture";
                break;
            default:
                objArr[2] = "findCorrespondingSupertype";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 7 || i == 10) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static n0.a.a.a.u0.m.d0 d(n0.a.a.a.u0.m.d0 r9, n0.a.a.a.u0.m.d0 r10, n0.a.a.a.u0.m.l1.q r11) {
        /*
        // Method dump skipped, instructions count: 312
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.m.l1.r.d(n0.a.a.a.u0.m.d0, n0.a.a.a.u0.m.d0, n0.a.a.a.u0.m.l1.q):n0.a.a.a.u0.m.d0");
    }

    public static a e(r0 r0Var, y0 y0Var) {
        a aVar = a.STAR;
        j1 j1Var = j1.OUT_VARIANCE;
        if (r0Var != null) {
            j1 l0 = r0Var.l0();
            j1 c = y0Var.c();
            if (c == j1.INVARIANT) {
                c = l0;
                l0 = c;
            }
            j1 j1Var2 = j1.IN_VARIANCE;
            if (l0 == j1Var2 && c == j1Var) {
                return aVar;
            }
            if (l0 == j1Var && c == j1Var2) {
                return aVar;
            }
            if (c != null) {
                int ordinal = c.ordinal();
                if (ordinal == 0) {
                    return a.INV;
                }
                if (ordinal == 1) {
                    return a.IN;
                }
                if (ordinal == 2) {
                    return a.OUT;
                }
                throw new IllegalStateException("Unknown variance");
            }
            a.f(0);
            throw null;
        }
        a(13);
        throw null;
    }

    public static d0 f(r0 r0Var, y0 y0Var) {
        j1 c = y0Var.c();
        j1 j1Var = j1.OUT_VARIANCE;
        d0 o = c == j1Var || r0Var.l0() == j1Var ? b.f(r0Var).o() : y0Var.b();
        if (o != null) {
            return o;
        }
        a(10);
        throw null;
    }

    public static d0 g(r0 r0Var, y0 y0Var) {
        j1 c = y0Var.c();
        j1 j1Var = j1.IN_VARIANCE;
        d0 p = c == j1Var || r0Var.l0() == j1Var ? b.f(r0Var).p() : y0Var.b();
        if (p != null) {
            return p;
        }
        a(7);
        throw null;
    }

    public final boolean b(y0 y0Var, y0 y0Var2, r0 r0Var) {
        if (y0Var == null) {
            a(19);
            throw null;
        } else if (y0Var2 == null) {
            a(20);
            throw null;
        } else if (r0Var != null) {
            j1 l0 = r0Var.l0();
            j1 j1Var = j1.INVARIANT;
            if (l0 != j1Var || y0Var.c() == j1Var || y0Var2.c() != j1Var) {
                return false;
            }
            q qVar = this.a;
            d0 b = y0Var2.b();
            Objects.requireNonNull(qVar);
            if (b != null) {
                return false;
            }
            q.a(8);
            throw null;
        } else {
            a(21);
            throw null;
        }
    }

    public boolean c(d0 d0Var, d0 d0Var2) {
        if (d0Var == null) {
            a(11);
            throw null;
        } else if (d0Var2 == null) {
            a(12);
            throw null;
        } else if (d0Var == d0Var2) {
            return true;
        } else {
            if (m0.k.a.a.C1(d0Var)) {
                return m0.k.a.a.C1(d0Var2) ? !m0.k.a.a.A1(d0Var) && !m0.k.a.a.A1(d0Var2) && i(d0Var, d0Var2) && i(d0Var2, d0Var) : h(d0Var2, d0Var);
            }
            if (m0.k.a.a.C1(d0Var2)) {
                return h(d0Var, d0Var2);
            }
            if (d0Var.X0() != d0Var2.X0()) {
                return false;
            }
            if (d0Var.X0()) {
                return this.a.c(f1.i(d0Var), f1.i(d0Var2), this);
            }
            v0 W0 = d0Var.W0();
            v0 W02 = d0Var2.W0();
            if (!this.a.b(W0, W02)) {
                return false;
            }
            List<y0> V0 = d0Var.V0();
            List<y0> V02 = d0Var2.V0();
            if (V0.size() != V02.size()) {
                return false;
            }
            for (int i = 0; i < V0.size(); i++) {
                y0 y0Var = V0.get(i);
                y0 y0Var2 = V02.get(i);
                if (!y0Var.d() || !y0Var2.d()) {
                    r0 r0Var = W0.f().get(i);
                    b(y0Var, y0Var2, r0Var);
                    if (!(e(r0Var, y0Var) == e(W02.f().get(i), y0Var2) && this.a.c(y0Var.b(), y0Var2.b(), this))) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public boolean h(d0 d0Var, d0 d0Var2) {
        return i(m0.k.a.a.o(d0Var2).g, d0Var) && i(d0Var, m0.k.a.a.o(d0Var2).h);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean i(n0.a.a.a.u0.m.d0 r11, n0.a.a.a.u0.m.d0 r12) {
        /*
        // Method dump skipped, instructions count: 395
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.m.l1.r.i(n0.a.a.a.u0.m.d0, n0.a.a.a.u0.m.d0):boolean");
    }
}
