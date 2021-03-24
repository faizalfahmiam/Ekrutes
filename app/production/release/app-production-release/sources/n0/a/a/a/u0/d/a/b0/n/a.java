package n0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.d.a.d0.n;
import n0.a.a.a.u0.d.a.d0.p;
import n0.a.a.a.u0.d.a.d0.q;
import n0.a.a.a.u0.f.d;
import n0.c0.e;
import n0.c0.h;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public class a implements b {
    public final l<q, Boolean> a;
    public final Map<d, List<q>> b;
    public final Map<d, n> c;
    public final g d;
    public final l<p, Boolean> e;

    /* renamed from: n0.a.a.a.u0.d.a.b0.n.a$a  reason: collision with other inner class name */
    public static final class C0132a extends j implements l<q, Boolean> {
        public final /* synthetic */ a g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0132a(a aVar) {
            super(1);
            this.g = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x008a  */
        @Override // n0.z.b.l
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Boolean i(n0.a.a.a.u0.d.a.d0.q r5) {
            /*
            // Method dump skipped, instructions count: 151
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.b0.n.a.C0132a.i(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: n0.z.b.l<? super n0.a.a.a.u0.d.a.d0.p, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public a(g gVar, l<? super p, Boolean> lVar) {
        if (gVar != null) {
            this.d = gVar;
            this.e = lVar;
            C0132a aVar = new C0132a(this);
            this.a = aVar;
            h c2 = n0.c0.q.c(f.d(gVar.L()), aVar);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            e.a aVar2 = new e.a((e) c2);
            while (aVar2.hasNext()) {
                Object next = aVar2.next();
                d d2 = ((q) next).d();
                Object obj = linkedHashMap.get(d2);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(d2, obj);
                }
                ((List) obj).add(next);
            }
            this.b = linkedHashMap;
            h c3 = n0.c0.q.c(f.d(this.d.u()), this.e);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            e.a aVar3 = new e.a((e) c3);
            while (aVar3.hasNext()) {
                Object next2 = aVar3.next();
                linkedHashMap2.put(((n) next2).d(), next2);
            }
            this.c = linkedHashMap2;
            return;
        }
        i.f("jClass");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.b
    public Set<d> a() {
        h c2 = n0.c0.q.c(f.d(this.d.L()), this.a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e.a aVar = new e.a((e) c2);
        while (aVar.hasNext()) {
            linkedHashSet.add(((q) aVar.next()).d());
        }
        return linkedHashSet;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.b
    public n b(d dVar) {
        return this.c.get(dVar);
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.b
    public Set<d> c() {
        h c2 = n0.c0.q.c(f.d(this.d.u()), this.e);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e.a aVar = new e.a((e) c2);
        while (aVar.hasNext()) {
            linkedHashSet.add(((n) aVar.next()).d());
        }
        return linkedHashSet;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.b
    public Collection<q> d(d dVar) {
        if (dVar != null) {
            List<q> list = this.b.get(dVar);
            return list != null ? list : n0.v.l.f;
        }
        i.f("name");
        throw null;
    }
}
