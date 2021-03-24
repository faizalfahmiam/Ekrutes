package o0.h.a.a.j;

import com.karumi.dexter.BuildConfig;
import java.util.Map;
import java.util.Objects;
import o0.h.a.a.j.f;

public final class a extends f {
    public final String a;
    public final Integer b;
    public final e c;
    public final long d;
    public final long e;
    public final Map<String, String> f;

    public static final class b extends f.a {
        public String a;
        public Integer b;
        public e c;
        public Long d;
        public Long e;
        public Map<String, String> f;

        @Override // o0.h.a.a.j.f.a
        public f b() {
            String str = this.a == null ? " transportName" : BuildConfig.FLAVOR;
            if (this.c == null) {
                str = o0.b.a.a.a.h(str, " encodedPayload");
            }
            if (this.d == null) {
                str = o0.b.a.a.a.h(str, " eventMillis");
            }
            if (this.e == null) {
                str = o0.b.a.a.a.h(str, " uptimeMillis");
            }
            if (this.f == null) {
                str = o0.b.a.a.a.h(str, " autoMetadata");
            }
            if (str.isEmpty()) {
                return new a(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f, null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }

        @Override // o0.h.a.a.j.f.a
        public Map<String, String> c() {
            Map<String, String> map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        public f.a d(e eVar) {
            Objects.requireNonNull(eVar, "Null encodedPayload");
            this.c = eVar;
            return this;
        }

        public f.a e(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        public f.a f(String str) {
            Objects.requireNonNull(str, "Null transportName");
            this.a = str;
            return this;
        }

        public f.a g(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    public a(String str, Integer num, e eVar, long j, long j2, Map map, C0067a aVar) {
        this.a = str;
        this.b = num;
        this.c = eVar;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    @Override // o0.h.a.a.j.f
    public Map<String, String> b() {
        return this.f;
    }

    @Override // o0.h.a.a.j.f
    public Integer c() {
        return this.b;
    }

    @Override // o0.h.a.a.j.f
    public e d() {
        return this.c;
    }

    @Override // o0.h.a.a.j.f
    public long e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.g()) && ((num = this.b) != null ? num.equals(fVar.c()) : fVar.c() == null) && this.c.equals(fVar.d()) && this.d == fVar.e() && this.e == fVar.h() && this.f.equals(fVar.b());
    }

    @Override // o0.h.a.a.j.f
    public String g() {
        return this.a;
    }

    @Override // o0.h.a.a.j.f
    public long h() {
        return this.e;
    }

    public int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode2 = num == null ? 0 : num.hashCode();
        long j = this.d;
        long j2 = this.e;
        return ((((((((hashCode ^ hashCode2) * 1000003) ^ this.c.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("EventInternal{transportName=");
        s.append(this.a);
        s.append(", code=");
        s.append(this.b);
        s.append(", encodedPayload=");
        s.append(this.c);
        s.append(", eventMillis=");
        s.append(this.d);
        s.append(", uptimeMillis=");
        s.append(this.e);
        s.append(", autoMetadata=");
        s.append(this.f);
        s.append("}");
        return s.toString();
    }
}
