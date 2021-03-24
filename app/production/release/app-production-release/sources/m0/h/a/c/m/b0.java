package m0.h.a.c.m;

import android.view.View;
import m0.h.a.c.m.g;

public class b0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ c0 g;

    public b0(c0 c0Var, int i) {
        this.g = c0Var;
        this.f = i;
    }

    public void onClick(View view) {
        s w = s.w(this.f, this.g.c.c0.h);
        a aVar = this.g.c.b0;
        if (w.compareTo(aVar.f) < 0) {
            w = aVar.f;
        } else if (w.compareTo(aVar.g) > 0) {
            w = aVar.g;
        }
        this.g.c.v0(w);
        this.g.c.w0(g.e.DAY);
    }
}
