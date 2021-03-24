package n0.a.a.a.u0.j;

import n0.a.a.a.u0.b.b;
import n0.z.c.i;

public abstract class j extends k {
    @Override // n0.a.a.a.u0.j.k
    public void b(b bVar, b bVar2) {
        if (bVar == null) {
            i.f("first");
            throw null;
        } else if (bVar2 != null) {
            d(bVar, bVar2);
        } else {
            i.f("second");
            throw null;
        }
    }

    public abstract void d(b bVar, b bVar2);
}
