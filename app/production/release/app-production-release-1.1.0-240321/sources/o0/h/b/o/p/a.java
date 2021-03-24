package o0.h.b.o.p;

import o0.h.b.o.p.d;

public final class a extends d {
    public final String a;
    public final String b;
    public final String c;
    public final e d;
    public final d.a e;

    public a(String str, String str2, String str3, e eVar, d.a aVar, C0103a aVar2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = eVar;
        this.e = aVar;
    }

    @Override // o0.h.b.o.p.d
    public e a() {
        return this.d;
    }

    @Override // o0.h.b.o.p.d
    public String b() {
        return this.b;
    }

    @Override // o0.h.b.o.p.d
    public String c() {
        return this.c;
    }

    @Override // o0.h.b.o.p.d
    public d.a d() {
        return this.e;
    }

    @Override // o0.h.b.o.p.d
    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.a;
        if (str != null ? str.equals(dVar.e()) : dVar.e() == null) {
            String str2 = this.b;
            if (str2 != null ? str2.equals(dVar.b()) : dVar.b() == null) {
                String str3 = this.c;
                if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
                    e eVar = this.d;
                    if (eVar != null ? eVar.equals(dVar.a()) : dVar.a() == null) {
                        d.a aVar = this.e;
                        d.a d2 = dVar.d();
                        if (aVar == null) {
                            if (d2 == null) {
                                return true;
                            }
                        } else if (aVar.equals(d2)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        e eVar = this.d;
        int hashCode4 = (hashCode3 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        d.a aVar = this.e;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return hashCode4 ^ i;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("InstallationResponse{uri=");
        s.append(this.a);
        s.append(", fid=");
        s.append(this.b);
        s.append(", refreshToken=");
        s.append(this.c);
        s.append(", authToken=");
        s.append(this.d);
        s.append(", responseCode=");
        s.append(this.e);
        s.append("}");
        return s.toString();
    }
}
