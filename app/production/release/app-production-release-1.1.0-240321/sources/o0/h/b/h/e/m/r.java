package o0.h.b.h.e.m;

import com.karumi.dexter.BuildConfig;
import o0.h.b.h.e.m.v;

public final class r extends v.d.AbstractC0093d.b {
    public final Double a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;

    public static final class b extends v.d.AbstractC0093d.b.a {
        public Double a;
        public Integer b;
        public Boolean c;
        public Integer d;
        public Long e;
        public Long f;

        public v.d.AbstractC0093d.b a() {
            String str = this.b == null ? " batteryVelocity" : BuildConfig.FLAVOR;
            if (this.c == null) {
                str = o0.b.a.a.a.h(str, " proximityOn");
            }
            if (this.d == null) {
                str = o0.b.a.a.a.h(str, " orientation");
            }
            if (this.e == null) {
                str = o0.b.a.a.a.h(str, " ramUsed");
            }
            if (this.f == null) {
                str = o0.b.a.a.a.h(str, " diskUsed");
            }
            if (str.isEmpty()) {
                return new r(this.a, this.b.intValue(), this.c.booleanValue(), this.d.intValue(), this.e.longValue(), this.f.longValue(), null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }
    }

    public r(Double d2, int i, boolean z, int i2, long j, long j2, a aVar) {
        this.a = d2;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.b
    public Double a() {
        return this.a;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.b
    public int b() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.b
    public long c() {
        return this.f;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.b
    public int d() {
        return this.d;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.b
    public long e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d.b)) {
            return false;
        }
        v.d.AbstractC0093d.b bVar = (v.d.AbstractC0093d.b) obj;
        Double d2 = this.a;
        if (d2 != null ? d2.equals(bVar.a()) : bVar.a() == null) {
            return this.b == bVar.b() && this.c == bVar.f() && this.d == bVar.d() && this.e == bVar.e() && this.f == bVar.c();
        }
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.b
    public boolean f() {
        return this.c;
    }

    public int hashCode() {
        Double d2 = this.a;
        int hashCode = ((((d2 == null ? 0 : d2.hashCode()) ^ 1000003) * 1000003) ^ this.b) * 1000003;
        int i = this.c ? 1231 : 1237;
        long j = this.e;
        long j2 = this.f;
        return ((((((hashCode ^ i) * 1000003) ^ this.d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Device{batteryLevel=");
        s.append(this.a);
        s.append(", batteryVelocity=");
        s.append(this.b);
        s.append(", proximityOn=");
        s.append(this.c);
        s.append(", orientation=");
        s.append(this.d);
        s.append(", ramUsed=");
        s.append(this.e);
        s.append(", diskUsed=");
        s.append(this.f);
        s.append("}");
        return s.toString();
    }
}
