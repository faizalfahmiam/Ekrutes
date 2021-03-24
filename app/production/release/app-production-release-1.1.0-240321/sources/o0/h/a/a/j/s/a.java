package o0.h.a.a.j.s;

import java.util.logging.Logger;
import o0.h.a.a.h;
import o0.h.a.a.j.f;
import o0.h.a.a.j.i;
import o0.h.a.a.j.q.m;

public final /* synthetic */ class a implements Runnable {
    public final c f;
    public final i g;
    public final h h;
    public final f i;

    public a(c cVar, i iVar, h hVar, f fVar) {
        this.f = cVar;
        this.g = iVar;
        this.h = hVar;
        this.i = fVar;
    }

    public void run() {
        c cVar = this.f;
        i iVar = this.g;
        h hVar = this.h;
        f fVar = this.i;
        Logger logger = c.f;
        try {
            m a = cVar.c.a(iVar.b());
            if (a == null) {
                String format = String.format("Transport backend '%s' is not registered", iVar.b());
                c.f.warning(format);
                hVar.a(new IllegalArgumentException(format));
                return;
            }
            cVar.e.a(new b(cVar, iVar, a.a(fVar)));
            hVar.a(null);
        } catch (Exception e) {
            Logger logger2 = c.f;
            StringBuilder s = o0.b.a.a.a.s("Error scheduling event ");
            s.append(e.getMessage());
            logger2.warning(s.toString());
            hVar.a(e);
        }
    }
}
