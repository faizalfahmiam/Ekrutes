package n0.a.a.a.u0.j.u;

import java.util.Iterator;
import java.util.LinkedHashSet;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.j.g;
import n0.a.a.a.u0.j.w.d;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.m.d0;
import n0.t;
import n0.z.b.p;
import n0.z.c.j;

public final class a extends j implements p<i, Boolean, t> {
    public final /* synthetic */ e g;
    public final /* synthetic */ LinkedHashSet h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(e eVar, LinkedHashSet linkedHashSet) {
        super(2);
        this.g = eVar;
        this.h = linkedHashSet;
    }

    public final void a(i iVar, boolean z) {
        boolean z2;
        if (iVar != null) {
            for (k kVar : m0.k.a.a.z0(iVar, d.p, null, 2, null)) {
                if (kVar instanceof e) {
                    e eVar = (e) kVar;
                    e eVar2 = this.g;
                    n0.a.a.a.u0.f.d dVar = g.a;
                    if (eVar == null) {
                        g.a(24);
                        throw null;
                    } else if (eVar2 != null) {
                        Iterator<d0> it = eVar.l().e().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (g.u(it.next(), eVar2.a())) {
                                    z2 = true;
                                    break;
                                }
                            } else {
                                z2 = false;
                                break;
                            }
                        }
                        if (z2) {
                            this.h.add(kVar);
                        }
                        if (z) {
                            i u02 = eVar.u0();
                            n0.z.c.i.b(u02, "descriptor.unsubstitutedInnerClassesScope");
                            a(u02, z);
                        }
                    } else {
                        g.a(25);
                        throw null;
                    }
                }
            }
            return;
        }
        n0.z.c.i.f("scope");
        throw null;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public /* bridge */ /* synthetic */ t h(i iVar, Boolean bool) {
        a(iVar, bool.booleanValue());
        return t.a;
    }
}
