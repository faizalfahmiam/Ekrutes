package p0.a.a.a.u0.m;

import p0.a.a.a.u0.m.l1.f;

public class a1 extends z0 {
    public final j1 a;
    public final d0 b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a1(d0 d0Var) {
        this(j1.INVARIANT, d0Var);
        if (d0Var != null) {
        } else {
            e(2);
            throw null;
        }
    }

    public a1(j1 j1Var, d0 d0Var) {
        if (j1Var == null) {
            e(0);
            throw null;
        } else if (d0Var != null) {
            this.a = j1Var;
            this.b = d0Var;
        } else {
            e(1);
            throw null;
        }
    }

    public static /* synthetic */ void e(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 3 || i == 4) ? 2 : 3)];
        if (i == 1 || i == 2) {
            objArr[0] = "type";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else if (i != 5) {
            objArr[0] = "projection";
        } else {
            objArr[0] = "kotlinTypeRefiner";
        }
        if (i == 3) {
            objArr[1] = "getProjectionKind";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (!(i == 3 || i == 4)) {
            if (i != 5) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String format = String.format(str, objArr);
        if (i == 3 || i == 4) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // p0.a.a.a.u0.m.y0
    public y0 a(f fVar) {
        return new a1(this.a, fVar.g(this.b));
    }

    @Override // p0.a.a.a.u0.m.y0
    public d0 b() {
        d0 d0Var = this.b;
        if (d0Var != null) {
            return d0Var;
        }
        e(4);
        throw null;
    }

    @Override // p0.a.a.a.u0.m.y0
    public j1 c() {
        j1 j1Var = this.a;
        if (j1Var != null) {
            return j1Var;
        }
        e(3);
        throw null;
    }

    @Override // p0.a.a.a.u0.m.y0
    public boolean d() {
        return false;
    }
}
