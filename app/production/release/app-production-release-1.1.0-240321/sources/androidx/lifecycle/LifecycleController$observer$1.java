package androidx.lifecycle;

import p0.i;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;

@i(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lu0/o/j;", "source", "Lu0/o/e$a;", "<anonymous parameter 1>", "Lp0/t;", "d", "(Lu0/o/j;Lu0/o/e$a;)V"}, mv = {1, 4, 0})
public final class LifecycleController$observer$1 implements h {
    @Override // u0.o.h
    public final void d(j jVar, e.a aVar) {
        if (jVar == null) {
            p0.z.c.i.f("source");
            throw null;
        } else if (aVar != null) {
            e a = jVar.a();
            p0.z.c.i.b(a, "source.lifecycle");
            if (((k) a).b == e.b.DESTROYED) {
                throw null;
            }
            e a2 = jVar.a();
            p0.z.c.i.b(a2, "source.lifecycle");
            k kVar = (k) a2;
            throw null;
        } else {
            p0.z.c.i.f("<anonymous parameter 1>");
            throw null;
        }
    }
}
