package androidx.lifecycle;

import s0.o.c;
import s0.o.e;
import s0.o.h;
import s0.o.j;

public class FullLifecycleObserverAdapter implements h {
    public final c a;
    public final h b;

    public FullLifecycleObserverAdapter(c cVar, h hVar) {
        this.a = cVar;
        this.b = hVar;
    }

    @Override // s0.o.h
    public void d(j jVar, e.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                this.a.c(jVar);
                break;
            case 1:
                this.a.f(jVar);
                break;
            case 2:
                this.a.a(jVar);
                break;
            case 3:
                this.a.e(jVar);
                break;
            case 4:
                this.a.h(jVar);
                break;
            case 5:
                this.a.b(jVar);
                break;
            case 6:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.d(jVar, aVar);
        }
    }
}
