package n0.a.a.a.u0.e.a0.b;

import java.util.Arrays;
import n0.a.a.a.u0.e.z.a;
import n0.v.e;
import n0.v.f;
import n0.z.c.i;

public final class c extends a {
    public static final c f = new c(new int[0]);

    static {
        int[] iArr = {1, 0, 3};
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        if (copyOf != null) {
            Integer Q0 = m0.k.a.a.Q0(copyOf, 0);
            if (Q0 != null) {
                Q0.intValue();
            }
            Integer Q02 = m0.k.a.a.Q0(copyOf, 1);
            if (Q02 != null) {
                Q02.intValue();
            }
            Integer Q03 = m0.k.a.a.Q0(copyOf, 2);
            if (Q03 != null) {
                Q03.intValue();
            }
            if (copyOf.length > 3) {
                f.V(new e(copyOf).subList(3, copyOf.length));
            }
            return;
        }
        i.f("numbers");
        throw null;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(int... iArr) {
        super(Arrays.copyOf(iArr, iArr.length));
        if (iArr != null) {
        } else {
            i.f("numbers");
            throw null;
        }
    }
}
