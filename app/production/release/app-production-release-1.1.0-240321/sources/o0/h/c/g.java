package o0.h.c;

import java.util.concurrent.atomic.AtomicLong;
import o0.h.c.c0.a;
import o0.h.c.c0.c;

public class g extends x<AtomicLong> {
    public final /* synthetic */ x a;

    public g(x xVar) {
        this.a = xVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // o0.h.c.x
    public AtomicLong a(a aVar) {
        return new AtomicLong(((Number) this.a.a(aVar)).longValue());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [o0.h.c.c0.c, java.lang.Object] */
    @Override // o0.h.c.x
    public void b(c cVar, AtomicLong atomicLong) {
        this.a.b(cVar, Long.valueOf(atomicLong.get()));
    }
}
