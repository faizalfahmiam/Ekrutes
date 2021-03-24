package m0.a.a.e.h;

import m0.h.c.z.b;
import n0.z.c.i;

public final class a<T> {
    @b("status")
    public final boolean a = false;
    @b("message")
    public final String b = null;
    @b("data")
    public final T c = null;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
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
        T t = this.c;
        if (t != null) {
            i5 = t.hashCode();
        }
        return hashCode + i5;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("ApiDataResponse(status=");
        s.append(this.a);
        s.append(", message=");
        s.append(this.b);
        s.append(", data=");
        s.append((Object) this.c);
        s.append(")");
        return s.toString();
    }
}
