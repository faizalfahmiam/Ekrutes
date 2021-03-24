package n0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.b.z;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.v.f;
import n0.z.c.i;

public final class l implements z {
    public final List<z> a;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends n0.a.a.a.u0.b.z> */
    /* JADX WARN: Multi-variable type inference failed */
    public l(List<? extends z> list) {
        this.a = list;
    }

    @Override // n0.a.a.a.u0.b.z
    public List<y> a(b bVar) {
        if (bVar != null) {
            ArrayList arrayList = new ArrayList();
            for (z zVar : this.a) {
                arrayList.addAll(zVar.a(bVar));
            }
            return f.V(arrayList);
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.z
    public Collection<b> x(b bVar, n0.z.b.l<? super d, Boolean> lVar) {
        HashSet hashSet = new HashSet();
        for (z zVar : this.a) {
            hashSet.addAll(zVar.x(bVar, lVar));
        }
        return hashSet;
    }
}
