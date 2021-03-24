package p0.a.a.a.u0.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p0.a.a.a.u0.f.d;
import p0.c0.q;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class a0 implements z {
    public final Collection<y> a;

    public static final class a extends j implements l<y, p0.a.a.a.u0.f.b> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public p0.a.a.a.u0.f.b i(y yVar) {
            y yVar2 = yVar;
            if (yVar2 != null) {
                return yVar2.f();
            }
            i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements l<p0.a.a.a.u0.f.b, Boolean> {
        public final /* synthetic */ p0.a.a.a.u0.f.b g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(p0.a.a.a.u0.f.b bVar) {
            super(1);
            this.g = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Boolean i(p0.a.a.a.u0.f.b bVar) {
            p0.a.a.a.u0.f.b bVar2 = bVar;
            if (bVar2 != null) {
                return Boolean.valueOf(!bVar2.d() && i.a(bVar2.e(), this.g));
            }
            i.f("it");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends p0.a.a.a.u0.b.y> */
    /* JADX WARN: Multi-variable type inference failed */
    public a0(Collection<? extends y> collection) {
        this.a = collection;
    }

    @Override // p0.a.a.a.u0.b.z
    public List<y> a(p0.a.a.a.u0.f.b bVar) {
        Collection<y> collection = this.a;
        ArrayList arrayList = new ArrayList();
        for (T t : collection) {
            if (i.a(t.f(), bVar)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @Override // p0.a.a.a.u0.b.z
    public Collection<p0.a.a.a.u0.f.b> x(p0.a.a.a.u0.f.b bVar, l<? super d, Boolean> lVar) {
        return q.j(q.c(q.g(f.d(this.a), a.g), new b(bVar)));
    }
}
