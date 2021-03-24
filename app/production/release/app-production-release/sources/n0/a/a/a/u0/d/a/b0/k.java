package n0.a.a.a.u0.d.a.b0;

import java.util.Collection;
import n0.a.a.a.u0.d.a.a;
import n0.a.a.a.u0.d.a.e0.h;
import n0.z.c.i;

public final class k {
    public final h a;
    public final Collection<a.EnumC0131a> b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends n0.a.a.a.u0.d.a.a$a> */
    /* JADX WARN: Multi-variable type inference failed */
    public k(h hVar, Collection<? extends a.EnumC0131a> collection) {
        if (collection != 0) {
            this.a = hVar;
            this.b = collection;
            return;
        }
        i.f("qualifierApplicabilityTypes");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return i.a(this.a, kVar.a) && i.a(this.b, kVar.b);
    }

    public int hashCode() {
        h hVar = this.a;
        int i = 0;
        int hashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        Collection<a.EnumC0131a> collection = this.b;
        if (collection != null) {
            i = collection.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("NullabilityQualifierWithApplicability(nullabilityQualifier=");
        s.append(this.a);
        s.append(", qualifierApplicabilityTypes=");
        s.append(this.b);
        s.append(")");
        return s.toString();
    }
}
