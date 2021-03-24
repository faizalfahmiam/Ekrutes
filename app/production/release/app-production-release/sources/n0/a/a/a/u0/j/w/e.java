package n0.a.a.a.u0.j.w;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.c.a.b;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.l.g;
import n0.a.j;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.p;
import n0.z.c.u;

public abstract class e extends j {
    public static final /* synthetic */ j[] d = {u.c(new p(u.a(e.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};
    public final g b;
    public final n0.a.a.a.u0.b.e c;

    public static final class a extends n0.z.c.j implements n0.z.b.a<List<? extends k>> {
        public final /* synthetic */ e g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(e eVar) {
            super(0);
            this.g = eVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x012f */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v6, types: [n0.a.a.a.u0.j.l] */
        /* JADX WARN: Type inference failed for: r7v4, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v6, types: [n0.v.l] */
        /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
        /* JADX WARNING: Unknown variable types count: 2 */
        @Override // n0.z.b.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.util.List<? extends n0.a.a.a.u0.b.k> invoke() {
            /*
            // Method dump skipped, instructions count: 325
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.w.e.a.invoke():java.lang.Object");
        }
    }

    public e(n0.a.a.a.u0.l.j jVar, n0.a.a.a.u0.b.e eVar) {
        this.c = eVar;
        this.b = jVar.a(new a(this));
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection<l0> a(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            List<k> h = h();
            ArrayList arrayList = new ArrayList();
            for (T t : h) {
                if (t instanceof l0) {
                    arrayList.add(t);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (i.a(((l0) obj).d(), dVar)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
    public Collection<k> c(d dVar, l<? super d, Boolean> lVar) {
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            return !dVar.a(d.o.a) ? n0.v.l.f : h();
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection<f0> d(d dVar, b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            List<k> h = h();
            ArrayList arrayList = new ArrayList();
            for (T t : h) {
                if (t instanceof f0) {
                    arrayList.add(t);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (i.a(((f0) obj).d(), dVar)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } else {
            i.f("location");
            throw null;
        }
    }

    public abstract List<s> g();

    public final List<k> h() {
        return (List) m0.k.a.a.b1(this.b, d[0]);
    }
}
