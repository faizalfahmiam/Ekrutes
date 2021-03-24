package c1.a.c.h;

import o0.b.a.a.a;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;

public final class b<T> {
    public final l<T, t> a = null;

    public b() {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof b) && i.a(this.a, ((b) obj).a);
        }
        return true;
    }

    public int hashCode() {
        l<T, t> lVar = this.a;
        if (lVar != null) {
            return lVar.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder s = a.s("Callbacks(onClose=");
        s.append(this.a);
        s.append(")");
        return s.toString();
    }

    public b(l lVar, int i) {
        int i2 = i & 1;
    }
}
