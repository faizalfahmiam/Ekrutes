package n0.a.a.a.u0.d.a.e0;

import m0.b.a.a.a;
import n0.a.a.a.u0.m.d0;
import n0.z.c.i;

public final class v {
    public final d0 a;
    public final d b;

    public v(d0 d0Var, d dVar) {
        this.a = d0Var;
        this.b = dVar;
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
        d0 d0Var = this.a;
        int i = 0;
        int hashCode = (d0Var != null ? d0Var.hashCode() : 0) * 31;
        d dVar = this.b;
        if (dVar != null) {
            i = dVar.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("TypeAndDefaultQualifiers(type=");
        s.append(this.a);
        s.append(", defaultQualifiers=");
        s.append(this.b);
        s.append(")");
        return s.toString();
    }
}
