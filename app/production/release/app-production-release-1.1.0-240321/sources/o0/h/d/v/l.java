package o0.h.d.v;

import java.util.Map;
import o0.h.d.a;
import o0.h.d.c;
import o0.h.d.e;
import o0.h.d.f;
import o0.h.d.n;
import o0.h.d.o;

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

    @Override // o0.h.d.l, o0.h.d.v.k
    public n a(c cVar, Map<e, ?> map) {
        return p(this.h.a(cVar, map));
    }

    @Override // o0.h.d.v.k, o0.h.d.v.p
    public n c(int i, o0.h.d.s.a aVar, Map<e, ?> map) {
        return p(this.h.c(i, aVar, map));
    }

    @Override // o0.h.d.v.p
    public int k(o0.h.d.s.a aVar, int[] iArr, StringBuilder sb) {
        return this.h.k(aVar, iArr, sb);
    }

    @Override // o0.h.d.v.p
    public n l(int i, o0.h.d.s.a aVar, int[] iArr, Map<e, ?> map) {
        return p(this.h.l(i, aVar, iArr, map));
    }

    @Override // o0.h.d.v.p
    public a o() {
        return a.UPC_A;
    }
}
