package p0.a;

import p0.z.c.f;
import p0.z.c.i;

public final class m {
    public static final m c = new m(null, null);
    public static final a d = new a(null);
    public final n a;
    public final k b;

    public static final class a {
        public a(f fVar) {
        }
    }

    public m(n nVar, k kVar) {
        this.a = nVar;
        this.b = kVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return i.a(this.a, mVar.a) && i.a(this.b, mVar.b);
    }

    public int hashCode() {
        n nVar = this.a;
        int i = 0;
        int hashCode = (nVar != null ? nVar.hashCode() : 0) * 31;
        k kVar = this.b;
        if (kVar != null) {
            i = kVar.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("KTypeProjection(variance=");
        s.append(this.a);
        s.append(", type=");
        s.append(this.b);
        s.append(")");
        return s.toString();
    }
}
