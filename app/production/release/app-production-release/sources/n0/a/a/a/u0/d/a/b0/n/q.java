package n0.a.a.a.u0.d.a.b0.n;

import java.util.Collection;
import java.util.Set;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.o.b;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;

public final class q extends b<e, t> {
    public final /* synthetic */ e a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ l c;

    public q(e eVar, Set set, l lVar) {
        this.a = eVar;
        this.b = set;
        this.c = lVar;
    }

    @Override // n0.a.a.a.u0.o.d
    public Object a() {
        return t.a;
    }

    @Override // n0.a.a.a.u0.o.d
    public boolean c(Object obj) {
        e eVar = (e) obj;
        if (eVar == null) {
            i.f("current");
            throw null;
        } else if (eVar == this.a) {
            return true;
        } else {
            n0.a.a.a.u0.j.w.i x02 = eVar.x0();
            i.b(x02, "current.staticScope");
            if (!(x02 instanceof r)) {
                return true;
            }
            this.b.addAll((Collection) this.c.i(x02));
            return false;
        }
    }
}
