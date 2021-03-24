package m0.h.a.b.f.b;

import android.text.TextUtils;
import java.util.Objects;

public final class n5 implements Runnable {
    public final /* synthetic */ n f;
    public final /* synthetic */ w9 g;
    public final /* synthetic */ g5 h;

    public n5(g5 g5Var, n nVar, w9 w9Var) {
        this.h = g5Var;
        this.f = nVar;
        this.g = w9Var;
    }

    public final void run() {
        m mVar;
        g5 g5Var = this.h;
        n nVar = this.f;
        w9 w9Var = this.g;
        Objects.requireNonNull(g5Var);
        boolean z = false;
        if (!(!"_cmp".equals(nVar.f) || (mVar = nVar.g) == null || mVar.f.size() == 0)) {
            String string = nVar.g.f.getString("_cis");
            if (!TextUtils.isEmpty(string) && (("referrer broadcast".equals(string) || "referrer API".equals(string)) && g5Var.a.i.g.s(w9Var.f, p.S))) {
                z = true;
            }
        }
        if (z) {
            g5Var.a.j().l.b("Event has been filtered ", nVar.toString());
            nVar = new n("_cmpx", nVar.g, nVar.h, nVar.i);
        }
        this.h.a.L();
        this.h.a.l(nVar, this.g);
    }
}
