package o0.a.a.e.h;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class d {
    @b("status")
    public final boolean a = false;
    @b("message")
    public final String b = null;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && i.a(this.b, dVar.b);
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
        return i4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder s = a.s("ApiResponse(status=");
        s.append(this.a);
        s.append(", message=");
        return a.l(s, this.b, ")");
    }
}
