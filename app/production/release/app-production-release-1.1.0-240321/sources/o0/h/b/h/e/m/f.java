package o0.h.b.h.e.m;

import com.karumi.dexter.BuildConfig;
import o0.h.b.h.e.m.v;

public final class f extends v.d {
    public final String a;
    public final String b;
    public final long c;
    public final Long d;
    public final boolean e;
    public final v.d.a f;
    public final v.d.f g;
    public final v.d.e h;
    public final v.d.c i;
    public final w<v.d.AbstractC0093d> j;
    public final int k;

    public static final class b extends v.d.b {
        public String a;
        public String b;
        public Long c;
        public Long d;
        public Boolean e;
        public v.d.a f;
        public v.d.f g;
        public v.d.e h;
        public v.d.c i;
        public w<v.d.AbstractC0093d> j;
        public Integer k;

        public b() {
        }

        public b(v.d dVar, a aVar) {
            f fVar = (f) dVar;
            this.a = fVar.a;
            this.b = fVar.b;
            this.c = Long.valueOf(fVar.c);
            this.d = fVar.d;
            this.e = Boolean.valueOf(fVar.e);
            this.f = fVar.f;
            this.g = fVar.g;
            this.h = fVar.h;
            this.i = fVar.i;
            this.j = fVar.j;
            this.k = Integer.valueOf(fVar.k);
        }

        @Override // o0.h.b.h.e.m.v.d.b
        public v.d a() {
            String str = this.a == null ? " generator" : BuildConfig.FLAVOR;
            if (this.b == null) {
                str = o0.b.a.a.a.h(str, " identifier");
            }
            if (this.c == null) {
                str = o0.b.a.a.a.h(str, " startedAt");
            }
            if (this.e == null) {
                str = o0.b.a.a.a.h(str, " crashed");
            }
            if (this.f == null) {
                str = o0.b.a.a.a.h(str, " app");
            }
            if (this.k == null) {
                str = o0.b.a.a.a.h(str, " generatorType");
            }
            if (str.isEmpty()) {
                return new f(this.a, this.b, this.c.longValue(), this.d, this.e.booleanValue(), this.f, this.g, this.h, this.i, this.j, this.k.intValue(), null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }

        public v.d.b b(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }
    }

    public f(String str, String str2, long j2, Long l, boolean z, v.d.a aVar, v.d.f fVar, v.d.e eVar, v.d.c cVar, w wVar, int i2, a aVar2) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = l;
        this.e = z;
        this.f = aVar;
        this.g = fVar;
        this.h = eVar;
        this.i = cVar;
        this.j = wVar;
        this.k = i2;
    }

    @Override // o0.h.b.h.e.m.v.d
    public v.d.a a() {
        return this.f;
    }

    @Override // o0.h.b.h.e.m.v.d
    public v.d.c b() {
        return this.i;
    }

    @Override // o0.h.b.h.e.m.v.d
    public Long c() {
        return this.d;
    }

    @Override // o0.h.b.h.e.m.v.d
    public w<v.d.AbstractC0093d> d() {
        return this.j;
    }

    @Override // o0.h.b.h.e.m.v.d
    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        Long l;
        v.d.f fVar;
        v.d.e eVar;
        v.d.c cVar;
        w<v.d.AbstractC0093d> wVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d)) {
            return false;
        }
        v.d dVar = (v.d) obj;
        return this.a.equals(dVar.e()) && this.b.equals(dVar.g()) && this.c == dVar.i() && ((l = this.d) != null ? l.equals(dVar.c()) : dVar.c() == null) && this.e == dVar.k() && this.f.equals(dVar.a()) && ((fVar = this.g) != null ? fVar.equals(dVar.j()) : dVar.j() == null) && ((eVar = this.h) != null ? eVar.equals(dVar.h()) : dVar.h() == null) && ((cVar = this.i) != null ? cVar.equals(dVar.b()) : dVar.b() == null) && ((wVar = this.j) != null ? wVar.equals(dVar.d()) : dVar.d() == null) && this.k == dVar.f();
    }

    @Override // o0.h.b.h.e.m.v.d
    public int f() {
        return this.k;
    }

    @Override // o0.h.b.h.e.m.v.d
    public String g() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.d
    public v.d.e h() {
        return this.h;
    }

    public int hashCode() {
        long j2 = this.c;
        int hashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        Long l = this.d;
        int i2 = 0;
        int hashCode2 = (((((hashCode ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.e ? 1231 : 1237)) * 1000003) ^ this.f.hashCode()) * 1000003;
        v.d.f fVar = this.g;
        int hashCode3 = (hashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        v.d.e eVar = this.h;
        int hashCode4 = (hashCode3 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        v.d.c cVar = this.i;
        int hashCode5 = (hashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        w<v.d.AbstractC0093d> wVar = this.j;
        if (wVar != null) {
            i2 = wVar.hashCode();
        }
        return ((hashCode5 ^ i2) * 1000003) ^ this.k;
    }

    @Override // o0.h.b.h.e.m.v.d
    public long i() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d
    public v.d.f j() {
        return this.g;
    }

    @Override // o0.h.b.h.e.m.v.d
    public boolean k() {
        return this.e;
    }

    @Override // o0.h.b.h.e.m.v.d
    public v.d.b l() {
        return new b(this, null);
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Session{generator=");
        s.append(this.a);
        s.append(", identifier=");
        s.append(this.b);
        s.append(", startedAt=");
        s.append(this.c);
        s.append(", endedAt=");
        s.append(this.d);
        s.append(", crashed=");
        s.append(this.e);
        s.append(", app=");
        s.append(this.f);
        s.append(", user=");
        s.append(this.g);
        s.append(", os=");
        s.append(this.h);
        s.append(", device=");
        s.append(this.i);
        s.append(", events=");
        s.append(this.j);
        s.append(", generatorType=");
        return o0.b.a.a.a.k(s, this.k, "}");
    }
}
