package p0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.d.a.b0.c;
import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.d.a.d0.g;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.l.b;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.j;

public final class n extends r {
    public final g m;
    public final e n;

    public static final class a extends j implements l<i, Collection<? extends f0>> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(1);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends f0> i(i iVar) {
            i iVar2 = iVar;
            if (iVar2 != null) {
                return iVar2.d(this.g, p0.a.a.a.u0.c.a.d.k);
            }
            p0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements l<i, Set<? extends d>> {
        public static final b g = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Set<? extends d> i(i iVar) {
            i iVar2 = iVar;
            if (iVar2 != null) {
                return iVar2.f();
            }
            p0.z.c.i.f("it");
            throw null;
        }
    }

    public n(h hVar, g gVar, e eVar) {
        super(hVar);
        this.m = gVar;
        this.n = eVar;
    }

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.j
    public p0.a.a.a.u0.b.h b(d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            return null;
        } else {
            p0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public Set<d> g(p0.a.a.a.u0.j.w.d dVar, l<? super d, Boolean> lVar) {
        if (dVar != null) {
            return p0.v.n.f;
        }
        p0.z.c.i.f("kindFilter");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public Set<d> h(p0.a.a.a.u0.j.w.d dVar, l<? super d, Boolean> lVar) {
        Set<d> set = null;
        if (dVar != null) {
            Set<d> a0 = f.a0(((b) this.c.invoke()).a());
            n T0 = o0.k.a.a.T0(this.n);
            if (T0 != null) {
                set = T0.e();
            }
            if (set == null) {
                set = p0.v.n.f;
            }
            a0.addAll(set);
            if (this.m.p()) {
                a0.addAll(f.B(p0.a.a.a.u0.j.g.b, p0.a.a.a.u0.j.g.a));
            }
            return a0;
        }
        p0.z.c.i.f("kindFilter");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public b i() {
        return new a(this.m, m.g);
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public void k(Collection<l0> collection, d dVar) {
        Collection collection2;
        l0 l0Var;
        String str;
        n T0 = o0.k.a.a.T0(this.n);
        if (T0 != null) {
            collection2 = f.b0(!T0.e().contains(dVar) ? p0.v.l.f : (Collection) ((b.m) T0.f).i(dVar));
        } else {
            collection2 = p0.v.n.f;
        }
        e eVar = this.n;
        c cVar = this.j.c;
        Collection<? extends l0> D2 = o0.k.a.a.D2(dVar, collection2, collection, eVar, cVar.f, cVar.u.a());
        p0.z.c.i.b(D2, "resolveOverridesForStati….overridingUtil\n        )");
        collection.addAll(D2);
        if (this.m.p()) {
            if (p0.z.c.i.a(dVar, p0.a.a.a.u0.j.g.b)) {
                l0Var = o0.k.a.a.S(this.n);
                str = "createEnumValueOfMethod(ownerDescriptor)";
            } else if (p0.z.c.i.a(dVar, p0.a.a.a.u0.j.g.a)) {
                l0Var = o0.k.a.a.T(this.n);
                str = "createEnumValuesMethod(ownerDescriptor)";
            } else {
                return;
            }
            p0.z.c.i.b(l0Var, str);
            collection.add(l0Var);
        }
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.r, p0.a.a.a.u0.d.a.b0.n.k
    public void l(d dVar, Collection<f0> collection) {
        e eVar = this.n;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        p0.a.a.a.u0.m.o1.c.x(o0.k.a.a.c2(eVar), p.a, new q(eVar, linkedHashSet, new a(dVar)));
        if (!collection.isEmpty()) {
            e eVar2 = this.n;
            c cVar = this.j.c;
            Collection<? extends f0> D2 = o0.k.a.a.D2(dVar, linkedHashSet, collection, eVar2, cVar.f, cVar.u.a());
            p0.z.c.i.b(D2, "resolveOverridesForStati…ingUtil\n                )");
            collection.addAll(D2);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : linkedHashSet) {
            f0 t = t((f0) obj);
            Object obj2 = linkedHashMap.get(t);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(t, obj2);
            }
            ((List) obj2).add(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Collection collection2 = (Collection) entry.getValue();
            e eVar3 = this.n;
            c cVar2 = this.j.c;
            f.b(arrayList, o0.k.a.a.D2(dVar, collection2, collection, eVar3, cVar2.f, cVar2.u.a()));
        }
        collection.addAll(arrayList);
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public Set<d> m(p0.a.a.a.u0.j.w.d dVar, l<? super d, Boolean> lVar) {
        if (dVar != null) {
            Set<d> a0 = f.a0(((b) this.c.invoke()).c());
            e eVar = this.n;
            p0.a.a.a.u0.m.o1.c.x(o0.k.a.a.c2(eVar), p.a, new q(eVar, a0, b.g));
            return a0;
        }
        p0.z.c.i.f("kindFilter");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.b0.n.k
    public k o() {
        return this.n;
    }

    public final f0 t(f0 f0Var) {
        b.a o = f0Var.o();
        p0.z.c.i.b(o, "this.kind");
        if (o.f()) {
            return f0Var;
        }
        Collection<? extends f0> g = f0Var.g();
        p0.z.c.i.b(g, "this.overriddenDescriptors");
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(g, 10));
        for (T t : g) {
            p0.z.c.i.b(t, "it");
            arrayList.add(t(t));
        }
        return (f0) f.O(f.V(f.a0(arrayList)));
    }
}
