package n0.a.a.a.u0.a.p;

import java.util.ArrayList;
import java.util.List;
import n0.a.a.a.u0.a.b;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.y;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class d extends j implements l<w, b> {
    public static final d g = new d();

    public d() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public b i(w wVar) {
        w wVar2 = wVar;
        if (wVar2 != null) {
            n0.a.a.a.u0.f.b bVar = e.e;
            i.b(bVar, "KOTLIN_FQ_NAME");
            List<y> c0 = wVar2.n0(bVar).c0();
            ArrayList arrayList = new ArrayList();
            for (T t : c0) {
                if (t instanceof b) {
                    arrayList.add(t);
                }
            }
            return (b) f.o(arrayList);
        }
        i.f("module");
        throw null;
    }
}
