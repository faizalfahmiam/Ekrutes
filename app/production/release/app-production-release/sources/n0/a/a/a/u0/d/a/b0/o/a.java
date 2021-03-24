package n0.a.a.a.u0.d.a.b0.o;

import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.d.a.z.l;
import n0.z.c.i;

public final class a {
    public final l a;
    public final b b;
    public final boolean c;
    public final r0 d;

    public a(l lVar, b bVar, boolean z, r0 r0Var) {
        if (lVar == null) {
            i.f("howThisTypeIsUsed");
            throw null;
        } else if (bVar != null) {
            this.a = lVar;
            this.b = bVar;
            this.c = z;
            this.d = r0Var;
        } else {
            i.f("flexibility");
            throw null;
        }
    }

    public final a a(b bVar) {
        l lVar = this.a;
        boolean z = this.c;
        r0 r0Var = this.d;
        if (lVar != null) {
            return new a(lVar, bVar, z, r0Var);
        }
        i.f("howThisTypeIsUsed");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && this.c == aVar.c && i.a(this.d, aVar.d);
    }

    public int hashCode() {
        l lVar = this.a;
        int i = 0;
        int hashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        b bVar = this.b;
        int hashCode2 = (hashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        boolean z = this.c;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (hashCode2 + i2) * 31;
        r0 r0Var = this.d;
        if (r0Var != null) {
            i = r0Var.hashCode();
        }
        return i5 + i;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("JavaTypeAttributes(howThisTypeIsUsed=");
        s.append(this.a);
        s.append(", flexibility=");
        s.append(this.b);
        s.append(", isForAnnotationParameter=");
        s.append(this.c);
        s.append(", upperBoundOfTypeParameter=");
        s.append(this.d);
        s.append(")");
        return s.toString();
    }
}
