package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class c extends v.b {
    public final String a;
    public final String b;

    public c(String str, String str2, a aVar) {
        this.a = str;
        this.b = str2;
    }

    @Override // m0.h.b.h.e.m.v.b
    public String a() {
        return this.a;
    }

    @Override // m0.h.b.h.e.m.v.b
    public String b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.b)) {
            return false;
        }
        v.b bVar = (v.b) obj;
        return this.a.equals(bVar.a()) && this.b.equals(bVar.b());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("CustomAttribute{key=");
        s.append(this.a);
        s.append(", value=");
        return m0.b.a.a.a.l(s, this.b, "}");
    }
}
