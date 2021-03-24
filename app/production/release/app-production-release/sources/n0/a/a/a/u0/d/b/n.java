package n0.a.a.a.u0.d.b;

import m0.b.a.a.a;
import n0.a.a.a.u0.b.n0;
import n0.a.a.a.u0.k.b.g0.f;
import n0.a.a.a.u0.k.b.r;
import n0.z.c.i;

public final class n implements f {
    public final l b;

    public n(l lVar, r<n0.a.a.a.u0.e.a0.b.f> rVar, boolean z) {
        this.b = lVar;
    }

    @Override // n0.a.a.a.u0.b.m0
    public n0 a() {
        n0 n0Var = n0.a;
        i.b(n0Var, "SourceFile.NO_SOURCE_FILE");
        return n0Var;
    }

    @Override // n0.a.a.a.u0.k.b.g0.f
    public String c() {
        StringBuilder s = a.s("Class '");
        s.append(this.b.c().b().b());
        s.append('\'');
        return s.toString();
    }

    public String toString() {
        return n.class.getSimpleName() + ": " + this.b;
    }
}
