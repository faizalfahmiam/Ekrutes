package o0.h.b.h.e.m;

import o0.h.b.h.e.m.v;

public final class s extends v.d.AbstractC0093d.c {
    public final String a;

    public s(String str, a aVar) {
        this.a = str;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.c
    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v.d.AbstractC0093d.c) {
            return this.a.equals(((v.d.AbstractC0093d.c) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return o0.b.a.a.a.l(o0.b.a.a.a.s("Log{content="), this.a, "}");
    }
}
