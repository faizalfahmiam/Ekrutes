package s0.h.j;

import m0.b.a.a.a;

public final class c {
    public final Object a;

    public c(Object obj) {
        this.a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.a;
        Object obj3 = ((c) obj).a;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder s = a.s("DisplayCutoutCompat{");
        s.append(this.a);
        s.append("}");
        return s.toString();
    }
}
