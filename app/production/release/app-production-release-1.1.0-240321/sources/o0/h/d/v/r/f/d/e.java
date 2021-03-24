package o0.h.d.v.r.f.d;

import o0.h.d.j;
import o0.h.d.s.a;

public final class e extends i {
    public final String c;
    public final String d;

    public e(a aVar, String str, String str2) {
        super(aVar);
        this.c = str2;
        this.d = str;
    }

    @Override // o0.h.d.v.r.f.d.j
    public String a() {
        if (this.a.g == 84) {
            StringBuilder sb = new StringBuilder();
            b(sb, 8);
            f(sb, 48, 20);
            int d2 = s.d(this.b.a, 68, 16);
            if (d2 != 38400) {
                sb.append('(');
                sb.append(this.c);
                sb.append(')');
                int i = d2 % 32;
                int i2 = d2 / 32;
                int i3 = (i2 % 12) + 1;
                int i4 = i2 / 12;
                if (i4 / 10 == 0) {
                    sb.append('0');
                }
                sb.append(i4);
                if (i3 / 10 == 0) {
                    sb.append('0');
                }
                sb.append(i3);
                if (i / 10 == 0) {
                    sb.append('0');
                }
                sb.append(i);
            }
            return sb.toString();
        }
        throw j.h;
    }

    @Override // o0.h.d.v.r.f.d.i
    public void d(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.d);
        sb.append(i / 100000);
        sb.append(')');
    }

    @Override // o0.h.d.v.r.f.d.i
    public int e(int i) {
        return i % 100000;
    }
}
