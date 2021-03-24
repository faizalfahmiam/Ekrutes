package y0.l0.f;

import java.util.LinkedHashSet;
import java.util.Set;
import y0.j0;

public final class i {
    public final Set<j0> a = new LinkedHashSet();

    public final synchronized void a(j0 j0Var) {
        if (j0Var != null) {
            this.a.remove(j0Var);
        } else {
            n0.z.c.i.f("route");
            throw null;
        }
    }
}
