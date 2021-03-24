package m0.h.a.b.f.b;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m0.h.a.b.e.e.g1;
import m0.h.a.b.e.e.t8;
import s0.e.a;
import s0.e.g;
import s0.e.h;

public final class z9 {
    public String a;
    public boolean b;
    public g1 c;
    public BitSet d;
    public BitSet e;
    public Map<Integer, Long> f;
    public Map<Integer, List<Long>> g;
    public final /* synthetic */ x9 h;

    public z9(x9 x9Var, String str, g1 g1Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2, aa aaVar) {
        this.h = x9Var;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = map;
        this.g = new a();
        Iterator it = ((g.c) ((a) map2).keySet()).iterator();
        while (true) {
            g.a aVar = (g.a) it;
            if (aVar.hasNext()) {
                Integer num = (Integer) aVar.next();
                ArrayList arrayList = new ArrayList();
                arrayList.add((Long) ((h) map2).get(num));
                this.g.put(num, arrayList);
            } else {
                this.b = false;
                this.c = g1Var;
                return;
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x0151 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.List] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final m0.h.a.b.e.e.y0 a(int r9) {
        /*
        // Method dump skipped, instructions count: 386
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.z9.a(int):m0.h.a.b.e.e.y0");
    }

    public final void b(ea eaVar) {
        int a2 = eaVar.a();
        Boolean bool = eaVar.c;
        if (bool != null) {
            this.e.set(a2, bool.booleanValue());
        }
        Boolean bool2 = eaVar.d;
        if (bool2 != null) {
            this.d.set(a2, bool2.booleanValue());
        }
        if (eaVar.e != null) {
            Long l = this.f.get(Integer.valueOf(a2));
            long longValue = eaVar.e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.f.put(Integer.valueOf(a2), Long.valueOf(longValue));
            }
        }
        if (eaVar.f != null) {
            List<Long> list = this.g.get(Integer.valueOf(a2));
            if (list == null) {
                list = new ArrayList<>();
                this.g.put(Integer.valueOf(a2), list);
            }
            if (eaVar.g()) {
                list.clear();
            }
            if (t8.b() && this.h.a.g.s(this.a, p.g0) && eaVar.h()) {
                list.clear();
            }
            if (!t8.b() || !this.h.a.g.s(this.a, p.g0)) {
                list.add(Long.valueOf(eaVar.f.longValue() / 1000));
                return;
            }
            long longValue2 = eaVar.f.longValue() / 1000;
            if (!list.contains(Long.valueOf(longValue2))) {
                list.add(Long.valueOf(longValue2));
            }
        }
    }

    public z9(x9 x9Var, String str, aa aaVar) {
        this.h = x9Var;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new a();
        this.g = new a();
    }
}
