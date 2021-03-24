package n0;

import java.io.Serializable;
import m0.b.a.a.a;
import n0.z.c.i;

public final class p<A, B, C> implements Serializable {
    public final A f;
    public final B g;
    public final C h;

    public p(A a, B b, C c) {
        this.f = a;
        this.g = b;
        this.h = c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return i.a(this.f, pVar.f) && i.a(this.g, pVar.g) && i.a(this.h, pVar.h);
    }

    public int hashCode() {
        A a = this.f;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.g;
        int hashCode2 = (hashCode + (b != null ? b.hashCode() : 0)) * 31;
        C c = this.h;
        if (c != null) {
            i = c.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder q = a.q('(');
        q.append((Object) this.f);
        q.append(", ");
        q.append((Object) this.g);
        q.append(", ");
        q.append((Object) this.h);
        q.append(')');
        return q.toString();
    }
}
