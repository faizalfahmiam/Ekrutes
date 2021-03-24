package m0.h.d.v;

import java.util.Map;
import m0.h.d.a;
import m0.h.d.c;
import m0.h.d.e;
import m0.h.d.f;
import m0.h.d.n;
import m0.h.d.o;

public final class l extends p {
    public final p h = new e();

    public static n p(n nVar) {
        String str = nVar.a;
        if (str.charAt(0) == '0') {
            n nVar2 = new n(str.substring(1), null, nVar.c, a.UPC_A);
            Map<o, Object> map = nVar.e;
            if (map != null) {
                nVar2.a(map);
            }
            return nVar2;
        }
        throw f.a();
    }

    @Override // m0.h.d.v.k, m0.h.d.l
    public n a(c cVar, Map<e, ?> map) {
        return p(this.h.a(cVar, map));
    }

    @Override // m0.h.d.v.p, m0.h.d.v.k
    public n c(int i, m0.h.d.s.a aVar, Map<e, ?> map) {
        return p(this.h.c(i, aVar, map));
    }

    @Override // m0.h.d.v.p
    public int k(m0.h.d.s.a aVar, int[] iArr, StringBuilder sb) {
        return this.h.k(aVar, iArr, sb);
    }

    @Override // m0.h.d.v.p
    public n l(int i, m0.h.d.s.a aVar, int[] iArr, Map<e, ?> map) {
        return p(this.h.l(i, aVar, iArr, map));
    }

    @Override // m0.h.d.v.p
    public a o() {
        return a.UPC_A;
    }
}
