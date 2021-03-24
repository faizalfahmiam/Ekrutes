package m0.h.d.v.r.f.d;

import m0.h.d.j;
import m0.h.d.s.a;

public final class c extends h {
    public c(a aVar) {
        super(aVar);
    }

    @Override // m0.h.d.v.r.f.d.j
    public String a() {
        if (this.a.g >= 48) {
            StringBuilder sb = new StringBuilder();
            b(sb, 8);
            int c = this.b.c(48, 2);
            sb.append("(392");
            sb.append(c);
            sb.append(')');
            sb.append(this.b.b(50, null).b);
            return sb.toString();
        }
        throw j.h;
    }
}
