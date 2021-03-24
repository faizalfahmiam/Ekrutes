package o0.h.b.h.e.m;

import o0.h.b.h.e.m.v;

public final class j extends v.d.AbstractC0093d {
    public final long a;
    public final String b;
    public final v.d.AbstractC0093d.a c;
    public final v.d.AbstractC0093d.b d;
    public final v.d.AbstractC0093d.c e;

    public j(long j, String str, v.d.AbstractC0093d.a aVar, v.d.AbstractC0093d.b bVar, v.d.AbstractC0093d.c cVar, a aVar2) {
        this.a = j;
        this.b = str;
        this.c = aVar;
        this.d = bVar;
        this.e = cVar;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d
    public v.d.AbstractC0093d.a a() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d
    public v.d.AbstractC0093d.b b() {
        return this.d;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d
    public v.d.AbstractC0093d.c c() {
        return this.e;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d
    public long d() {
        return this.a;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d)) {
            return false;
        }
        v.d.AbstractC0093d dVar = (v.d.AbstractC0093d) obj;
        if (this.a == dVar.d() && this.b.equals(dVar.e()) && this.c.equals(dVar.a()) && this.d.equals(dVar.b())) {
            v.d.AbstractC0093d.c cVar = this.e;
            v.d.AbstractC0093d.c c2 = dVar.c();
            if (cVar == null) {
                if (c2 == null) {
                    return true;
                }
            } else if (cVar.equals(c2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        v.d.AbstractC0093d.c cVar = this.e;
        return (cVar == null ? 0 : cVar.hashCode()) ^ hashCode;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Event{timestamp=");
        s.append(this.a);
        s.append(", type=");
        s.append(this.b);
        s.append(", app=");
        s.append(this.c);
        s.append(", device=");
        s.append(this.d);
        s.append(", log=");
        s.append(this.e);
        s.append("}");
        return s.toString();
    }
}
