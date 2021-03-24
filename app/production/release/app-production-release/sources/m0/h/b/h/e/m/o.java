package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class o extends v.d.AbstractC0079d.a.b.c {
    public final String a;
    public final String b;
    public final long c;

    public o(String str, String str2, long j, a aVar) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b.c
    public long a() {
        return this.c;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b.c
    public String b() {
        return this.b;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b.c
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0079d.a.b.c)) {
            return false;
        }
        v.d.AbstractC0079d.a.b.c cVar = (v.d.AbstractC0079d.a.b.c) obj;
        return this.a.equals(cVar.c()) && this.b.equals(cVar.b()) && this.c == cVar.a();
    }

    public int hashCode() {
        long j = this.c;
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Signal{name=");
        s.append(this.a);
        s.append(", code=");
        s.append(this.b);
        s.append(", address=");
        s.append(this.c);
        s.append("}");
        return s.toString();
    }
}
