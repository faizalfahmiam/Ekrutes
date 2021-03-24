package b1;

import javax.annotation.Nullable;
import y0.g0;
import y0.h0;

public final class a0<T> {
    public final g0 a;
    @Nullable
    public final T b;
    @Nullable
    public final h0 c;

    public a0(g0 g0Var, @Nullable T t, @Nullable h0 h0Var) {
        this.a = g0Var;
        this.b = t;
        this.c = h0Var;
    }

    public static <T> a0<T> b(@Nullable T t, g0 g0Var) {
        if (g0Var.g()) {
            return new a0<>(g0Var, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public boolean a() {
        return this.a.g();
    }

    public String toString() {
        return this.a.toString();
    }
}
