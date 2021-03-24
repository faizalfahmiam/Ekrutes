package o0.h.b.o.o;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.h.b.o.o.c;
import o0.h.b.o.o.d;

public final class a extends d {
    public final String b;
    public final c.a c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;

    public static final class b extends d.a {
        public String a;
        public c.a b;
        public String c;
        public String d;
        public Long e;
        public Long f;
        public String g;

        public b() {
        }

        public b(d dVar, C0102a aVar) {
            a aVar2 = (a) dVar;
            this.a = aVar2.b;
            this.b = aVar2.c;
            this.c = aVar2.d;
            this.d = aVar2.e;
            this.e = Long.valueOf(aVar2.f);
            this.f = Long.valueOf(aVar2.g);
            this.g = aVar2.h;
        }

        @Override // o0.h.b.o.o.d.a
        public d a() {
            String str = this.b == null ? " registrationStatus" : BuildConfig.FLAVOR;
            if (this.e == null) {
                str = o0.b.a.a.a.h(str, " expiresInSecs");
            }
            if (this.f == null) {
                str = o0.b.a.a.a.h(str, " tokenCreationEpochInSecs");
            }
            if (str.isEmpty()) {
                return new a(this.a, this.b, this.c, this.d, this.e.longValue(), this.f.longValue(), this.g, null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }

        @Override // o0.h.b.o.o.d.a
        public d.a b(c.a aVar) {
            Objects.requireNonNull(aVar, "Null registrationStatus");
            this.b = aVar;
            return this;
        }

        public d.a c(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        public d.a d(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    public a(String str, c.a aVar, String str2, String str3, long j, long j2, String str4, C0102a aVar2) {
        this.b = str;
        this.c = aVar;
        this.d = str2;
        this.e = str3;
        this.f = j;
        this.g = j2;
        this.h = str4;
    }

    @Override // o0.h.b.o.o.d
    public String a() {
        return this.d;
    }

    @Override // o0.h.b.o.o.d
    public long b() {
        return this.f;
    }

    @Override // o0.h.b.o.o.d
    public String c() {
        return this.b;
    }

    @Override // o0.h.b.o.o.d
    public String d() {
        return this.h;
    }

    @Override // o0.h.b.o.o.d
    public String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.b;
        if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
            if (this.c.equals(dVar.f()) && ((str = this.d) != null ? str.equals(dVar.a()) : dVar.a() == null) && ((str2 = this.e) != null ? str2.equals(dVar.e()) : dVar.e() == null) && this.f == dVar.b() && this.g == dVar.g()) {
                String str4 = this.h;
                String d2 = dVar.d();
                if (str4 == null) {
                    if (d2 == null) {
                        return true;
                    }
                } else if (str4.equals(d2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // o0.h.b.o.o.d
    public c.a f() {
        return this.c;
    }

    @Override // o0.h.b.o.o.d
    public long g() {
        return this.g;
    }

    public int hashCode() {
        String str = this.b;
        int i = 0;
        int hashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003;
        String str2 = this.d;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.e;
        int hashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.f;
        long j2 = this.g;
        int i2 = (((((hashCode2 ^ hashCode3) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.h;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return i2 ^ i;
    }

    @Override // o0.h.b.o.o.d
    public d.a j() {
        return new b(this, null);
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("PersistedInstallationEntry{firebaseInstallationId=");
        s.append(this.b);
        s.append(", registrationStatus=");
        s.append(this.c);
        s.append(", authToken=");
        s.append(this.d);
        s.append(", refreshToken=");
        s.append(this.e);
        s.append(", expiresInSecs=");
        s.append(this.f);
        s.append(", tokenCreationEpochInSecs=");
        s.append(this.g);
        s.append(", fisError=");
        return o0.b.a.a.a.l(s, this.h, "}");
    }
}
