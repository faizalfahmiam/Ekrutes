package n0.a.a.a.u0.b.a1;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import n0.c0.e;
import n0.c0.f;
import n0.c0.h;
import n0.c0.q;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class k implements h {
    public final List<h> f;

    public static final class a extends j implements l<h, c> {
        public final /* synthetic */ n0.a.a.a.u0.f.b g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(n0.a.a.a.u0.f.b bVar) {
            super(1);
            this.g = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public c i(h hVar) {
            h hVar2 = hVar;
            if (hVar2 != null) {
                return hVar2.k(this.g);
            }
            i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements l<h, h<? extends c>> {
        public static final b g = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public h<? extends c> i(h hVar) {
            h hVar2 = hVar;
            if (hVar2 != null) {
                return f.d(hVar2);
            }
            i.f("it");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends n0.a.a.a.u0.b.a1.h> */
    /* JADX WARN: Multi-variable type inference failed */
    public k(List<? extends h> list) {
        this.f = list;
    }

    public k(h... hVarArr) {
        this.f = m0.k.a.a.Y2(hVarArr);
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        List<h> list = this.f;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return new f.a((n0.c0.f) q.e(n0.v.f.d(this.f), b.g));
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public c k(n0.a.a.a.u0.f.b bVar) {
        Object obj = null;
        if (bVar != null) {
            e.a aVar = (e.a) ((e) q.h(n0.v.f.d(this.f), new a(bVar))).iterator();
            if (aVar.hasNext()) {
                obj = aVar.next();
            }
            return (c) obj;
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean q(n0.a.a.a.u0.f.b bVar) {
        if (bVar != null) {
            Iterator it = ((n0.v.i) n0.v.f.d(this.f)).iterator();
            while (it.hasNext()) {
                if (((h) it.next()).q(bVar)) {
                    return true;
                }
            }
            return false;
        }
        i.f("fqName");
        throw null;
    }
}
