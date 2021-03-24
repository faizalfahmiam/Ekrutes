package n0.v;

import m0.b.a.a.a;
import n0.z.c.i;

public final class o<T> {
    public final int a;
    public final T b;

    public o(int i, T t) {
        this.a = i;
        this.b = t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a == oVar.a && i.a(this.b, oVar.b);
    }

    public int hashCode() {
        int i = this.a * 31;
        T t = this.b;
        return i + (t != null ? t.hashCode() : 0);
    }

    public String toString() {
        StringBuilder s = a.s("IndexedValue(index=");
        s.append(this.a);
        s.append(", value=");
        s.append((Object) this.b);
        s.append(")");
        return s.toString();
    }
}
