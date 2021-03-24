package p0.a.a.a.u0.m;

import java.util.Collection;
import java.util.Set;
import o0.b.a.a.a;
import p0.a.a.a.u0.j.s.o;
import p0.a.a.a.u0.m.l1.b;
import p0.a.a.a.u0.m.n1.g;
import p0.z.b.q;
import p0.z.c.i;
import p0.z.c.j;

public final class e extends j implements q<g, g, Boolean, Boolean> {
    public final /* synthetic */ g g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(3);
        this.g = gVar;
    }

    public final boolean a(g gVar, g gVar2, boolean z) {
        boolean z2;
        if (gVar == null) {
            i.f("integerLiteralType");
            throw null;
        } else if (gVar2 != null) {
            p0.a.a.a.u0.m.n1.j d = ((b) this.g).d(gVar);
            if (d instanceof o) {
                Set<d0> set = ((o) d).c;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    for (T t : set) {
                        if (i.a(this.g.o(t), ((b) this.g).d(gVar2)) || (z && f.f(this.g, gVar2, t))) {
                            z2 = true;
                            continue;
                        } else {
                            z2 = false;
                            continue;
                        }
                        if (z2) {
                            return true;
                        }
                    }
                }
                return false;
            }
            throw new IllegalArgumentException(a.n(gVar, a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
        } else {
            i.f("type");
            throw null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.q
    public /* bridge */ /* synthetic */ Boolean g(g gVar, g gVar2, Boolean bool) {
        return Boolean.valueOf(a(gVar, gVar2, bool.booleanValue()));
    }
}
