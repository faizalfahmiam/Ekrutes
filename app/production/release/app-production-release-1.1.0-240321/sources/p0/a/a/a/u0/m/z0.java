package p0.a.a.a.u0.m;

public abstract class z0 implements y0 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return d() == y0Var.d() && c() == y0Var.c() && b().equals(y0Var.b());
    }

    public int hashCode() {
        int hashCode = c().hashCode() * 31;
        if (f1.p(b())) {
            return hashCode + 19;
        }
        return hashCode + (d() ? 17 : b().hashCode());
    }

    public String toString() {
        if (d()) {
            return "*";
        }
        if (c() == j1.INVARIANT) {
            return b().toString();
        }
        return c() + " " + b();
    }
}
