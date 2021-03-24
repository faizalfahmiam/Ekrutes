package p0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.j.w.n;
import p0.a.a.a.u0.m.l1.f;
import p0.q;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class b0 implements v0 {
    public final LinkedHashSet<d0> a;
    public final int b;

    public static final class a extends j implements l<f, k0> {
        public final /* synthetic */ b0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(b0 b0Var) {
            super(1);
            this.g = b0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public k0 i(f fVar) {
            f fVar2 = fVar;
            if (fVar2 != null) {
                return this.g.a(fVar2).g();
            }
            i.f("kotlinTypeRefiner");
            throw null;
        }
    }

    public b0(Collection<? extends d0> collection) {
        collection.isEmpty();
        LinkedHashSet<d0> linkedHashSet = new LinkedHashSet<>(collection);
        this.a = linkedHashSet;
        this.b = linkedHashSet.hashCode();
    }

    @Override // p0.a.a.a.u0.m.v0
    public boolean b() {
        return false;
    }

    @Override // p0.a.a.a.u0.m.v0
    public h d() {
        return null;
    }

    @Override // p0.a.a.a.u0.m.v0
    public Collection<d0> e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        return i.a(this.a, ((b0) obj).a);
    }

    @Override // p0.a.a.a.u0.m.v0
    public List<r0> f() {
        return p0.v.l.f;
    }

    public final k0 g() {
        Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
        p0.a.a.a.u0.b.a1.h hVar = h.a.a;
        p0.v.l lVar = p0.v.l.f;
        return e0.g(hVar, this, lVar, false, n.a.a("member scope for intersection type " + this, this.a), new a(this));
    }

    /* renamed from: h */
    public b0 a(f fVar) {
        if (fVar != null) {
            LinkedHashSet<d0> linkedHashSet = this.a;
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(linkedHashSet, 10));
            Iterator<T> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Y0(fVar));
            }
            return new b0(arrayList);
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    public int hashCode() {
        return this.b;
    }

    @Override // p0.a.a.a.u0.m.v0
    public g t() {
        g t = this.a.iterator().next().W0().t();
        i.b(t, "intersectedTypes.iterato…xt().constructor.builtIns");
        return t;
    }

    public String toString() {
        List c;
        LinkedHashSet<d0> linkedHashSet = this.a;
        c0 c0Var = new c0();
        if (linkedHashSet != null) {
            if (linkedHashSet.size() <= 1) {
                c = p0.v.f.V(linkedHashSet);
            } else {
                Object[] array = linkedHashSet.toArray(new Object[0]);
                if (array != null) {
                    p0.v.f.R(array, c0Var);
                    c = p0.v.f.c(array);
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            return p0.v.f.x(c, " & ", "{", "}", 0, null, null, 56);
        }
        i.f("$this$sortedWith");
        throw null;
    }
}
