package p0.a.a.a.u0.j.s;

import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;
import p0.z.c.i;

public final class y extends b0<Integer> {
    public y(int i) {
        super(Integer.valueOf(i));
    }

    @Override // p0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        k0 p;
        if (wVar != null) {
            a aVar = g.k.f0;
            i.b(aVar, "KotlinBuiltIns.FQ_NAMES.uInt");
            e h0 = o0.k.a.a.h0(wVar, aVar);
            if (h0 != null && (p = h0.p()) != null) {
                return p;
            }
            k0 d = p0.a.a.a.u0.m.w.d("Unsigned type UInt not found");
            i.b(d, "ErrorUtils.createErrorTy…ned type UInt not found\")");
            return d;
        }
        i.f("module");
        throw null;
    }

    @Override // p0.a.a.a.u0.j.s.g
    public String toString() {
        return this.a.intValue() + ".toUInt()";
    }
}
