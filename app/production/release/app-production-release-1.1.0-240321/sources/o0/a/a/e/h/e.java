package o0.a.a.e.h;

import java.util.List;
import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class e {
    @b("status")
    public final boolean a = false;
    @b("message")
    public final String b = null;
    @b("data")
    public List<? extends Object> c = null;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && i.a(this.b, eVar.b) && i.a(this.c, eVar.c);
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
        String str = this.b;
        int i5 = 0;
        int hashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        List<? extends Object> list = this.c;
        if (list != null) {
            i5 = list.hashCode();
        }
        return hashCode + i5;
    }

    public String toString() {
        StringBuilder s = a.s("ApiResponseArray(status=");
        s.append(this.a);
        s.append(", message=");
        s.append(this.b);
        s.append(", data=");
        s.append(this.c);
        s.append(")");
        return s.toString();
    }
}
