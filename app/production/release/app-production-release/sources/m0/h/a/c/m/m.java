package m0.h.a.c.m;

import android.view.View;

public class m implements View.OnClickListener {
    public final /* synthetic */ v f;
    public final /* synthetic */ g g;

    public m(g gVar, v vVar) {
        this.g = gVar;
        this.f = vVar;
    }

    public void onClick(View view) {
        int m1 = this.g.t0().m1() - 1;
        if (m1 >= 0) {
            this.g.v0(this.f.l(m1));
        }
    }
}
