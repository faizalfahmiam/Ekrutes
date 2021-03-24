package n0.a.a.a.u0.j.w;

import java.util.ArrayList;
import m0.b.a.a.a;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.j.j;
import n0.a.a.a.u0.j.l;
import n0.z.c.i;

public final class f extends j {
    public final /* synthetic */ e a;
    public final /* synthetic */ ArrayList b;

    public f(e eVar, ArrayList arrayList) {
        this.a = eVar;
        this.b = arrayList;
    }

    @Override // n0.a.a.a.u0.j.k
    public void a(b bVar) {
        if (bVar != null) {
            l.r(bVar, null);
            this.b.add(bVar);
            return;
        }
        i.f("fakeOverride");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.j
    public void d(b bVar, b bVar2) {
        StringBuilder s = a.s("Conflict in scope of ");
        s.append(this.a.c);
        s.append(": ");
        s.append(bVar);
        s.append(" vs ");
        s.append(bVar2);
        throw new IllegalStateException(s.toString().toString());
    }
}
