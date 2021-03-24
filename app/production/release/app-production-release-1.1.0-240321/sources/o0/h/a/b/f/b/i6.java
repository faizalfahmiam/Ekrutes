package o0.h.a.b.f.b;

import android.os.Bundle;
import java.util.Iterator;
import java.util.TreeSet;
import o0.h.a.b.e.e.ca;

public final /* synthetic */ class i6 implements Runnable {
    public final f6 f;
    public final Bundle g;

    public i6(f6 f6Var, Bundle bundle) {
        this.f = f6Var;
        this.g = bundle;
    }

    public final void run() {
        boolean z;
        f6 f6Var = this.f;
        Bundle bundle = this.g;
        if (ca.b() && f6Var.a.g.o(p.N0)) {
            if (bundle == null) {
                f6Var.l().C.b(new Bundle());
                return;
            }
            Bundle a = f6Var.l().C.a();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    f6Var.e();
                    if (s9.T(obj)) {
                        f6Var.e().e0(27, null, null, 0);
                    }
                    f6Var.j().k.c("Invalid default event parameter type. Name, value", str, obj);
                } else if (s9.s0(str)) {
                    f6Var.j().k.b("Invalid default event parameter name. Name", str);
                } else if (obj == null) {
                    a.remove(str);
                } else if (f6Var.e().Y("param", str, 100, obj)) {
                    f6Var.e().H(a, str, obj);
                }
            }
            f6Var.e();
            int t = f6Var.a.g.t();
            if (a.size() <= t) {
                z = false;
            } else {
                Iterator it = new TreeSet(a.keySet()).iterator();
                int i = 0;
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    i++;
                    if (i > t) {
                        a.remove(str2);
                    }
                }
                z = true;
            }
            if (z) {
                f6Var.e().e0(26, null, null, 0);
                f6Var.j().k.a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
            f6Var.l().C.b(a);
            s7 q = f6Var.q();
            q.b();
            q.u();
            q.B(new y7(q, a, q.x(false)));
        }
    }
}
