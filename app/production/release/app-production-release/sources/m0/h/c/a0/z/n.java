package m0.h.c.a0.z;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import m0.h.c.a0.z.j;
import m0.h.c.c0.a;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.x;

public final class n<T> extends x<T> {
    public final i a;
    public final x<T> b;
    public final Type c;

    public n(i iVar, x<T> xVar, Type type) {
        this.a = iVar;
        this.b = xVar;
        this.c = type;
    }

    @Override // m0.h.c.x
    public T a(a aVar) {
        return this.b.a(aVar);
    }

    @Override // m0.h.c.x
    public void b(c cVar, T t) {
        x<T> xVar = this.b;
        Type type = this.c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.c) {
            xVar = this.a.b(new m0.h.c.b0.a<>(type));
            if (xVar instanceof j.a) {
                x<T> xVar2 = this.b;
                if (!(xVar2 instanceof j.a)) {
                    xVar = xVar2;
                }
            }
        }
        xVar.b(cVar, t);
    }
}
