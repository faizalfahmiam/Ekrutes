package androidx.lifecycle;

import s0.o.a;
import s0.o.e;
import s0.o.h;
import s0.o.j;

public class ReflectiveGenericLifecycleObserver implements h {
    public final Object a;
    public final a.C0225a b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.b = a.c.b(obj.getClass());
    }

    @Override // s0.o.h
    public void d(j jVar, e.a aVar) {
        a.C0225a aVar2 = this.b;
        Object obj = this.a;
        a.C0225a.a(aVar2.a.get(aVar), jVar, aVar, obj);
        a.C0225a.a(aVar2.a.get(e.a.ON_ANY), jVar, aVar, obj);
    }
}
