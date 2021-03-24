package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class u extends v.d.f {
    public final String a;

    public u(String str, a aVar) {
        this.a = str;
    }

    @Override // m0.h.b.h.e.m.v.d.f
    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v.d.f) {
            return this.a.equals(((v.d.f) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return m0.b.a.a.a.l(m0.b.a.a.a.s("User{identifier="), this.a, "}");
    }
}
