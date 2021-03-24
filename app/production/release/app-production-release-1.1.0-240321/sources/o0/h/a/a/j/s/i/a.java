package o0.h.a.a.j.s.i;

public final class a extends d {
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public a(long j, int i, int i2, long j2, int i3, C0071a aVar) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }

    @Override // o0.h.a.a.j.s.i.d
    public int a() {
        return this.d;
    }

    @Override // o0.h.a.a.j.s.i.d
    public long b() {
        return this.e;
    }

    @Override // o0.h.a.a.j.s.i.d
    public int c() {
        return this.c;
    }

    @Override // o0.h.a.a.j.s.i.d
    public int d() {
        return this.f;
    }

    @Override // o0.h.a.a.j.s.i.d
    public long e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.b == dVar.e() && this.c == dVar.c() && this.d == dVar.a() && this.e == dVar.b() && this.f == dVar.d();
    }

    public int hashCode() {
        long j = this.b;
        long j2 = this.e;
        return this.f ^ ((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("EventStoreConfig{maxStorageSizeInBytes=");
        s.append(this.b);
        s.append(", loadBatchSize=");
        s.append(this.c);
        s.append(", criticalSectionEnterTimeoutMs=");
        s.append(this.d);
        s.append(", eventCleanUpAge=");
        s.append(this.e);
        s.append(", maxBlobByteSizePerRow=");
        return o0.b.a.a.a.k(s, this.f, "}");
    }
}
