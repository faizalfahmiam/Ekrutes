package n0.a.a.a.u0.d.b;

import java.util.Collection;
import m0.b.a.a.a;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.m.d0;
import n0.v.f;
import n0.z.c.i;

public final class t implements s<h> {
    public static final t a = new t();

    @Override // n0.a.a.a.u0.d.b.s
    public String a(e eVar) {
        return null;
    }

    @Override // n0.a.a.a.u0.d.b.s
    public d0 b(d0 d0Var) {
        return null;
    }

    @Override // n0.a.a.a.u0.d.b.s
    public boolean c() {
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.a.a.a.u0.d.b.s
    public h d(e eVar) {
        return null;
    }

    @Override // n0.a.a.a.u0.d.b.s
    public String e(e eVar) {
        return null;
    }

    @Override // n0.a.a.a.u0.d.b.s
    public void f(d0 d0Var, e eVar) {
    }

    @Override // n0.a.a.a.u0.d.b.s
    public d0 g(Collection<? extends d0> collection) {
        if (collection != null) {
            StringBuilder s = a.s("There should be no intersection type in existing descriptors, but found: ");
            s.append(f.x(collection, null, null, null, 0, null, null, 63));
            throw new AssertionError(s.toString());
        }
        i.f("types");
        throw null;
    }
}
