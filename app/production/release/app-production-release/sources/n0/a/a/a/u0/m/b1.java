package n0.a.a.a.u0.m;

import n0.a.a.a.u0.b.a1.h;
import n0.z.c.i;

public abstract class b1 {
    public static final b1 a = new a();

    public static final class a extends b1 {
        @Override // n0.a.a.a.u0.m.b1
        public y0 e(d0 d0Var) {
            return null;
        }

        @Override // n0.a.a.a.u0.m.b1
        public boolean f() {
            return true;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public final d1 c() {
        d1 e = d1.e(this);
        i.b(e, "TypeSubstitutor.create(this)");
        return e;
    }

    public h d(h hVar) {
        if (hVar != null) {
            return hVar;
        }
        i.f("annotations");
        throw null;
    }

    public abstract y0 e(d0 d0Var);

    public boolean f() {
        return false;
    }

    public d0 g(d0 d0Var, j1 j1Var) {
        if (d0Var == null) {
            i.f("topLevelType");
            throw null;
        } else if (j1Var != null) {
            return d0Var;
        } else {
            i.f("position");
            throw null;
        }
    }
}
