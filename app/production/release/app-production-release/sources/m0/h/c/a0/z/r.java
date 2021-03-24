package m0.h.c.a0.z;

import m0.h.c.b0.a;
import m0.h.c.i;
import m0.h.c.x;
import m0.h.c.y;

public class r implements y {
    public final /* synthetic */ Class f;
    public final /* synthetic */ Class g;
    public final /* synthetic */ x h;

    public r(Class cls, Class cls2, x xVar) {
        this.f = cls;
        this.g = cls2;
        this.h = xVar;
    }

    @Override // m0.h.c.y
    public <T> x<T> b(i iVar, a<T> aVar) {
        Class<? super T> cls = aVar.a;
        if (cls == this.f || cls == this.g) {
            return this.h;
        }
        return null;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Factory[type=");
        s.append(this.f.getName());
        s.append("+");
        s.append(this.g.getName());
        s.append(",adapter=");
        s.append(this.h);
        s.append("]");
        return s.toString();
    }
}
