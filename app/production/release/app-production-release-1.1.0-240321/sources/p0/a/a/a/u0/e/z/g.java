package p0.a.a.a.u0.e.z;

import java.util.List;
import p0.a.a.a.u0.e.v;
import p0.a.a.a.u0.e.w;
import p0.v.l;
import p0.z.c.f;
import p0.z.c.i;

public final class g {
    public static final g b = new g(l.f);
    public static final a c = new a(null);
    public final List<v> a;

    public static final class a {
        public a(f fVar) {
        }

        public final g a(w wVar) {
            if (wVar.g.size() == 0) {
                g gVar = g.b;
                return g.b;
            }
            List<v> list = wVar.g;
            i.b(list, "table.requirementList");
            return new g(list, null);
        }
    }

    public g(List<v> list) {
        this.a = list;
    }

    public g(List list, f fVar) {
        this.a = list;
    }
}
