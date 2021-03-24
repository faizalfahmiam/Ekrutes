package n0.a.a.a.u0.d.a;

import m0.b.a.a.a;
import n0.a.a.a.u0.f.d;
import n0.z.c.i;

public final class v {
    public final d a;
    public final String b;

    public v(d dVar, String str) {
        if (str != null) {
            this.a = dVar;
            this.b = str;
            return;
        }
        i.f("signature");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return i.a(this.a, vVar.a) && i.a(this.b, vVar.b);
    }

    public int hashCode() {
        d dVar = this.a;
        int i = 0;
        int hashCode = (dVar != null ? dVar.hashCode() : 0) * 31;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("NameAndSignature(name=");
        s.append(this.a);
        s.append(", signature=");
        return a.l(s, this.b, ")");
    }
}
