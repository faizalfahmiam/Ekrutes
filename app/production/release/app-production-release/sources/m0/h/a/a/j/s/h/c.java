package m0.h.a.a.j.s.h;

import com.karumi.dexter.BuildConfig;
import java.util.Set;
import m0.h.a.a.j.s.h.f;

public final class c extends f.a {
    public final long a;
    public final long b;
    public final Set<f.b> c;

    public static final class b extends f.a.AbstractC0056a {
        public Long a;
        public Long b;
        public Set<f.b> c;

        @Override // m0.h.a.a.j.s.h.f.a.AbstractC0056a
        public f.a a() {
            String str = this.a == null ? " delta" : BuildConfig.FLAVOR;
            if (this.b == null) {
                str = m0.b.a.a.a.h(str, " maxAllowedDelay");
            }
            if (this.c == null) {
                str = m0.b.a.a.a.h(str, " flags");
            }
            if (str.isEmpty()) {
                return new c(this.a.longValue(), this.b.longValue(), this.c, null);
            }
            throw new IllegalStateException(m0.b.a.a.a.h("Missing required properties:", str));
        }

        @Override // m0.h.a.a.j.s.h.f.a.AbstractC0056a
        public f.a.AbstractC0056a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // m0.h.a.a.j.s.h.f.a.AbstractC0056a
        public f.a.AbstractC0056a c(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    public c(long j, long j2, Set set, a aVar) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }

    @Override // m0.h.a.a.j.s.h.f.a
    public long b() {
        return this.a;
    }

    @Override // m0.h.a.a.j.s.h.f.a
    public Set<f.b> c() {
        return this.c;
    }

    @Override // m0.h.a.a.j.s.h.f.a
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f.a)) {
            return false;
        }
        f.a aVar = (f.a) obj;
        return this.a == aVar.b() && this.b == aVar.d() && this.c.equals(aVar.c());
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("ConfigValue{delta=");
        s.append(this.a);
        s.append(", maxAllowedDelay=");
        s.append(this.b);
        s.append(", flags=");
        s.append(this.c);
        s.append("}");
        return s.toString();
    }
}
