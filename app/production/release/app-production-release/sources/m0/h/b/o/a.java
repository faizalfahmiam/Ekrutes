package m0.h.b.o;

public final class a extends k {
    public final String a;
    public final long b;
    public final long c;

    public a(String str, long j, long j2, C0087a aVar) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    @Override // m0.h.b.o.k
    public String a() {
        return this.a;
    }

    @Override // m0.h.b.o.k
    public long b() {
        return this.c;
    }

    @Override // m0.h.b.o.k
    public long c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a.equals(kVar.a()) && this.b == kVar.c() && this.c == kVar.b();
    }

    public int hashCode() {
        long j = this.b;
        long j2 = this.c;
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("InstallationTokenResult{token=");
        s.append(this.a);
        s.append(", tokenExpirationTimestamp=");
        s.append(this.b);
        s.append(", tokenCreationTimestamp=");
        s.append(this.c);
        s.append("}");
        return s.toString();
    }
}
