package o0.h.a.a.j.s.i;

import java.util.Objects;

public final class g implements Object<d> {
    public static final g a = new g();

    public Object get() {
        d dVar = d.a;
        Objects.requireNonNull(dVar, "Cannot return null from a non-@Nullable @Provides method");
        return dVar;
    }
}
