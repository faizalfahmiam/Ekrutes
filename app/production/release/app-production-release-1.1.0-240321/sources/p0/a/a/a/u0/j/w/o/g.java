package p0.a.a.a.u0.j.w.o;

import o0.b.a.a.a;
import p0.a.a.a.u0.m.d0;

public class g extends a {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(d0 d0Var) {
        super(d0Var, null);
        if (d0Var == null) {
            c(0);
            throw null;
        } else if (d0Var != null) {
        } else {
            c(1);
            throw null;
        }
    }

    public static /* synthetic */ void c(int i) {
        Object[] objArr = new Object[3];
        if (i != 2) {
            objArr[0] = "type";
        } else {
            objArr[0] = "newType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (i != 2) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "replaceType";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public String toString() {
        StringBuilder s = a.s("{Transient} : ");
        s.append(b());
        return s.toString();
    }
}
