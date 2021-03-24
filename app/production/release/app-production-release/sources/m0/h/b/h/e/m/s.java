package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class s extends v.d.AbstractC0079d.c {
    public final String a;

    public s(String str, a aVar) {
        this.a = str;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.c
    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v.d.AbstractC0079d.c) {
            return this.a.equals(((v.d.AbstractC0079d.c) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return m0.b.a.a.a.l(m0.b.a.a.a.s("Log{content="), this.a, "}");
    }
}
