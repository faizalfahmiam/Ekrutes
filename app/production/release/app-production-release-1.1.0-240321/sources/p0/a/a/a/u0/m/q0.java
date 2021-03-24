package p0.a.a.a.u0.m;

import java.util.List;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.r0;
import p0.q;
import p0.z.c.i;

public final class q0 extends x0 {
    public final /* synthetic */ List c;

    public q0(List list) {
        this.c = list;
    }

    @Override // p0.a.a.a.u0.m.x0
    public y0 h(v0 v0Var) {
        if (v0Var == null) {
            i.f("key");
            throw null;
        } else if (!this.c.contains(v0Var)) {
            return null;
        } else {
            h d = v0Var.d();
            if (d != null) {
                return f1.m((r0) d);
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        }
    }
}
