package androidx.lifecycle;

import u0.o.d;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.n;

public class CompositeGeneratedAdaptersObserver implements h {
    public final d[] a;

    public CompositeGeneratedAdaptersObserver(d[] dVarArr) {
        this.a = dVarArr;
    }

    @Override // u0.o.h
    public void d(j jVar, e.a aVar) {
        n nVar = new n();
        for (d dVar : this.a) {
            dVar.a(jVar, aVar, false, nVar);
        }
        for (d dVar2 : this.a) {
            dVar2.a(jVar, aVar, true, nVar);
        }
    }
}
