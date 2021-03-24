package p0.a.a.a.u0.a.o;

import java.util.List;
import o0.k.a.a;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.j.w.e;
import p0.a.a.a.u0.l.j;
import p0.q;
import p0.v.l;

public final class c extends e {
    public c(j jVar, b bVar) {
        super(jVar, bVar);
    }

    @Override // p0.a.a.a.u0.j.w.e
    public List<s> g() {
        boolean z;
        b bVar;
        p0.a.a.a.u0.b.e eVar = this.c;
        if (eVar != null) {
            int ordinal = ((b) eVar).o.ordinal();
            if (ordinal != 0) {
                z = true;
                if (ordinal != 1) {
                    return l.f;
                }
                bVar = (b) this.c;
            } else {
                bVar = (b) this.c;
                z = false;
            }
            return a.c2(d.g1(bVar, z));
        }
        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
    }
}
