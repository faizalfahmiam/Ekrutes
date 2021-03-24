package androidx.lifecycle;

import u0.o.a;
import u0.o.e;
import u0.o.h;
import u0.o.j;

public class ReflectiveGenericLifecycleObserver implements h {
    public final Object a;
    public final a.C0239a b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.b = a.c.b(obj.getClass());
    }

    @Override // u0.o.h
    public void d(j jVar, e.a aVar) {
        a.C0239a aVar2 = this.b;
        Object obj = this.a;
        a.C0239a.a(aVar2.a.get(aVar), jVar, aVar, obj);
        a.C0239a.a(aVar2.a.get(e.a.ON_ANY), jVar, aVar, obj);
    }
}
