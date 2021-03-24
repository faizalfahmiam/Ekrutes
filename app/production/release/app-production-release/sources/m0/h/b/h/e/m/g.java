package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class g extends v.d.a {
    public final String a;
    public final String b;
    public final String c;
    public final v.d.a.AbstractC0078a d = null;
    public final String e;

    public g(String str, String str2, String str3, v.d.a.AbstractC0078a aVar, String str4, a aVar2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.e = str4;
    }

    @Override // m0.h.b.h.e.m.v.d.a
    public String a() {
        return this.c;
    }

    @Override // m0.h.b.h.e.m.v.d.a
    public String b() {
        return this.a;
    }

    @Override // m0.h.b.h.e.m.v.d.a
    public String c() {
        return this.e;
    }

    @Override // m0.h.b.h.e.m.v.d.a
    public v.d.a.AbstractC0078a d() {
        return this.d;
    }

    @Override // m0.h.b.h.e.m.v.d.a
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        v.d.a.AbstractC0078a aVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.a)) {
            return false;
        }
        v.d.a aVar2 = (v.d.a) obj;
        if (this.a.equals(aVar2.b()) && this.b.equals(aVar2.e()) && ((str = this.c) != null ? str.equals(aVar2.a()) : aVar2.a() == null) && ((aVar = this.d) != null ? aVar.equals(aVar2.d()) : aVar2.d() == null)) {
            String str2 = this.e;
            String c2 = aVar2.c();
            if (str2 == null) {
                if (c2 == null) {
                    return true;
                }
            } else if (str2.equals(c2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int i = 0;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        v.d.a.AbstractC0078a aVar = this.d;
        int hashCode3 = (hashCode2 ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003;
        String str2 = this.e;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode3 ^ i;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Application{identifier=");
        s.append(this.a);
        s.append(", version=");
        s.append(this.b);
        s.append(", displayVersion=");
        s.append(this.c);
        s.append(", organization=");
        s.append(this.d);
        s.append(", installationUuid=");
        return m0.b.a.a.a.l(s, this.e, "}");
    }
}
