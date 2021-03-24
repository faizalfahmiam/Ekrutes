package m0.h.b.h.e.m;

import com.karumi.dexter.BuildConfig;
import m0.h.b.h.e.m.v;

public final class b extends v {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final v.d h;
    public final v.c i;

    /* renamed from: m0.h.b.h.e.m.b$b  reason: collision with other inner class name */
    public static final class C0077b extends v.a {
        public String a;
        public String b;
        public Integer c;
        public String d;
        public String e;
        public String f;
        public v.d g;
        public v.c h;

        public C0077b() {
        }

        public C0077b(v vVar, a aVar) {
            b bVar = (b) vVar;
            this.a = bVar.b;
            this.b = bVar.c;
            this.c = Integer.valueOf(bVar.d);
            this.d = bVar.e;
            this.e = bVar.f;
            this.f = bVar.g;
            this.g = bVar.h;
            this.h = bVar.i;
        }

        @Override // m0.h.b.h.e.m.v.a
        public v a() {
            String str = this.a == null ? " sdkVersion" : BuildConfig.FLAVOR;
            if (this.b == null) {
                str = m0.b.a.a.a.h(str, " gmpAppId");
            }
            if (this.c == null) {
                str = m0.b.a.a.a.h(str, " platform");
            }
            if (this.d == null) {
                str = m0.b.a.a.a.h(str, " installationUuid");
            }
            if (this.e == null) {
                str = m0.b.a.a.a.h(str, " buildVersion");
            }
            if (this.f == null) {
                str = m0.b.a.a.a.h(str, " displayVersion");
            }
            if (str.isEmpty()) {
                return new b(this.a, this.b, this.c.intValue(), this.d, this.e, this.f, this.g, this.h, null);
            }
            throw new IllegalStateException(m0.b.a.a.a.h("Missing required properties:", str));
        }
    }

    public b(String str, String str2, int i2, String str3, String str4, String str5, v.d dVar, v.c cVar, a aVar) {
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = dVar;
        this.i = cVar;
    }

    @Override // m0.h.b.h.e.m.v
    public String a() {
        return this.f;
    }

    @Override // m0.h.b.h.e.m.v
    public String b() {
        return this.g;
    }

    @Override // m0.h.b.h.e.m.v
    public String c() {
        return this.c;
    }

    @Override // m0.h.b.h.e.m.v
    public String d() {
        return this.e;
    }

    @Override // m0.h.b.h.e.m.v
    public v.c e() {
        return this.i;
    }

    public boolean equals(Object obj) {
        v.d dVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (this.b.equals(vVar.g()) && this.c.equals(vVar.c()) && this.d == vVar.f() && this.e.equals(vVar.d()) && this.f.equals(vVar.a()) && this.g.equals(vVar.b()) && ((dVar = this.h) != null ? dVar.equals(vVar.h()) : vVar.h() == null)) {
            v.c cVar = this.i;
            v.c e2 = vVar.e();
            if (cVar == null) {
                if (e2 == null) {
                    return true;
                }
            } else if (cVar.equals(e2)) {
                return true;
            }
        }
        return false;
    }

    @Override // m0.h.b.h.e.m.v
    public int f() {
        return this.d;
    }

    @Override // m0.h.b.h.e.m.v
    public String g() {
        return this.b;
    }

    @Override // m0.h.b.h.e.m.v
    public v.d h() {
        return this.h;
    }

    public int hashCode() {
        int hashCode = (((((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003;
        v.d dVar = this.h;
        int i2 = 0;
        int hashCode2 = (hashCode ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        v.c cVar = this.i;
        if (cVar != null) {
            i2 = cVar.hashCode();
        }
        return hashCode2 ^ i2;
    }

    @Override // m0.h.b.h.e.m.v
    public v.a i() {
        return new C0077b(this, null);
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("CrashlyticsReport{sdkVersion=");
        s.append(this.b);
        s.append(", gmpAppId=");
        s.append(this.c);
        s.append(", platform=");
        s.append(this.d);
        s.append(", installationUuid=");
        s.append(this.e);
        s.append(", buildVersion=");
        s.append(this.f);
        s.append(", displayVersion=");
        s.append(this.g);
        s.append(", session=");
        s.append(this.h);
        s.append(", ndkPayload=");
        s.append(this.i);
        s.append("}");
        return s.toString();
    }
}
