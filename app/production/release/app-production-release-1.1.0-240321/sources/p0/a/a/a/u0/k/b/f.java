package p0.a.a.a.u0.k.b;

import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.e.z.a;
import p0.a.a.a.u0.e.z.c;
import p0.z.c.i;

public final class f {
    public final c a;
    public final p0.a.a.a.u0.e.c b;
    public final a c;
    public final m0 d;

    public f(c cVar, p0.a.a.a.u0.e.c cVar2, a aVar, m0 m0Var) {
        if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (cVar2 == null) {
            i.f("classProto");
            throw null;
        } else if (aVar == null) {
            i.f("metadataVersion");
            throw null;
        } else if (m0Var != null) {
            this.a = cVar;
            this.b = cVar2;
            this.c = aVar;
            this.d = m0Var;
        } else {
            i.f("sourceElement");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return i.a(this.a, fVar.a) && i.a(this.b, fVar.b) && i.a(this.c, fVar.c) && i.a(this.d, fVar.d);
    }

    public int hashCode() {
        c cVar = this.a;
        int i = 0;
        int hashCode = (cVar != null ? cVar.hashCode() : 0) * 31;
        p0.a.a.a.u0.e.c cVar2 = this.b;
        int hashCode2 = (hashCode + (cVar2 != null ? cVar2.hashCode() : 0)) * 31;
        a aVar = this.c;
        int hashCode3 = (hashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        m0 m0Var = this.d;
        if (m0Var != null) {
            i = m0Var.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("ClassData(nameResolver=");
        s.append(this.a);
        s.append(", classProto=");
        s.append(this.b);
        s.append(", metadataVersion=");
        s.append(this.c);
        s.append(", sourceElement=");
        s.append(this.d);
        s.append(")");
        return s.toString();
    }
}
