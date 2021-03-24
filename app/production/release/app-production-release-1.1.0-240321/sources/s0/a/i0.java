package s0.a;

import o0.b.a.a.a;
import p0.q;
import p0.z.c.i;
import s0.a.a.f;
import s0.a.a.h;

public final class i0 extends f implements y {
    @Override // s0.a.y
    public boolean a() {
        return true;
    }

    @Override // s0.a.y
    public i0 c() {
        return this;
    }

    public final String o(String str) {
        StringBuilder w = a.w("List{", str, "}[");
        Object j = j();
        if (j != null) {
            boolean z = true;
            for (h hVar = (h) j; !i.a(hVar, this); hVar = hVar.k()) {
                if (hVar instanceof f0) {
                    f0 f0Var = (f0) hVar;
                    if (z) {
                        z = false;
                    } else {
                        w.append(", ");
                    }
                    w.append(f0Var);
                }
            }
            w.append("]");
            String sb = w.toString();
            i.b(sb, "StringBuilder().apply(builderAction).toString()");
            return sb;
        }
        throw new q("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    @Override // s0.a.a.h
    public String toString() {
        return r.a ? o("Active") : super.toString();
    }
}
