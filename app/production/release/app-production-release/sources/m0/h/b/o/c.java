package m0.h.b.o;

import m0.h.b.o.o.a;
import m0.h.b.o.o.d;

public final /* synthetic */ class c implements Runnable {
    public final f f;
    public final boolean g;

    public c(f fVar, boolean z) {
        this.f = fVar;
        this.g = z;
    }

    public void run() {
        f fVar = this.f;
        boolean z = this.g;
        Object obj = f.l;
        d g2 = fVar.g();
        if (z) {
            a.b bVar = (a.b) g2.j();
            bVar.c = null;
            g2 = bVar.a();
        }
        fVar.m(g2);
        fVar.i.execute(new e(fVar, z));
    }
}
