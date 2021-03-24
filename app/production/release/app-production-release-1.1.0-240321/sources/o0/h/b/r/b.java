package o0.h.b.r;

import java.util.Set;
import o0.h.b.g.e;
import o0.h.b.g.f;

public final /* synthetic */ class b implements f {
    public static final b a = new b();

    @Override // o0.h.b.g.f
    public Object a(e eVar) {
        Set b = eVar.b(e.class);
        d dVar = d.b;
        if (dVar == null) {
            synchronized (d.class) {
                dVar = d.b;
                if (dVar == null) {
                    dVar = new d();
                    d.b = dVar;
                }
            }
        }
        return new c(b, dVar);
    }
}
