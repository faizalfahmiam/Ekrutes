package o0.h.a.c.m;

import android.view.View;

public class l implements View.OnClickListener {
    public final /* synthetic */ v f;
    public final /* synthetic */ g g;

    public l(g gVar, v vVar) {
        this.g = gVar;
        this.f = vVar;
    }

    public void onClick(View view) {
        int k1 = this.g.t0().k1() + 1;
        if (k1 < this.g.g0.getAdapter().c()) {
            this.g.v0(this.f.l(k1));
        }
    }
}
