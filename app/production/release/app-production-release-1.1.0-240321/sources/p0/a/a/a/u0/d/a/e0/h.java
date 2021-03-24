package p0.a.a.a.u0.d.a.e0;

import java.util.Objects;
import o0.b.a.a.a;
import p0.z.c.i;

public final class h {
    public final g a;
    public final boolean b;

    public h(g gVar, boolean z) {
        if (gVar != null) {
            this.a = gVar;
            this.b = z;
            return;
        }
        i.f("qualifier");
        throw null;
    }

    public static h a(h hVar, g gVar, boolean z, int i) {
        g gVar2 = (i & 1) != 0 ? hVar.a : null;
        if ((i & 2) != 0) {
            z = hVar.b;
        }
        Objects.requireNonNull(hVar);
        if (gVar2 != null) {
            return new h(gVar2, z);
        }
        i.f("qualifier");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return i.a(this.a, hVar.a) && this.b == hVar.b;
    }

    public int hashCode() {
        g gVar = this.a;
        int hashCode = (gVar != null ? gVar.hashCode() : 0) * 31;
        boolean z = this.b;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("NullabilityQualifierWithMigrationStatus(qualifier=");
        s.append(this.a);
        s.append(", isForWarningOnly=");
        s.append(this.b);
        s.append(")");
        return s.toString();
    }
}
