package m0.h.c;

import m0.h.c.c0.a;
import m0.h.c.c0.b;
import m0.h.c.c0.c;

public class f extends x<Number> {
    public f(i iVar) {
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.c.x
    public Number a(a aVar) {
        if (aVar.g0() != b.NULL) {
            return Float.valueOf((float) aVar.X());
        }
        aVar.c0();
        return null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
    @Override // m0.h.c.x
    public void b(c cVar, Number number) {
        Number number2 = number;
        if (number2 == null) {
            cVar.N();
            return;
        }
        i.a((double) number2.floatValue());
        cVar.a0(number2);
    }
}
