package n0.a.a.a.u0.j.w;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.m.d0;
import n0.q;
import n0.z.b.l;
import n0.z.c.f;
import n0.z.c.i;
import n0.z.c.j;

public final class n extends a {
    public static final /* synthetic */ int c = 0;
    public final b b;

    public static final class a {
        public static final i a(String str, Collection<? extends d0> collection) {
            if (str == null) {
                i.f("message");
                throw null;
            } else if (collection != null) {
                ArrayList arrayList = new ArrayList(m0.k.a.a.A(collection, 10));
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().y());
                }
                b bVar = new b(str, arrayList);
                return collection.size() <= 1 ? bVar : new n(bVar, null);
            } else {
                i.f("types");
                throw null;
            }
        }
    }

    public static final class b extends j implements l<n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.a> {
        public static final b g = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public n0.a.a.a.u0.b.a i(n0.a.a.a.u0.b.a aVar) {
            n0.a.a.a.u0.b.a aVar2 = aVar;
            if (aVar2 != null) {
                return aVar2;
            }
            i.f("$receiver");
            throw null;
        }
    }

    public static final class c extends j implements l<l0, l0> {
        public static final c g = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public l0 i(l0 l0Var) {
            l0 l0Var2 = l0Var;
            if (l0Var2 != null) {
                return l0Var2;
            }
            i.f("$receiver");
            throw null;
        }
    }

    public static final class d extends j implements l<f0, f0> {
        public static final d g = new d();

        public d() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public f0 i(f0 f0Var) {
            f0 f0Var2 = f0Var;
            if (f0Var2 != null) {
                return f0Var2;
            }
            i.f("$receiver");
            throw null;
        }
    }

    public n(b bVar, f fVar) {
        this.b = bVar;
    }

    @Override // n0.a.a.a.u0.j.w.a, n0.a.a.a.u0.j.w.i
    public Collection<l0> a(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return m0.k.a.a.I2(super.a(dVar, bVar), c.g);
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.a
    public Collection<k> c(d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            Collection<k> c2 = super.c(dVar, lVar);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (T t : c2) {
                if (t instanceof n0.a.a.a.u0.b.a) {
                    arrayList.add(t);
                } else {
                    arrayList2.add(t);
                }
            }
            ArrayList arrayList3 = arrayList;
            ArrayList arrayList4 = arrayList2;
            if (arrayList3 != null) {
                return n0.v.f.I(m0.k.a.a.I2(arrayList3, b.g), arrayList4);
            }
            throw new q("null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.a, n0.a.a.a.u0.j.w.i
    public Collection<f0> d(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return m0.k.a.a.I2(super.d(dVar, bVar), d.g);
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.a
    public i g() {
        return this.b;
    }
}
