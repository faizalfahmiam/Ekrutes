package a1.l0.d;

import a1.d0;
import a1.g0;
import p0.z.c.i;

public final class d {
    public final d0 a;
    public final g0 b;

    public d(d0 d0Var, g0 g0Var) {
        this.a = d0Var;
        this.b = g0Var;
    }

    public static final boolean a(g0 g0Var, d0 d0Var) {
        if (g0Var == null) {
            i.f("response");
            throw null;
        } else if (d0Var != null) {
            int i = g0Var.j;
            if (!(i == 200 || i == 410 || i == 414 || i == 501 || i == 203 || i == 204)) {
                if (i != 307) {
                    if (!(i == 308 || i == 404 || i == 405)) {
                        switch (i) {
                            case 300:
                            case 301:
                                break;
                            case 302:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (g0.f(g0Var, "Expires", null, 2) == null && g0Var.a().c == -1 && !g0Var.a().f && !g0Var.a().e) {
                    return false;
                }
            }
            if (g0Var.a().b || d0Var.a().b) {
                return false;
            }
            return true;
        } else {
            i.f("request");
            throw null;
        }
    }
}
