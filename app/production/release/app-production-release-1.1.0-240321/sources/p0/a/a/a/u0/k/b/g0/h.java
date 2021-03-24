package p0.a.a.a.u0.k.b.g0;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.e.i;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.h.r;
import p0.a.a.a.u0.j.w.d;
import p0.a.a.a.u0.j.w.j;
import p0.a.a.a.u0.k.b.l;
import p0.a.a.a.u0.k.b.v;
import p0.a.a.a.u0.l.b;
import p0.c0.q;
import p0.t;
import p0.v.m;
import p0.z.c.p;
import p0.z.c.u;

public abstract class h extends j {
    public static final /* synthetic */ p0.a.j[] l = {u.c(new p(u.a(h.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), u.c(new p(u.a(h.class), "variableNamesLazy", "getVariableNamesLazy()Ljava/util/Set;")), u.c(new p(u.a(h.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;"))};
    public final Map<p0.a.a.a.u0.f.d, byte[]> b;
    public final Map<p0.a.a.a.u0.f.d, byte[]> c;
    public final Map<p0.a.a.a.u0.f.d, byte[]> d;
    public final p0.a.a.a.u0.l.d<p0.a.a.a.u0.f.d, Collection<l0>> e;
    public final p0.a.a.a.u0.l.d<p0.a.a.a.u0.f.d, Collection<f0>> f;
    public final p0.a.a.a.u0.l.e<p0.a.a.a.u0.f.d, q0> g;
    public final p0.a.a.a.u0.l.g h;
    public final p0.a.a.a.u0.l.g i;
    public final p0.a.a.a.u0.l.g j;
    public final l k;

    public static final class a extends p0.z.c.j implements p0.z.b.a<Set<? extends p0.a.a.a.u0.f.d>> {
        public final /* synthetic */ p0.z.b.a g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(p0.z.b.a aVar) {
            super(0);
            this.g = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Set<? extends p0.a.a.a.u0.f.d> invoke() {
            return p0.v.f.b0((Iterable) this.g.invoke());
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<M> {
        public final /* synthetic */ ByteArrayInputStream g;
        public final /* synthetic */ h h;
        public final /* synthetic */ r i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(ByteArrayInputStream byteArrayInputStream, h hVar, r rVar) {
            super(0);
            this.g = byteArrayInputStream;
            this.h = hVar;
            this.i = rVar;
        }

        @Override // p0.z.b.a
        public Object invoke() {
            return (p0.a.a.a.u0.h.p) ((p0.a.a.a.u0.h.b) this.i).c(this.g, this.h.k.c.p);
        }
    }

    public static final class c extends p0.z.c.j implements p0.z.b.a<M> {
        public final /* synthetic */ ByteArrayInputStream g;
        public final /* synthetic */ h h;
        public final /* synthetic */ r i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(ByteArrayInputStream byteArrayInputStream, h hVar, r rVar) {
            super(0);
            this.g = byteArrayInputStream;
            this.h = hVar;
            this.i = rVar;
        }

        @Override // p0.z.b.a
        public Object invoke() {
            return (p0.a.a.a.u0.h.p) ((p0.a.a.a.u0.h.b) this.i).c(this.g, this.h.k.c.p);
        }
    }

    public static final class d extends p0.z.c.j implements p0.z.b.a<Set<? extends p0.a.a.a.u0.f.d>> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(h hVar) {
            super(0);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Set<? extends p0.a.a.a.u0.f.d> invoke() {
            return p0.v.f.K(this.g.b.keySet(), this.g.m());
        }
    }

    public static final class e extends p0.z.c.j implements p0.z.b.l<p0.a.a.a.u0.f.d, Collection<? extends l0>> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(h hVar) {
            super(1);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends l0> i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                h hVar = this.g;
                Map<p0.a.a.a.u0.f.d, byte[]> map = hVar.b;
                r<i> rVar = i.x;
                p0.z.c.i.b(rVar, "ProtoBuf.Function.PARSER");
                byte[] bArr = map.get(dVar2);
                Iterable<i> j = bArr != null ? q.j(p0.a.a.a.u0.m.o1.c.D(new b(new ByteArrayInputStream(bArr), hVar, rVar))) : p0.v.l.f;
                ArrayList arrayList = new ArrayList();
                for (i iVar : j) {
                    v vVar = hVar.k.b;
                    p0.z.c.i.b(iVar, "it");
                    arrayList.add(vVar.i(iVar));
                }
                hVar.i(dVar2, arrayList);
                return p0.a.a.a.u0.m.o1.c.q(arrayList);
            }
            p0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class f extends p0.z.c.j implements p0.z.b.l<p0.a.a.a.u0.f.d, Collection<? extends f0>> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(h hVar) {
            super(1);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Collection<? extends f0> i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            if (dVar2 != null) {
                h hVar = this.g;
                Map<p0.a.a.a.u0.f.d, byte[]> map = hVar.c;
                r<n> rVar = n.x;
                p0.z.c.i.b(rVar, "ProtoBuf.Property.PARSER");
                byte[] bArr = map.get(dVar2);
                Iterable<n> j = bArr != null ? q.j(p0.a.a.a.u0.m.o1.c.D(new c(new ByteArrayInputStream(bArr), hVar, rVar))) : p0.v.l.f;
                ArrayList arrayList = new ArrayList();
                for (n nVar : j) {
                    v vVar = hVar.k.b;
                    p0.z.c.i.b(nVar, "it");
                    arrayList.add(vVar.j(nVar));
                }
                hVar.j(dVar2, arrayList);
                return p0.a.a.a.u0.m.o1.c.q(arrayList);
            }
            p0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class g extends p0.z.c.j implements p0.z.b.l<p0.a.a.a.u0.f.d, q0> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(h hVar) {
            super(1);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00fc  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x0172  */
        @Override // p0.z.b.l
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public p0.a.a.a.u0.b.q0 i(p0.a.a.a.u0.f.d r26) {
            /*
            // Method dump skipped, instructions count: 381
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.k.b.g0.h.g.i(java.lang.Object):java.lang.Object");
        }
    }

    /* renamed from: p0.a.a.a.u0.k.b.g0.h$h  reason: collision with other inner class name */
    public static final class C0195h extends p0.z.c.j implements p0.z.b.a<Set<? extends p0.a.a.a.u0.f.d>> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0195h(h hVar) {
            super(0);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Set<? extends p0.a.a.a.u0.f.d> invoke() {
            return p0.v.f.K(this.g.c.keySet(), this.g.n());
        }
    }

    public h(l lVar, Collection<i> collection, Collection<n> collection2, Collection<p0.a.a.a.u0.e.r> collection3, p0.z.b.a<? extends Collection<p0.a.a.a.u0.f.d>> aVar) {
        Map<p0.a.a.a.u0.f.d, byte[]> map;
        if (lVar != null) {
            this.k = lVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (T t : collection) {
                p0.a.a.a.u0.f.d P0 = o0.k.a.a.P0(this.k.d, t.k);
                Object obj = linkedHashMap.get(P0);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(P0, obj);
                }
                ((List) obj).add(t);
            }
            this.b = p(linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (T t2 : collection2) {
                p0.a.a.a.u0.f.d P02 = o0.k.a.a.P0(this.k.d, t2.k);
                Object obj2 = linkedHashMap2.get(P02);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap2.put(P02, obj2);
                }
                ((List) obj2).add(t2);
            }
            this.c = p(linkedHashMap2);
            if (this.k.c.d.a()) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (T t3 : collection3) {
                    p0.a.a.a.u0.f.d P03 = o0.k.a.a.P0(this.k.d, t3.j);
                    Object obj3 = linkedHashMap3.get(P03);
                    if (obj3 == null) {
                        obj3 = new ArrayList();
                        linkedHashMap3.put(P03, obj3);
                    }
                    ((List) obj3).add(t3);
                }
                map = p(linkedHashMap3);
            } else {
                map = m.f;
            }
            this.d = map;
            this.e = this.k.c.b.g(new e(this));
            this.f = this.k.c.b.g(new f(this));
            this.g = this.k.c.b.h(new g(this));
            this.h = this.k.c.b.a(new d(this));
            this.i = this.k.c.b.a(new C0195h(this));
            this.j = this.k.c.b.a(new a(aVar));
            return;
        }
        p0.z.c.i.f("c");
        throw null;
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
    public Collection<l0> a(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            return !e().contains(dVar) ? p0.v.l.f : (Collection) ((b.m) this.e).i(dVar);
        } else {
            p0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.k, p0.a.a.a.u0.j.w.j
    public p0.a.a.a.u0.b.h b(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar == null) {
            p0.z.c.i.f("location");
            throw null;
        } else if (o(dVar)) {
            return this.k.c.b(k(dVar));
        } else {
            if (this.d.keySet().contains(dVar)) {
                return this.g.i(dVar);
            }
            return null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
    public Collection<f0> d(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (bVar != null) {
            return !f().contains(dVar) ? p0.v.l.f : (Collection) ((b.m) this.f).i(dVar);
        } else {
            p0.z.c.i.f("location");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
    public Set<p0.a.a.a.u0.f.d> e() {
        return (Set) o0.k.a.a.b1(this.h, l[0]);
    }

    @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
    public Set<p0.a.a.a.u0.f.d> f() {
        return (Set) o0.k.a.a.b1(this.i, l[1]);
    }

    public abstract void g(Collection<k> collection, p0.z.b.l<? super p0.a.a.a.u0.f.d, Boolean> lVar);

    public final Collection<k> h(p0.a.a.a.u0.j.w.d dVar, p0.z.b.l<? super p0.a.a.a.u0.f.d, Boolean> lVar, p0.a.a.a.u0.c.a.b bVar) {
        if (dVar != null) {
            ArrayList arrayList = new ArrayList(0);
            d.a aVar = p0.a.a.a.u0.j.w.d.u;
            if (dVar.a(p0.a.a.a.u0.j.w.d.e)) {
                g(arrayList, lVar);
            }
            p0.a.a.a.u0.j.i iVar = p0.a.a.a.u0.j.i.f;
            if (dVar.a(p0.a.a.a.u0.j.w.d.i)) {
                Set<p0.a.a.a.u0.f.d> f2 = f();
                ArrayList arrayList2 = new ArrayList();
                for (p0.a.a.a.u0.f.d dVar2 : f2) {
                    if (lVar.i(dVar2).booleanValue()) {
                        arrayList2.addAll(d(dVar2, bVar));
                    }
                }
                p0.z.c.i.b(iVar, "MemberComparator.NameAnd…MemberComparator.INSTANCE");
                o0.k.a.a.O2(arrayList2, iVar);
                arrayList.addAll(arrayList2);
            }
            d.a aVar2 = p0.a.a.a.u0.j.w.d.u;
            if (dVar.a(p0.a.a.a.u0.j.w.d.h)) {
                Set<p0.a.a.a.u0.f.d> e2 = e();
                ArrayList arrayList3 = new ArrayList();
                for (p0.a.a.a.u0.f.d dVar3 : e2) {
                    if (lVar.i(dVar3).booleanValue()) {
                        arrayList3.addAll(a(dVar3, bVar));
                    }
                }
                p0.z.c.i.b(iVar, "MemberComparator.NameAnd…MemberComparator.INSTANCE");
                o0.k.a.a.O2(arrayList3, iVar);
                arrayList.addAll(arrayList3);
            }
            d.a aVar3 = p0.a.a.a.u0.j.w.d.u;
            if (dVar.a(p0.a.a.a.u0.j.w.d.k)) {
                for (p0.a.a.a.u0.f.d dVar4 : l()) {
                    if (lVar.i(dVar4).booleanValue()) {
                        p0.a.a.a.u0.m.o1.c.c(arrayList, this.k.c.b(k(dVar4)));
                    }
                }
            }
            d.a aVar4 = p0.a.a.a.u0.j.w.d.u;
            if (dVar.a(p0.a.a.a.u0.j.w.d.f)) {
                for (p0.a.a.a.u0.f.d dVar5 : this.d.keySet()) {
                    if (lVar.i(dVar5).booleanValue()) {
                        p0.a.a.a.u0.m.o1.c.c(arrayList, this.g.i(dVar5));
                    }
                }
            }
            return p0.a.a.a.u0.m.o1.c.q(arrayList);
        }
        p0.z.c.i.f("kindFilter");
        throw null;
    }

    public void i(p0.a.a.a.u0.f.d dVar, Collection<l0> collection) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        }
    }

    public void j(p0.a.a.a.u0.f.d dVar, Collection<f0> collection) {
        if (dVar == null) {
            p0.z.c.i.f("name");
            throw null;
        }
    }

    public abstract p0.a.a.a.u0.f.a k(p0.a.a.a.u0.f.d dVar);

    public final Set<p0.a.a.a.u0.f.d> l() {
        return (Set) o0.k.a.a.b1(this.j, l[2]);
    }

    public abstract Set<p0.a.a.a.u0.f.d> m();

    public abstract Set<p0.a.a.a.u0.f.d> n();

    public boolean o(p0.a.a.a.u0.f.d dVar) {
        return l().contains(dVar);
    }

    public final Map<p0.a.a.a.u0.f.d, byte[]> p(Map<p0.a.a.a.u0.f.d, ? extends Collection<? extends p0.a.a.a.u0.h.a>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.k.a.a.h2(map.size()));
        for (T t : map.entrySet()) {
            Object key = t.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<p0.a.a.a.u0.h.a> iterable = (Iterable) t.getValue();
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (p0.a.a.a.u0.h.a aVar : iterable) {
                int b2 = aVar.b();
                int g2 = p0.a.a.a.u0.h.e.g(b2) + b2;
                if (g2 > 4096) {
                    g2 = 4096;
                }
                p0.a.a.a.u0.h.e k2 = p0.a.a.a.u0.h.e.k(byteArrayOutputStream, g2);
                k2.y(b2);
                aVar.e(k2);
                k2.j();
                arrayList.add(t.a);
            }
            linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap;
    }
}
