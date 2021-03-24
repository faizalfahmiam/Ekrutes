package n0.a.a.a.u0.b;

import java.util.Map;
import n0.a.a.a.u0.j.w.o.d;
import n0.z.c.i;

public abstract class z0 {
    public final String a;
    public final boolean b;

    public z0(String str, boolean z) {
        if (str != null) {
            this.a = str;
            this.b = z;
            return;
        }
        i.f("name");
        throw null;
    }

    public Integer a(z0 z0Var) {
        int i;
        if (z0Var != null) {
            z0 z0Var2 = y0.a;
            if (this == z0Var) {
                i = 0;
            } else {
                Map<z0, Integer> map = y0.j;
                Integer num = map.get(this);
                Integer num2 = map.get(z0Var);
                if (num == null || num2 == null || num.equals(num2)) {
                    return null;
                }
                i = num.intValue() - num2.intValue();
            }
            return Integer.valueOf(i);
        }
        i.f("visibility");
        throw null;
    }

    public String b() {
        return this.a;
    }

    public abstract boolean c(d dVar, o oVar, k kVar);

    public z0 d() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
