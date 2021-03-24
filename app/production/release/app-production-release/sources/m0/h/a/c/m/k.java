package m0.h.a.c.m;

import android.view.View;
import m0.h.a.c.m.g;

public class k implements View.OnClickListener {
    public final /* synthetic */ g f;

    public k(g gVar) {
        this.f = gVar;
    }

    public void onClick(View view) {
        g gVar = this.f;
        g.e eVar = g.e.DAY;
        g.e eVar2 = gVar.d0;
        g.e eVar3 = g.e.YEAR;
        if (eVar2 == eVar3) {
            gVar.w0(eVar);
        } else if (eVar2 == eVar) {
            gVar.w0(eVar3);
        }
    }
}
