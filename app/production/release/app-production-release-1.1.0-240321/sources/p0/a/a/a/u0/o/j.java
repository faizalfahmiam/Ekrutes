package p0.a.a.a.u0.o;

import o0.b.a.a.a;
import p0.z.c.i;

public final class j {
    public final String a;
    public final int b;

    public j(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return i.a(this.a, jVar.a) && this.b == jVar.b;
    }

    public int hashCode() {
        String str = this.a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.b;
    }

    public String toString() {
        StringBuilder s = a.s("NumberWithRadix(number=");
        s.append(this.a);
        s.append(", radix=");
        return a.k(s, this.b, ")");
    }
}
