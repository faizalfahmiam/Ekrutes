package o0.h.c;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;
import o0.h.c.c0.a;
import o0.h.c.c0.c;

public class h extends x<AtomicLongArray> {
    public final /* synthetic */ x a;

    public h(x xVar) {
        this.a = xVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // o0.h.c.x
    public AtomicLongArray a(a aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.N()) {
            arrayList.add(Long.valueOf(((Number) this.a.a(aVar)).longValue()));
        }
        aVar.i();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [o0.h.c.c0.c, java.lang.Object] */
    @Override // o0.h.c.x
    public void b(c cVar, AtomicLongArray atomicLongArray) {
        AtomicLongArray atomicLongArray2 = atomicLongArray;
        cVar.f();
        int length = atomicLongArray2.length();
        for (int i = 0; i < length; i++) {
            this.a.b(cVar, Long.valueOf(atomicLongArray2.get(i)));
        }
        cVar.i();
    }
}
