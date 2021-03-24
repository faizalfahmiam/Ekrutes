package n0.a.a.a.u0.e.a0.b;

import java.util.Arrays;
import n0.a.a.a.u0.e.z.a;
import n0.v.e;
import n0.z.c.i;

public final class f extends a {
    public static final f g = new f(1, 1, 16);
    public final boolean f;

    static {
        int[] iArr = new int[0];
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
                n0.v.f.V(new e(copyOf).subList(3, copyOf.length));
                return;
            }
            return;
        }
        i.f("numbers");
        throw null;
    }

    public f(int... iArr) {
        this(iArr, false);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        if (iArr != null) {
            this.f = z;
            return;
        }
        i.f("versionArray");
        throw null;
    }

    public boolean b() {
        boolean z;
        int i = this.a;
        if (i == 1 && this.b == 0) {
            return false;
        }
        if (this.f) {
            z = a(g);
        } else {
            z = i == 1 && this.b <= 4;
        }
        if (z) {
            return true;
        }
        return false;
    }
}
