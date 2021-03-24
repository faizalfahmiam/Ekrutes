package o0.h.b.h.e.m;

import com.karumi.dexter.BuildConfig;
import o0.h.b.h.e.m.v;

public final class q extends v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public static final class b extends v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a.AbstractC0099a {
        public Long a;
        public String b;
        public String c;
        public Long d;
        public Integer e;

        public v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a a() {
            String str = this.a == null ? " pc" : BuildConfig.FLAVOR;
            if (this.b == null) {
                str = o0.b.a.a.a.h(str, " symbol");
            }
            if (this.d == null) {
                str = o0.b.a.a.a.h(str, " offset");
            }
            if (this.e == null) {
                str = o0.b.a.a.a.h(str, " importance");
            }
            if (str.isEmpty()) {
                return new q(this.a.longValue(), this.b, this.c, this.d.longValue(), this.e.intValue(), null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }
    }

    public q(long j, String str, String str2, long j2, int i, a aVar) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a
    public String a() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a
    public int b() {
        return this.e;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a
    public long c() {
        return this.d;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a
    public long d() {
        return this.a;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a)) {
            return false;
        }
        v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a aVar = (v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a) obj;
        return this.a == aVar.d() && this.b.equals(aVar.e()) && ((str = this.c) != null ? str.equals(aVar.a()) : aVar.a() == null) && this.d == aVar.c() && this.e == aVar.b();
    }

    public int hashCode() {
        long j = this.a;
        int hashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j2 = this.d;
        return this.e ^ ((((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Frame{pc=");
        s.append(this.a);
        s.append(", symbol=");
        s.append(this.b);
        s.append(", file=");
        s.append(this.c);
        s.append(", offset=");
        s.append(this.d);
        s.append(", importance=");
        return o0.b.a.a.a.k(s, this.e, "}");
    }
}
