package n0.a.a.a.u0.d.a.b0;

import java.util.Collection;
import java.util.List;
import n0.a.a.a.u0.b.z;
import n0.a.a.a.u0.d.a.b0.m;
import n0.a.a.a.u0.d.a.b0.n.i;
import n0.a.a.a.u0.d.a.d0.t;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.l.b;
import n0.d;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.j;

public final class g implements z {
    public final h a;
    public final n0.a.a.a.u0.l.a<b, i> b;

    public static final class a extends j implements n0.z.b.a<i> {
        public final /* synthetic */ g g;
        public final /* synthetic */ t h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(g gVar, t tVar) {
            super(0);
            this.g = gVar;
            this.h = tVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public i invoke() {
            return new i(this.g.a, this.h);
        }
    }

    public g(c cVar) {
        this.a = new h(cVar, m.a.a, new d(null));
        this.b = cVar.a.e();
    }

    @Override // n0.a.a.a.u0.b.z
    public List<i> a(b bVar) {
        return f.C(b(bVar));
    }

    public final i b(b bVar) {
        t a2 = this.a.c.b.a(bVar);
        if (a2 == null) {
            return null;
        }
        return (i) ((b.d) this.b).d(bVar, new a(this, a2));
    }

    @Override // n0.a.a.a.u0.b.z
    public Collection x(n0.a.a.a.u0.f.b bVar, l lVar) {
        i b2 = b(bVar);
        List list = b2 != null ? (List) b2.n.invoke() : null;
        return list != null ? list : n0.v.l.f;
    }
}
