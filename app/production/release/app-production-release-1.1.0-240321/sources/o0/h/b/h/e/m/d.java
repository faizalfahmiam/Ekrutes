package o0.h.b.h.e.m;

import o0.h.b.h.e.m.v;

public final class d extends v.c {
    public final w<v.c.a> a;
    public final String b;

    public d(w wVar, String str, a aVar) {
        this.a = wVar;
        this.b = str;
    }

    @Override // o0.h.b.h.e.m.v.c
    public w<v.c.a> a() {
        return this.a;
    }

    @Override // o0.h.b.h.e.m.v.c
    public String b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.c)) {
            return false;
        }
        v.c cVar = (v.c) obj;
        if (this.a.equals(cVar.a())) {
            String str = this.b;
            String b2 = cVar.b();
            if (str == null) {
                if (b2 == null) {
                    return true;
                }
            } else if (str.equals(b2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("FilesPayload{files=");
        s.append(this.a);
        s.append(", orgId=");
        return o0.b.a.a.a.l(s, this.b, "}");
    }
}
