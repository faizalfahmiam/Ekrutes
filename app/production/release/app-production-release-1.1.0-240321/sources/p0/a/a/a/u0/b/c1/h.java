package p0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.b.c1.g;
import p0.a.a.a.u0.j.w.b;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.j.w.n;
import p0.a.a.a.u0.m.d0;
import p0.z.b.a;

public class h implements a<i> {
    public final /* synthetic */ g.b f;

    public h(g.b bVar) {
        this.f = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public i invoke() {
        StringBuilder s = o0.b.a.a.a.s("Scope for type parameter ");
        s.append(this.f.g.j());
        String sb = s.toString();
        List<d0> upperBounds = g.this.getUpperBounds();
        int i = n.c;
        if (sb == null) {
            p0.z.c.i.f("message");
            throw null;
        } else if (upperBounds != null) {
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(upperBounds, 10));
            Iterator<T> it = upperBounds.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().y());
            }
            b bVar = new b(sb, arrayList);
            return upperBounds.size() <= 1 ? bVar : new n(bVar, null);
        } else {
            p0.z.c.i.f("types");
            throw null;
        }
    }
}
