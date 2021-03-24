package o0.h.d.v.r.f.d;

import o0.h.d.s.a;

public final class b extends f {
    public b(a aVar) {
        super(aVar);
    }

    @Override // o0.h.d.v.r.f.d.i
    public void d(StringBuilder sb, int i) {
        sb.append(i < 10000 ? "(3202)" : "(3203)");
    }

    @Override // o0.h.d.v.r.f.d.i
    public int e(int i) {
        return i < 10000 ? i : i - 10000;
    }
}
