package o0.h.b.h.e.m;

import com.karumi.dexter.BuildConfig;
import o0.h.b.h.e.m.v;

public final class i extends v.d.c {
    public final int a;
    public final String b;
    public final int c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int g;
    public final String h;
    public final String i;

    public static final class b extends v.d.c.a {
        public Integer a;
        public String b;
        public Integer c;
        public Long d;
        public Long e;
        public Boolean f;
        public Integer g;
        public String h;
        public String i;

        public v.d.c a() {
            String str = this.a == null ? " arch" : BuildConfig.FLAVOR;
            if (this.b == null) {
                str = o0.b.a.a.a.h(str, " model");
            }
            if (this.c == null) {
                str = o0.b.a.a.a.h(str, " cores");
            }
            if (this.d == null) {
                str = o0.b.a.a.a.h(str, " ram");
            }
            if (this.e == null) {
                str = o0.b.a.a.a.h(str, " diskSpace");
            }
            if (this.f == null) {
                str = o0.b.a.a.a.h(str, " simulator");
            }
            if (this.g == null) {
                str = o0.b.a.a.a.h(str, " state");
            }
            if (this.h == null) {
                str = o0.b.a.a.a.h(str, " manufacturer");
            }
            if (this.i == null) {
                str = o0.b.a.a.a.h(str, " modelClass");
            }
            if (str.isEmpty()) {
                return new i(this.a.intValue(), this.b, this.c.intValue(), this.d.longValue(), this.e.longValue(), this.f.booleanValue(), this.g.intValue(), this.h, this.i, null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }
    }

    public i(int i2, String str, int i3, long j, long j2, boolean z, int i4, String str2, String str3, a aVar) {
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.g = i4;
        this.h = str2;
        this.i = str3;
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public int a() {
        return this.a;
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public int b() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public long c() {
        return this.e;
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public String d() {
        return this.h;
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.c)) {
            return false;
        }
        v.d.c cVar = (v.d.c) obj;
        return this.a == cVar.a() && this.b.equals(cVar.e()) && this.c == cVar.b() && this.d == cVar.g() && this.e == cVar.c() && this.f == cVar.i() && this.g == cVar.h() && this.h.equals(cVar.d()) && this.i.equals(cVar.f());
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public String f() {
        return this.i;
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public long g() {
        return this.d;
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public int h() {
        return this.g;
    }

    public int hashCode() {
        long j = this.d;
        long j2 = this.e;
        return ((((((((((((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
    }

    @Override // o0.h.b.h.e.m.v.d.c
    public boolean i() {
        return this.f;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Device{arch=");
        s.append(this.a);
        s.append(", model=");
        s.append(this.b);
        s.append(", cores=");
        s.append(this.c);
        s.append(", ram=");
        s.append(this.d);
        s.append(", diskSpace=");
        s.append(this.e);
        s.append(", simulator=");
        s.append(this.f);
        s.append(", state=");
        s.append(this.g);
        s.append(", manufacturer=");
        s.append(this.h);
        s.append(", modelClass=");
        return o0.b.a.a.a.l(s, this.i, "}");
    }
}
