package n0.a.a.a.u0.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import n0.a.a.a.u0.f.d;
import n0.c0.q;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class a0 implements z {
    public final Collection<y> a;

    public static final class a extends j implements l<y, n0.a.a.a.u0.f.b> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public n0.a.a.a.u0.f.b i(y yVar) {
            y yVar2 = yVar;
            if (yVar2 != null) {
                return yVar2.f();
            }
            i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements l<n0.a.a.a.u0.f.b, Boolean> {
        public final /* synthetic */ n0.a.a.a.u0.f.b g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(n0.a.a.a.u0.f.b bVar) {
            super(1);
            this.g = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Boolean i(n0.a.a.a.u0.f.b bVar) {
            n0.a.a.a.u0.f.b bVar2 = bVar;
            if (bVar2 != null) {
                return Boolean.valueOf(!bVar2.d() && i.a(bVar2.e(), this.g));
            }
            i.f("it");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends n0.a.a.a.u0.b.y> */
    /* JADX WARN: Multi-variable type inference failed */
    public a0(Collection<? extends y> collection) {
        this.a = collection;
    }

    @Override // n0.a.a.a.u0.b.z
    public List<y> a(n0.a.a.a.u0.f.b bVar) {
        Collection<y> collection = this.a;
        ArrayList arrayList = new ArrayList();
        for (T t : collection) {
            if (i.a(t.f(), bVar)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @Override // n0.a.a.a.u0.b.z
    public Collection<n0.a.a.a.u0.f.b> x(n0.a.a.a.u0.f.b bVar, l<? super d, Boolean> lVar) {
        return q.j(q.c(q.g(f.d(this.a), a.g), new b(bVar)));
    }
}
