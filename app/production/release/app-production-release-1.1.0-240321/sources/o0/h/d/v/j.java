package o0.h.d.v;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import o0.h.d.e;
import o0.h.d.m;
import o0.h.d.n;
import o0.h.d.s.a;

public final class j extends k {
    public final p[] a;

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(java.util.Map<o0.h.d.e, ?> r3) {
        /*
        // Method dump skipped, instructions count: 129
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.v.j.<init>(java.util.Map):void");
    }

    @Override // o0.h.d.l, o0.h.d.v.k
    public void b() {
        for (p pVar : this.a) {
            Objects.requireNonNull(pVar);
        }
    }

    @Override // o0.h.d.v.k
    public n c(int i, a aVar, Map<e, ?> map) {
        p[] pVarArr;
        boolean z;
        o0.h.d.a aVar2 = o0.h.d.a.UPC_A;
        int[] n = p.n(aVar);
        for (p pVar : this.a) {
            try {
                n l = pVar.l(i, aVar, n, map);
                boolean z2 = l.d == o0.h.d.a.EAN_13 && l.a.charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(e.POSSIBLE_FORMATS);
                if (collection != null) {
                    if (!collection.contains(aVar2)) {
                        z = false;
                        if (z2 || !z) {
                            return l;
                        }
                        n nVar = new n(l.a.substring(1), l.b, l.c, aVar2);
                        nVar.a(l.e);
                        return nVar;
                    }
                }
                z = true;
                if (z2) {
                }
                return l;
            } catch (m unused) {
            }
        }
        throw o0.h.d.j.h;
    }
}
