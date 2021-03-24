package o0.h.b.h.e.m;

import o0.h.b.h.e.m.v;

public final class l extends v.d.AbstractC0093d.a.b {
    public final w<v.d.AbstractC0093d.a.b.AbstractC0097d> a;
    public final v.d.AbstractC0093d.a.b.AbstractC0096b b;
    public final v.d.AbstractC0093d.a.b.c c;
    public final w<v.d.AbstractC0093d.a.b.AbstractC0095a> d;

    public l(w wVar, v.d.AbstractC0093d.a.b.AbstractC0096b bVar, v.d.AbstractC0093d.a.b.c cVar, w wVar2, a aVar) {
        this.a = wVar;
        this.b = bVar;
        this.c = cVar;
        this.d = wVar2;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b
    public w<v.d.AbstractC0093d.a.b.AbstractC0095a> a() {
        return this.d;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b
    public v.d.AbstractC0093d.a.b.AbstractC0096b b() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b
    public v.d.AbstractC0093d.a.b.c c() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b
    public w<v.d.AbstractC0093d.a.b.AbstractC0097d> d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d.a.b)) {
            return false;
        }
        v.d.AbstractC0093d.a.b bVar = (v.d.AbstractC0093d.a.b) obj;
        return this.a.equals(bVar.d()) && this.b.equals(bVar.b()) && this.c.equals(bVar.c()) && this.d.equals(bVar.a());
    }

    public int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Execution{threads=");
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
