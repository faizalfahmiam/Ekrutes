package o0.h.c.a0.z;

import o0.h.c.b0.a;
import o0.h.c.i;
import o0.h.c.x;
import o0.h.c.y;

public class q implements y {
    public final /* synthetic */ Class f;
    public final /* synthetic */ Class g;
    public final /* synthetic */ x h;

    public q(Class cls, Class cls2, x xVar) {
        this.f = cls;
        this.g = cls2;
        this.h = xVar;
    }

    @Override // o0.h.c.y
    public <T> x<T> b(i iVar, a<T> aVar) {
        Class<? super T> cls = aVar.a;
        if (cls == this.f || cls == this.g) {
            return this.h;
        }
        return null;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Factory[type=");
        s.append(this.g.getName());
        s.append("+");
        s.append(this.f.getName());
        s.append(",adapter=");
        s.append(this.h);
        s.append("]");
        return s.toString();
    }
}
