package n0.a.a.a.u0.m.l1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.o1.c;
import n0.a.a.a.u0.m.y0;
import n0.g;
import n0.h;
import n0.q;
import n0.v.l;
import n0.z.c.i;

public final class j implements n0.a.a.a.u0.j.r.a.b {
    public final g a;
    public final y0 b;
    public n0.z.b.a<? extends List<? extends i1>> c;
    public final j d;
    public final r0 e;

    public static final class a extends n0.z.c.j implements n0.z.b.a<List<? extends i1>> {
        public final /* synthetic */ j g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j jVar) {
            super(0);
            this.g = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends i1> invoke() {
            n0.z.b.a<? extends List<? extends i1>> aVar = this.g.c;
            if (aVar != null) {
                return (List) aVar.invoke();
            }
            return null;
        }
    }

    public static final class b extends n0.z.c.j implements n0.z.b.a<List<? extends i1>> {
        public final /* synthetic */ j g;
        public final /* synthetic */ f h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(j jVar, f fVar) {
            super(0);
            this.g = jVar;
            this.h = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends i1> invoke() {
            Iterable<i1> iterable = (List) this.g.a.getValue();
            if (iterable == null) {
                iterable = l.f;
            }
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(iterable, 10));
            for (i1 i1Var : iterable) {
                arrayList.add(i1Var.b1(this.h));
            }
            return arrayList;
        }
    }

    public j(y0 y0Var, n0.z.b.a<? extends List<? extends i1>> aVar, j jVar, r0 r0Var) {
        if (y0Var != null) {
            this.b = y0Var;
            this.c = aVar;
            this.d = jVar;
            this.e = r0Var;
            this.a = m0.k.a.a.X1(h.PUBLICATION, new a(this));
            return;
        }
        i.f("projection");
        throw null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(y0 y0Var, n0.z.b.a aVar, j jVar, r0 r0Var, int i) {
        this(y0Var, (i & 2) != 0 ? null : aVar, (i & 4) != 0 ? null : jVar, (i & 8) != 0 ? null : r0Var);
    }

    @Override // n0.a.a.a.u0.m.v0
    public boolean b() {
        return false;
    }

    @Override // n0.a.a.a.u0.j.r.a.b
    public y0 c() {
        return this.b;
    }

    @Override // n0.a.a.a.u0.m.v0
    public n0.a.a.a.u0.b.h d() {
        return null;
    }

    @Override // n0.a.a.a.u0.m.v0
    public Collection e() {
        List list = (List) this.a.getValue();
        return list != null ? list : l.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!i.a(j.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            j jVar = (j) obj;
            j jVar2 = this.d;
            if (jVar2 == null) {
                jVar2 = this;
            }
            j jVar3 = jVar.d;
            if (jVar3 != null) {
                jVar = jVar3;
            }
            return jVar2 == jVar;
        }
        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
    }

    @Override // n0.a.a.a.u0.m.v0
    public List<r0> f() {
        return l.f;
    }

    /* renamed from: g */
    public j a(f fVar) {
        b bVar = null;
        if (fVar != null) {
            y0 a2 = this.b.a(fVar);
            i.b(a2, "projection.refine(kotlinTypeRefiner)");
            if (this.c != null) {
                bVar = new b(this, fVar);
            }
            j jVar = this.d;
            if (jVar == null) {
                jVar = this;
            }
            return new j(a2, bVar, jVar, this.e);
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    public int hashCode() {
        j jVar = this.d;
        return jVar != null ? jVar.hashCode() : super.hashCode();
    }

    @Override // n0.a.a.a.u0.m.v0
    public n0.a.a.a.u0.a.g t() {
        d0 b2 = this.b.b();
        i.b(b2, "projection.type");
        return c.E(b2);
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("CapturedType(");
        s.append(this.b);
        s.append(')');
        return s.toString();
    }
}
