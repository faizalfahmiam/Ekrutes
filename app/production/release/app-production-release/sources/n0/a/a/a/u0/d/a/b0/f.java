package n0.a.a.a.u0.d.a.b0;

import java.util.Iterator;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.a1.c;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.d.a.d0.d;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.l.e;
import n0.c0.e;
import n0.c0.q;
import n0.c0.r;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class f implements h {
    public final e<n0.a.a.a.u0.d.a.d0.a, c> f;
    public final h g;
    public final d h;

    public static final class a extends j implements l<n0.a.a.a.u0.d.a.d0.a, c> {
        public final /* synthetic */ f g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(f fVar) {
            super(1);
            this.g = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public c i(n0.a.a.a.u0.d.a.d0.a aVar) {
            n0.a.a.a.u0.d.a.d0.a aVar2 = aVar;
            if (aVar2 != null) {
                return n0.a.a.a.u0.d.a.z.c.k.b(aVar2, this.g.g);
            }
            i.f("annotation");
            throw null;
        }
    }

    public f(h hVar, d dVar) {
        if (hVar == null) {
            i.f("c");
            throw null;
        } else if (dVar != null) {
            this.g = hVar;
            this.h = dVar;
            this.f = hVar.c.a.h(new a(this));
        } else {
            i.f("annotationOwner");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        return this.h.r().isEmpty() && !this.h.s();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        n0.c0.h g2 = q.g(n0.v.f.d(this.h.r()), this.f);
        n0.a.a.a.u0.d.a.z.c cVar = n0.a.a.a.u0.d.a.z.c.k;
        b bVar = g.k.t;
        i.b(bVar, "KotlinBuiltIns.FQ_NAMES.deprecated");
        return new e.a((n0.c0.e) q.d(q.i(g2, cVar.a(bVar, this.h, this.g)), r.g));
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public c k(b bVar) {
        c i;
        if (bVar != null) {
            n0.a.a.a.u0.d.a.d0.a k = this.h.k(bVar);
            return (k == null || (i = this.f.i(k)) == null) ? n0.a.a.a.u0.d.a.z.c.k.a(bVar, this.h, this.g) : i;
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.h
    public boolean q(b bVar) {
        if (bVar != null) {
            return m0.k.a.a.f1(this, bVar);
        }
        i.f("fqName");
        throw null;
    }
}
