package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class l extends v.d.AbstractC0079d.a.b {
    public final w<v.d.AbstractC0079d.a.b.AbstractC0083d> a;
    public final v.d.AbstractC0079d.a.b.AbstractC0082b b;
    public final v.d.AbstractC0079d.a.b.c c;
    public final w<v.d.AbstractC0079d.a.b.AbstractC0081a> d;

    public l(w wVar, v.d.AbstractC0079d.a.b.AbstractC0082b bVar, v.d.AbstractC0079d.a.b.c cVar, w wVar2, a aVar) {
        this.a = wVar;
        this.b = bVar;
        this.c = cVar;
        this.d = wVar2;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b
    public w<v.d.AbstractC0079d.a.b.AbstractC0081a> a() {
        return this.d;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b
    public v.d.AbstractC0079d.a.b.AbstractC0082b b() {
        return this.b;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b
    public v.d.AbstractC0079d.a.b.c c() {
        return this.c;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b
    public w<v.d.AbstractC0079d.a.b.AbstractC0083d> d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0079d.a.b)) {
            return false;
        }
        v.d.AbstractC0079d.a.b bVar = (v.d.AbstractC0079d.a.b) obj;
        return this.a.equals(bVar.d()) && this.b.equals(bVar.b()) && this.c.equals(bVar.c()) && this.d.equals(bVar.a());
    }

    public int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Execution{threads=");
        s.append(this.a);
        s.append(", exception=");
        s.append(this.b);
        s.append(", signal=");
        s.append(this.c);
        s.append(", binaries=");
        s.append(this.d);
        s.append("}");
        return s.toString();
    }
}
