package p0.a.a.a.u0.d.a;

import java.util.Map;
import o0.k.a.a;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.f.d;
import p0.q;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class c extends j implements l<b, Boolean> {
    public final /* synthetic */ l0 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(l0 l0Var) {
        super(1);
        this.g = l0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public Boolean i(b bVar) {
        if (bVar != null) {
            d dVar = d.f;
            Map<String, d> map = d.c;
            String G = a.G(this.g);
            if (map != null) {
                return Boolean.valueOf(map.containsKey(G));
            }
            throw new q("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        }
        i.f("it");
        throw null;
    }
}
