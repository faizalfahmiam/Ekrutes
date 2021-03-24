package n0.a.a.a.u0.j.s;

import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.f.a;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.z.c.i;

public final class a0 extends b0<Short> {
    public a0(short s) {
        super(Short.valueOf(s));
    }

    @Override // n0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        k0 p;
        if (wVar != null) {
            a aVar = g.k.e0;
            i.b(aVar, "KotlinBuiltIns.FQ_NAMES.uShort");
            e h0 = m0.k.a.a.h0(wVar, aVar);
            if (h0 != null && (p = h0.p()) != null) {
                return p;
            }
            k0 d = n0.a.a.a.u0.m.w.d("Unsigned type UShort not found");
            i.b(d, "ErrorUtils.createErrorTy…d type UShort not found\")");
            return d;
        }
        i.f("module");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.s.g
    public String toString() {
        return ((int) this.a.shortValue()) + ".toUShort()";
    }
}
