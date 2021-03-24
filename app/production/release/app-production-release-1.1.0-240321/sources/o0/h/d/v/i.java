package o0.h.d.v;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import o0.h.d.a;
import o0.h.d.e;
import o0.h.d.j;
import o0.h.d.m;
import o0.h.d.n;
import o0.h.d.v.r.f.c;

public final class i extends k {
    public final k[] a;

    public i(Map<e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(e.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(a.EAN_13) || collection.contains(a.UPC_A) || collection.contains(a.EAN_8) || collection.contains(a.UPC_E)) {
                arrayList.add(new j(map));
            }
            if (collection.contains(a.CODE_39)) {
                arrayList.add(new c(z));
            }
            if (collection.contains(a.CODE_93)) {
                arrayList.add(new d());
            }
            if (collection.contains(a.CODE_128)) {
                arrayList.add(new b());
            }
            if (collection.contains(a.ITF)) {
                arrayList.add(new h());
            }
            if (collection.contains(a.CODABAR)) {
                arrayList.add(new a());
            }
            if (collection.contains(a.RSS_14)) {
                arrayList.add(new o0.h.d.v.r.e());
            }
            if (collection.contains(a.RSS_EXPANDED)) {
                arrayList.add(new c());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new j(map));
            arrayList.add(new c(false));
            arrayList.add(new a());
            arrayList.add(new d());
            arrayList.add(new b());
            arrayList.add(new h());
            arrayList.add(new o0.h.d.v.r.e());
            arrayList.add(new c());
        }
        this.a = (k[]) arrayList.toArray(new k[arrayList.size()]);
    }

    @Override // o0.h.d.l, o0.h.d.v.k
    public void b() {
        for (k kVar : this.a) {
            kVar.b();
        }
    }

    @Override // o0.h.d.v.k
    public n c(int i, o0.h.d.s.a aVar, Map<e, ?> map) {
        k[] kVarArr;
        for (k kVar : this.a) {
            try {
                return kVar.c(i, aVar, map);
            } catch (m unused) {
            }
        }
        throw j.h;
    }
}
