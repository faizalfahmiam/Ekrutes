package p0.a.a.a.u0.j;

import java.util.Collection;
import p0.a.a.a.u0.b.b;
import p0.z.c.i;

public abstract class k {
    public abstract void a(b bVar);

    public abstract void b(b bVar, b bVar2);

    public void c(b bVar, Collection<? extends b> collection) {
        if (bVar == null) {
            i.f("member");
            throw null;
        } else if (collection != null) {
            bVar.r0(collection);
        } else {
            i.f("overridden");
            throw null;
        }
    }
}
