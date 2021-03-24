package m0.h.d.v.r.f.d;

import m0.h.d.j;
import m0.h.d.s.a;

public final class d extends h {
    public d(a aVar) {
        super(aVar);
    }

    @Override // m0.h.d.v.r.f.d.j
    public String a() {
        if (this.a.g >= 48) {
            StringBuilder sb = new StringBuilder();
            b(sb, 8);
            int c = this.b.c(48, 2);
            sb.append("(393");
            sb.append(c);
            sb.append(')');
            int c2 = this.b.c(50, 10);
            if (c2 / 100 == 0) {
                sb.append('0');
            }
            if (c2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(c2);
            sb.append(this.b.b(60, null).b);
            return sb.toString();
        }
        throw j.h;
    }
}
