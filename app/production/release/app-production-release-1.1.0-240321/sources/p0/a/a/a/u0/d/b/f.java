package p0.a.a.a.u0.d.b;

import p0.a.a.a.u0.e.a0.a;
import p0.a.a.a.u0.k.b.q;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.w;
import p0.z.c.i;

public final class f implements q {
    public static final f a = new f();

    @Override // p0.a.a.a.u0.k.b.q
    public d0 a(p0.a.a.a.u0.e.q qVar, String str, k0 k0Var, k0 k0Var2) {
        if (str == null) {
            i.f("flexibleId");
            throw null;
        } else if (!(!i.a(str, "kotlin.jvm.PlatformType"))) {
            return qVar.m(a.g) ? new p0.a.a.a.u0.d.a.b0.o.i(k0Var, k0Var2) : e0.b(k0Var, k0Var2);
        } else {
            k0 d = w.d("Error java flexible type with id: " + str + ". (" + k0Var + ".." + k0Var2 + ')');
            i.b(d, "ErrorUtils.createErrorTy…owerBound..$upperBound)\")");
            return d;
        }
    }
}
