package u0.h.g;

import android.os.Handler;
import u0.h.c.c.g;
import u0.h.g.e;
import u0.h.g.f;

public class c implements f.c<e.d> {
    public final /* synthetic */ g a;
    public final /* synthetic */ Handler b;

    public c(g gVar, Handler handler) {
        this.a = gVar;
        this.b = handler;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.h.g.f.c
    public void a(e.d dVar) {
        g gVar;
        int i;
        e.d dVar2 = dVar;
        if (dVar2 == null) {
            gVar = this.a;
            i = 1;
        } else {
            i = dVar2.b;
            if (i == 0) {
                this.a.b(dVar2.a, this.b);
                return;
            }
            gVar = this.a;
        }
        gVar.a(i, this.b);
    }
}
