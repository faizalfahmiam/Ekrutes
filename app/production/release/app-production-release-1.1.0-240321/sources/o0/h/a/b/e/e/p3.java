package o0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.Objects;

public final class p3 implements l7 {
    public final n3 a;

    public p3(n3 n3Var) {
        Charset charset = j4.a;
        this.a = n3Var;
        n3Var.a = this;
    }

    public final void a(int i, double d) {
        n3 n3Var = this.a;
        Objects.requireNonNull(n3Var);
        n3Var.z(i, Double.doubleToRawLongBits(d));
    }

    public final void b(int i, float f) {
        n3 n3Var = this.a;
        Objects.requireNonNull(n3Var);
        n3Var.G(i, Float.floatToRawIntBits(f));
    }

    public final void c(int i, Object obj) {
        if (obj instanceof g3) {
            this.a.t(i, (g3) obj);
        } else {
            this.a.i(i, (o5) obj);
        }
    }

    public final void d(int i, Object obj, f6 f6Var) {
        this.a.j(i, (o5) obj, f6Var);
    }

    public final void e(int i, Object obj, f6 f6Var) {
        n3 n3Var = this.a;
        n3Var.f(i, 3);
        f6Var.h((o5) obj, n3Var.a);
        n3Var.f(i, 4);
    }

    public final void f(int i, long j) {
        this.a.g(i, n3.R(j));
    }

    public final void g(int i, int i2) {
        this.a.y(i, n3.V(i2));
    }
}
