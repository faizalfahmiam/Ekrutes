package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class t extends v.d.e {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    public t(int i, String str, String str2, boolean z, a aVar) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    @Override // m0.h.b.h.e.m.v.d.e
    public String a() {
        return this.c;
    }

    @Override // m0.h.b.h.e.m.v.d.e
    public int b() {
        return this.a;
    }

    @Override // m0.h.b.h.e.m.v.d.e
    public String c() {
        return this.b;
    }

    @Override // m0.h.b.h.e.m.v.d.e
    public boolean d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.e)) {
            return false;
        }
        v.d.e eVar = (v.d.e) obj;
        return this.a == eVar.b() && this.b.equals(eVar.c()) && this.c.equals(eVar.a()) && this.d == eVar.d();
    }

    public int hashCode() {
        return ((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ (this.d ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("OperatingSystem{platform=");
        s.append(this.a);
        s.append(", version=");
        s.append(this.b);
        s.append(", buildVersion=");
        s.append(this.c);
        s.append(", jailbroken=");
        s.append(this.d);
        s.append("}");
        return s.toString();
    }
}
