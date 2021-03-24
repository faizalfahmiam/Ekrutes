package p0.a.a.a.u0.m.l1;

import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.l1.d;
import p0.a.a.a.u0.m.v0;

public class e implements d {
    public final r c;

    public static class a extends q {
        public final /* synthetic */ d.a a;

        public a(d.a aVar) {
            this.a = aVar;
        }

        public static /* synthetic */ void a(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "constructor1";
            } else {
                objArr[0] = "constructor2";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeCheckerImpl$1";
            objArr[2] = "assertEqualTypeConstructors";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p0.a.a.a.u0.m.l1.q
        public boolean b(v0 v0Var, v0 v0Var2) {
            if (v0Var == null) {
                a(0);
                throw null;
            } else if (v0Var2 != null) {
                return v0Var.equals(v0Var2) || this.a.a(v0Var, v0Var2);
            } else {
                a(1);
                throw null;
            }
        }
    }

    public e(r rVar) {
        this.c = rVar;
    }

    public static /* synthetic */ void e(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "procedure";
        } else if (i == 2) {
            objArr[0] = "subtype";
        } else if (i == 3) {
            objArr[0] = "supertype";
        } else if (i == 4) {
            objArr[0] = "a";
        } else if (i != 5) {
            objArr[0] = "equalityAxioms";
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeCheckerImpl";
        if (i == 1) {
            objArr[2] = "<init>";
        } else if (i == 2 || i == 3) {
            objArr[2] = "isSubtypeOf";
        } else if (i == 4 || i == 5) {
            objArr[2] = "equalTypes";
        } else {
            objArr[2] = "withAxioms";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static d f(d.a aVar) {
        if (aVar != null) {
            return new e(new r(new a(aVar)));
        }
        e(0);
        throw null;
    }

    @Override // p0.a.a.a.u0.m.l1.d
    public boolean b(d0 d0Var, d0 d0Var2) {
        if (d0Var == null) {
            e(4);
            throw null;
        } else if (d0Var2 != null) {
            return this.c.c(d0Var, d0Var2);
        } else {
            e(5);
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.m.l1.d
    public boolean d(d0 d0Var, d0 d0Var2) {
        if (d0Var == null) {
            e(2);
            throw null;
        } else if (d0Var2 != null) {
            return this.c.i(d0Var, d0Var2);
        } else {
            e(3);
            throw null;
        }
    }
}
