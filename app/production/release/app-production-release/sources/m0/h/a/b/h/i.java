package m0.h.a.b.h;

import java.util.Objects;
import m0.g.a.a.c;

public class i<TResult> {
    public final e0<TResult> a = new e0<>();

    public boolean a(Exception exc) {
        e0<TResult> e0Var = this.a;
        Objects.requireNonNull(e0Var);
        c.i(exc, "Exception must not be null");
        synchronized (e0Var.a) {
            if (e0Var.c) {
                return false;
            }
            e0Var.c = true;
            e0Var.f = exc;
            e0Var.b.a(e0Var);
            return true;
        }
    }

    public boolean b(TResult tresult) {
        e0<TResult> e0Var = this.a;
        synchronized (e0Var.a) {
            if (e0Var.c) {
                return false;
            }
            e0Var.c = true;
            e0Var.e = tresult;
            e0Var.b.a(e0Var);
            return true;
        }
    }
}
