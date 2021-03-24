package a1.l0.f;

import a1.j0;
import java.util.LinkedHashSet;
import java.util.Set;

public final class i {
    public final Set<j0> a = new LinkedHashSet();

    public final synchronized void a(j0 j0Var) {
        if (j0Var != null) {
            this.a.remove(j0Var);
        } else {
            p0.z.c.i.f("route");
            throw null;
        }
    }
}
