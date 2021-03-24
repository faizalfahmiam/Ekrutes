package u0.b.c;

import android.view.View;
import u0.h.j.j;
import u0.h.j.u;

public class l implements j {
    public final /* synthetic */ k a;

    public l(k kVar) {
        this.a = kVar;
    }

    @Override // u0.h.j.j
    public u a(View view, u uVar) {
        int d = uVar.d();
        int Y = this.a.Y(uVar, null);
        if (d != Y) {
            uVar = uVar.h(uVar.b(), Y, uVar.c(), uVar.a());
        }
        return u0.h.j.l.l(view, uVar);
    }
}
