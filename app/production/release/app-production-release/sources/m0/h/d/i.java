package m0.h.d;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import m0.h.d.r.b;
import m0.h.d.x.a;

public final class i implements l {
    public Map<e, ?> a;
    public l[] b;

    @Override // m0.h.d.l
    public n a(c cVar, Map<e, ?> map) {
        d(map);
        return c(cVar);
    }

    @Override // m0.h.d.l
    public void b() {
        l[] lVarArr = this.b;
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                lVar.b();
            }
        }
    }

    public final n c(c cVar) {
        l[] lVarArr = this.b;
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                try {
                    return lVar.a(cVar, this.a);
                } catch (m unused) {
                }
            }
        }
        throw j.h;
    }

    public void d(Map<e, ?> map) {
        this.a = map;
        boolean z = false;
        boolean z2 = map != null && map.containsKey(e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(a.UPC_A) || collection.contains(a.UPC_E) || collection.contains(a.EAN_13) || collection.contains(a.EAN_8) || collection.contains(a.CODABAR) || collection.contains(a.CODE_39) || collection.contains(a.CODE_93) || collection.contains(a.CODE_128) || collection.contains(a.ITF) || collection.contains(a.RSS_14) || collection.contains(a.RSS_EXPANDED)) {
                z = true;
            }
            if (z && !z2) {
                arrayList.add(new m0.h.d.v.i(map));
            }
            if (collection.contains(a.QR_CODE)) {
                arrayList.add(new a());
            }
            if (collection.contains(a.DATA_MATRIX)) {
                arrayList.add(new m0.h.d.t.a());
            }
            if (collection.contains(a.AZTEC)) {
                arrayList.add(new b());
            }
            if (collection.contains(a.PDF_417)) {
                arrayList.add(new m0.h.d.w.b());
            }
            if (collection.contains(a.MAXICODE)) {
                arrayList.add(new m0.h.d.u.a());
            }
            if (z && z2) {
                arrayList.add(new m0.h.d.v.i(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new m0.h.d.v.i(map));
            }
            arrayList.add(new a());
            arrayList.add(new m0.h.d.t.a());
            arrayList.add(new b());
            arrayList.add(new m0.h.d.w.b());
            arrayList.add(new m0.h.d.u.a());
            if (z2) {
                arrayList.add(new m0.h.d.v.i(map));
            }
        }
        this.b = (l[]) arrayList.toArray(new l[arrayList.size()]);
    }
}
