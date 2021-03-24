package p0.a.a.a.u0.j.w;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.m.d0;
import p0.q;
import p0.z.b.l;
import p0.z.c.f;
import p0.z.c.i;
import p0.z.c.j;

public final class n extends a {
    public static final /* synthetic */ int c = 0;
    public final b b;

    public static final class a {
        public static final i a(String str, Collection<? extends d0> collection) {
            if (str == null) {
                i.f("message");
                throw null;
            } else if (collection != null) {
                ArrayList arrayList = new ArrayList(o0.k.a.a.A(collection, 10));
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

    public static final class b extends j implements l<p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.a> {
        public static final b g = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public p0.a.a.a.u0.b.a i(p0.a.a.a.u0.b.a aVar) {
            p0.a.a.a.u0.b.a aVar2 = aVar;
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
        @Override // p0.z.b.l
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
        @Override // p0.z.b.l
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

    @Override // p0.a.a.a.u0.j.w.i, p0.a.a.a.u0.j.w.a
    public Collection<l0> a(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return o0.k.a.a.I2(super.a(dVar, bVar), c.g);
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.a
    public Collection<k> c(d dVar, l<? super p0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar == null) {
            i.f("kindFilter");
            throw null;
        } else if (lVar != null) {
            Collection<k> c2 = super.c(dVar, lVar);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (T t : c2) {
                if (t instanceof p0.a.a.a.u0.b.a) {
                    arrayList.add(t);
                } else {
                    arrayList2.add(t);
                }
            }
            ArrayList arrayList3 = arrayList;
            ArrayList arrayList4 = arrayList2;
            if (arrayList3 != null) {
                return p0.v.f.I(o0.k.a.a.I2(arrayList3, b.g), arrayList4);
            }
            throw new q("null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        } else {
            i.f("nameFilter");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.i, p0.a.a.a.u0.j.w.a
    public Collection<f0> d(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return o0.k.a.a.I2(super.d(dVar, bVar), d.g);
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.a
    public i g() {
        return this.b;
    }
}
