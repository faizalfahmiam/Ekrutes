package m0.h.a.a.i.b;

import m0.b.a.a.a;

public final class c extends a {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public /* synthetic */ c(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
    }

    @Override // m0.h.a.a.i.b.a
    public String a() {
        return this.d;
    }

    @Override // m0.h.a.a.i.b.a
    public String b() {
        return this.h;
    }

    @Override // m0.h.a.a.i.b.a
    public String c() {
        return this.c;
    }

    @Override // m0.h.a.a.i.b.a
    public String d() {
        return this.g;
    }

    @Override // m0.h.a.a.i.b.a
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        Integer num = this.a;
        if (num != null ? num.equals(((c) obj).a) : ((c) obj).a == null) {
            String str = this.b;
            if (str != null ? str.equals(((c) obj).b) : ((c) obj).b == null) {
                String str2 = this.c;
                if (str2 != null ? str2.equals(((c) obj).c) : ((c) obj).c == null) {
                    String str3 = this.d;
                    if (str3 != null ? str3.equals(((c) obj).d) : ((c) obj).d == null) {
                        String str4 = this.e;
                        if (str4 != null ? str4.equals(((c) obj).e) : ((c) obj).e == null) {
                            String str5 = this.f;
                            if (str5 != null ? str5.equals(((c) obj).f) : ((c) obj).f == null) {
                                String str6 = this.g;
                                if (str6 != null ? str6.equals(((c) obj).g) : ((c) obj).g == null) {
                                    String str7 = this.h;
                                    String str8 = ((c) obj).h;
                                    if (str7 == null) {
                                        if (str8 == null) {
                                            return true;
                                        }
                                    } else if (str7.equals(str8)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // m0.h.a.a.i.b.a
    public String f() {
        return this.f;
    }

    @Override // m0.h.a.a.i.b.a
    public String g() {
        return this.e;
    }

    @Override // m0.h.a.a.i.b.a
    public Integer h() {
        return this.a;
    }

    public int hashCode() {
        Integer num = this.a;
        int i = 0;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.h;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return hashCode7 ^ i;
    }

    public String toString() {
        StringBuilder s = a.s("AndroidClientInfo{sdkVersion=");
        s.append(this.a);
        s.append(", model=");
        s.append(this.b);
        s.append(", hardware=");
        s.append(this.c);
        s.append(", device=");
        s.append(this.d);
        s.append(", product=");
        s.append(this.e);
        s.append(", osBuild=");
        s.append(this.f);
        s.append(", manufacturer=");
        s.append(this.g);
        s.append(", fingerprint=");
        return a.l(s, this.h, "}");
    }
}
