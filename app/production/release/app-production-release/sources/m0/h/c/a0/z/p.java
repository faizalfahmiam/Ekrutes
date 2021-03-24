package m0.h.c.a0.z;

import m0.h.c.b0.a;
import m0.h.c.i;
import m0.h.c.x;
import m0.h.c.y;

public class p implements y {
    public final /* synthetic */ Class f;
    public final /* synthetic */ x g;

    public p(Class cls, x xVar) {
        this.f = cls;
        this.g = xVar;
    }

    @Override // m0.h.c.y
    public <T> x<T> b(i iVar, a<T> aVar) {
        if (aVar.a == this.f) {
            return this.g;
        }
        return null;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Factory[type=");
        s.append(this.f.getName());
        s.append(",adapter=");
        s.append(this.g);
        s.append("]");
        return s.toString();
    }
}
