package b1;

import java.util.Objects;

public class l extends RuntimeException {
    public final int f;
    public final transient a0<?> g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(a0<?> a0Var) {
        super("HTTP " + a0Var.a.j + " " + a0Var.a.i);
        Objects.requireNonNull(a0Var, "response == null");
        this.f = a0Var.a.j;
        this.g = a0Var;
    }
}
