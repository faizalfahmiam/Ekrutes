package m0.a.a.e.h;

import java.util.List;
import m0.b.a.a.a;
import n0.z.c.i;

public final class b<T> {
    @m0.h.c.z.b("status")
    public final boolean a = false;
    @m0.h.c.z.b("total")
    public final Integer b = 0;
    @m0.h.c.z.b("message")
    public final String c = null;
    @m0.h.c.z.b("data")
    public final List<T> d = null;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d);
    }

    public int hashCode() {
        boolean z = this.a;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = i * 31;
        Integer num = this.b;
        int i5 = 0;
        int hashCode = (i4 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.c;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<T> list = this.d;
        if (list != null) {
            i5 = list.hashCode();
        }
        return hashCode2 + i5;
    }

    public String toString() {
        StringBuilder s = a.s("ApiListResponse(status=");
        s.append(this.a);
        s.append(", total=");
        s.append(this.b);
        s.append(", message=");
        s.append(this.c);
        s.append(", data=");
        s.append(this.d);
        s.append(")");
        return s.toString();
    }
}
