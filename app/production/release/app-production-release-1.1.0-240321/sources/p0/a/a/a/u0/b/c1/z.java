package p0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.z.b.a;
import p0.z.c.i;
import p0.z.c.j;

public final class z extends j implements a<l> {
    public final /* synthetic */ b0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var) {
        super(0);
        this.g = b0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public l invoke() {
        x xVar = this.g.i;
        if (xVar != null) {
            List<b0> b = xVar.b();
            b.contains(this.g);
            Iterator<T> it = b.iterator();
            while (it.hasNext()) {
                p0.a.a.a.u0.b.z zVar = it.next().j;
            }
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(b, 10));
            Iterator<T> it2 = b.iterator();
            while (it2.hasNext()) {
                p0.a.a.a.u0.b.z zVar2 = it2.next().j;
                if (zVar2 != null) {
                    arrayList.add(zVar2);
                } else {
                    i.e();
                    throw null;
                }
            }
            return new l(arrayList);
        }
        StringBuilder s = o0.b.a.a.a.s("Dependencies of module ");
        s.append(this.g.v0());
        s.append(" were not set before querying module content");
        throw new AssertionError(s.toString());
    }
}
