package p0.a.a.a.u0.n;

import java.util.List;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.j.u.b;

public final class i implements b {
    public static final i a = new i();

    @Override // p0.a.a.a.u0.n.b
    public String a(s sVar) {
        if (!b(sVar)) {
            return "should not have varargs or parameters with default values";
        }
        return null;
    }

    @Override // p0.a.a.a.u0.n.b
    public boolean b(s sVar) {
        boolean z;
        List<w0> j = sVar.j();
        p0.z.c.i.b(j, "functionDescriptor.valueParameters");
        if (j.isEmpty()) {
            return true;
        }
        for (T t : j) {
            p0.z.c.i.b(t, "it");
            if (b.a(t) || t.P() != null) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }
}
