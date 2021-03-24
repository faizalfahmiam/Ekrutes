package p0.a.a.a.u0.k.b;

import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.b.z;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.k.b.f0.c;
import p0.a.a.a.u0.l.e;
import p0.a.a.a.u0.l.j;
import p0.v.f;
import p0.v.n;
import p0.z.b.l;
import p0.z.c.i;

public abstract class a implements z {
    public j a;
    public final e<b, y> b;
    public final j c;
    public final s d;
    public final w e;

    /* renamed from: p0.a.a.a.u0.k.b.a$a  reason: collision with other inner class name */
    public static final class C0191a extends p0.z.c.j implements l<b, n> {
        public final /* synthetic */ a g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0191a(a aVar) {
            super(1);
            this.g = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public n i(b bVar) {
            b bVar2 = bVar;
            if (bVar2 != null) {
                p0.a.a.a.u0.a.p.j jVar = (p0.a.a.a.u0.a.p.j) this.g;
                InputStream b = jVar.d.b(bVar2);
                c P0 = b != null ? c.P0(bVar2, jVar.c, jVar.e, b, false) : null;
                if (P0 == null) {
                    return null;
                }
                j jVar2 = this.g.a;
                if (jVar2 != null) {
                    P0.J0(jVar2);
                    return P0;
                }
                i.g("components");
                throw null;
            }
            i.f("fqName");
            throw null;
        }
    }

    public a(j jVar, s sVar, w wVar) {
        this.c = jVar;
        this.d = sVar;
        this.e = wVar;
        this.b = jVar.h(new C0191a(this));
    }

    @Override // p0.a.a.a.u0.b.z
    public List<y> a(b bVar) {
        return f.C(this.b.i(bVar));
    }

    @Override // p0.a.a.a.u0.b.z
    public Collection<b> x(b bVar, l<? super d, Boolean> lVar) {
        return n.f;
    }
}
