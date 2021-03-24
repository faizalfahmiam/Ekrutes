package n0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.p0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.l.g;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.l1.n;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public abstract class h implements v0 {
    public final g<b> a;

    public final class a implements v0 {
        public final n0.g a = m0.k.a.a.X1(n0.h.PUBLICATION, new C0185a(this));
        public final f b;

        /* renamed from: n0.a.a.a.u0.m.h$a$a  reason: collision with other inner class name */
        public static final class C0185a extends j implements n0.z.b.a<List<? extends d0>> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0185a(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public List<? extends d0> invoke() {
                a aVar = this.g;
                f fVar = aVar.b;
                List<d0> l = h.this.e();
                w.a<n<f>> aVar2 = n0.a.a.a.u0.m.l1.g.a;
                if (fVar == null) {
                    i.f("$this$refineTypes");
                    throw null;
                } else if (l != null) {
                    ArrayList arrayList = new ArrayList(m0.k.a.a.A(l, 10));
                    Iterator<T> it = l.iterator();
                    while (it.hasNext()) {
                        arrayList.add(fVar.g(it.next()));
                    }
                    return arrayList;
                } else {
                    i.f("types");
                    throw null;
                }
            }
        }

        public a(f fVar) {
            this.b = fVar;
        }

        @Override // n0.a.a.a.u0.m.v0
        public v0 a(f fVar) {
            return h.this.a(fVar);
        }

        @Override // n0.a.a.a.u0.m.v0
        public boolean b() {
            return h.this.b();
        }

        @Override // n0.a.a.a.u0.m.v0
        public n0.a.a.a.u0.b.h d() {
            return h.this.d();
        }

        @Override // n0.a.a.a.u0.m.v0
        public Collection e() {
            return (List) this.a.getValue();
        }

        public boolean equals(Object obj) {
            return h.this.equals(obj);
        }

        @Override // n0.a.a.a.u0.m.v0
        public List<r0> f() {
            List<r0> f = h.this.f();
            i.b(f, "this@AbstractTypeConstructor.parameters");
            return f;
        }

        public int hashCode() {
            return h.this.hashCode();
        }

        @Override // n0.a.a.a.u0.m.v0
        public n0.a.a.a.u0.a.g t() {
            n0.a.a.a.u0.a.g t = h.this.t();
            i.b(t, "this@AbstractTypeConstructor.builtIns");
            return t;
        }

        public String toString() {
            return h.this.toString();
        }
    }

    public static final class b {
        public List<? extends d0> a;
        public final Collection<d0> b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends n0.a.a.a.u0.m.d0> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Collection<? extends d0> collection) {
            if (collection != 0) {
                this.b = collection;
                this.a = m0.k.a.a.c2(w.c);
                return;
            }
            i.f("allSupertypes");
            throw null;
        }
    }

    public static final class c extends j implements n0.z.b.a<b> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(h hVar) {
            super(0);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public b invoke() {
            return new b(this.g.h());
        }
    }

    public static final class d extends j implements l<Boolean, b> {
        public static final d g = new d();

        public d() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public b i(Boolean bool) {
            bool.booleanValue();
            return new b(m0.k.a.a.c2(w.c));
        }
    }

    public static final class e extends j implements l<b, t> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(h hVar) {
            super(1);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(b bVar) {
            b bVar2 = bVar;
            List<? extends d0> list = null;
            if (bVar2 != null) {
                Collection<d0> a = this.g.k().a(this.g, bVar2.b, new k(this), new l(this));
                if (a.isEmpty()) {
                    d0 i = this.g.i();
                    a = i != null ? m0.k.a.a.c2(i) : null;
                    if (a == null) {
                        a = n0.v.l.f;
                    }
                }
                this.g.k().a(this.g, a, new i(this), new j(this));
                if (a instanceof List) {
                    list = a;
                }
                List<? extends d0> list2 = list;
                if (list2 == null) {
                    list2 = n0.v.f.V(a);
                }
                bVar2.a = list2;
                return t.a;
            }
            i.f("supertypes");
            throw null;
        }
    }

    public h(n0.a.a.a.u0.l.j jVar) {
        if (jVar != null) {
            this.a = jVar.d(new c(this), d.g, new e(this));
        } else {
            i.f("storageManager");
            throw null;
        }
    }

    public static final Collection g(h hVar, v0 v0Var, boolean z) {
        Objects.requireNonNull(hVar);
        h hVar2 = (h) (!(v0Var instanceof h) ? null : v0Var);
        if (hVar2 != null) {
            return n0.v.f.I(((b) hVar2.a.invoke()).b, hVar2.j(z));
        }
        Collection<d0> e2 = v0Var.e();
        i.b(e2, "supertypes");
        return e2;
    }

    @Override // n0.a.a.a.u0.m.v0
    public v0 a(f fVar) {
        return new a(fVar);
    }

    @Override // n0.a.a.a.u0.m.v0
    public abstract n0.a.a.a.u0.b.h d();

    public abstract Collection<d0> h();

    public d0 i() {
        return null;
    }

    public Collection<d0> j(boolean z) {
        return n0.v.l.f;
    }

    public abstract p0 k();

    /* JADX DEBUG: Type inference failed for r0v3. Raw type applied. Possible types: java.util.List<? extends n0.a.a.a.u0.m.d0>, java.util.List<n0.a.a.a.u0.m.d0> */
    /* renamed from: l */
    public List<d0> e() {
        return ((b) this.a.invoke()).a;
    }

    public void m(d0 d0Var) {
    }
}
