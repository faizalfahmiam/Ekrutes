package o0.h.b.h.e.m;

import o0.h.b.h.e.m.v;

public final class m extends v.d.AbstractC0093d.a.b.AbstractC0095a {
    public final long a;
    public final long b;
    public final String c;
    public final String d;

    public m(long j, long j2, String str, String str2, a aVar) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0095a
    public long a() {
        return this.a;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0095a
    public String b() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0095a
    public long c() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0095a
    public String d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d.a.b.AbstractC0095a)) {
            return false;
        }
        v.d.AbstractC0093d.a.b.AbstractC0095a aVar = (v.d.AbstractC0093d.a.b.AbstractC0095a) obj;
        if (this.a == aVar.a() && this.b == aVar.c() && this.c.equals(aVar.b())) {
            String str = this.d;
            String d2 = aVar.d();
            if (str == null) {
                if (d2 == null) {
                    return true;
                }
            } else if (str.equals(d2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode()) * 1000003;
        String str = this.d;
        return (str == null ? 0 : str.hashCode()) ^ hashCode;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("BinaryImage{baseAddress=");
        s.append(this.a);
        s.append(", size=");
        s.append(this.b);
        s.append(", name=");
        s.append(this.c);
        s.append(", uuid=");
        return o0.b.a.a.a.l(s, this.d, "}");
    }
}
