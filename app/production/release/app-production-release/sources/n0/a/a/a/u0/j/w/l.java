package n0.a.a.a.u0.j.w;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.c.a.b;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.l.g;
import n0.a.j;
import n0.v.f;
import n0.z.c.i;
import n0.z.c.p;
import n0.z.c.u;

public final class l extends j {
    public static final /* synthetic */ j[] d = {u.c(new p(u.a(l.class), "functions", "getFunctions()Ljava/util/List;"))};
    public final g b;
    public final e c;

    public static final class a extends n0.z.c.j implements n0.z.b.a<List<? extends l0>> {
        public final /* synthetic */ l g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(l lVar) {
            super(0);
            this.g = lVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends l0> invoke() {
            return f.B(m0.k.a.a.S(this.g.c), m0.k.a.a.T(this.g.c));
        }
    }

    public l(n0.a.a.a.u0.l.j jVar, e eVar) {
        if (jVar != null) {
            this.c = eVar;
            this.b = jVar.a(new a(this));
            return;
        }
        i.f("storageManager");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection a(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            ArrayList arrayList = new ArrayList(1);
            for (Object obj : (List) m0.k.a.a.b1(this.b, d[0])) {
                if (i.a(((l0) obj).d(), dVar)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public h b(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return null;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public Collection c(d dVar, n0.z.b.l lVar) {
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            return (List) m0.k.a.a.b1(this.b, d[0]);
        } else {
            i.f("nameFilter");
            throw null;
        }
    }
}
