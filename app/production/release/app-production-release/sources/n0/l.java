package n0;

import java.io.Serializable;
import m0.b.a.a.a;
import n0.z.c.i;

public final class l<A, B> implements Serializable {
    public final A f;
    public final B g;

    public l(A a, B b) {
        this.f = a;
        this.g = b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return i.a(this.f, lVar.f) && i.a(this.g, lVar.g);
    }

    public int hashCode() {
        A a = this.f;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.g;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder q = a.q('(');
        q.append((Object) this.f);
        q.append(", ");
        q.append((Object) this.g);
        q.append(')');
        return q.toString();
    }
}
