package n0.a.a.a.v0;

public final class c<V> {
    public static final c<Object> f = new c<>();
    public final long a;
    public final V b;
    public final c<V> c;
    public final c<V> d;
    public final int e;

    public c() {
        this.e = 0;
        this.a = 0;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    public c(long j, V v, c<V> cVar, c<V> cVar2) {
        this.a = j;
        this.b = v;
        this.c = cVar;
        this.d = cVar2;
        this.e = cVar.e + 1 + cVar2.e;
    }

    public V a(long j) {
        c<V> cVar;
        if (this.e == 0) {
            return null;
        }
        long j2 = this.a;
        if (j < j2) {
            cVar = this.c;
        } else if (j <= j2) {
            return this.b;
        } else {
            cVar = this.d;
        }
        return cVar.a(j - j2);
    }

    public c<V> b(long j, V v) {
        if (this.e == 0) {
            return new c<>(j, v, this, this);
        }
        long j2 = this.a;
        return j < j2 ? c(this.c.b(j - j2, v), this.d) : j > j2 ? c(this.c, this.d.b(j - j2, v)) : v == this.b ? this : new c<>(j, v, this.c, this.d);
    }

    public final c<V> c(c<V> cVar, c<V> cVar2) {
        if (cVar == this.c && cVar2 == this.d) {
            return this;
        }
        long j = this.a;
        V v = this.b;
        int i = cVar.e;
        int i2 = cVar2.e;
        if (i + i2 > 1) {
            if (i >= i2 * 5) {
                c<V> cVar3 = cVar.c;
                c<V> cVar4 = cVar.d;
                if (cVar4.e < cVar3.e * 2) {
                    long j2 = cVar.a;
                    return new c<>(j2 + j, cVar.b, cVar3, new c(-j2, v, cVar4.d(cVar4.a + j2), cVar2));
                }
                c<V> cVar5 = cVar4.c;
                c<V> cVar6 = cVar4.d;
                long j3 = cVar4.a;
                long j4 = cVar.a + j3 + j;
                V v2 = cVar4.b;
                c cVar7 = new c(-j3, cVar.b, cVar3, cVar5.d(cVar5.a + j3));
                long j5 = cVar.a;
                long j6 = cVar4.a;
                return new c<>(j4, v2, cVar7, new c((-j5) - j6, v, cVar6.d(cVar6.a + j6 + j5), cVar2));
            } else if (i2 >= i * 5) {
                c<V> cVar8 = cVar2.c;
                c<V> cVar9 = cVar2.d;
                if (cVar8.e < cVar9.e * 2) {
                    long j7 = cVar2.a;
                    return new c<>(j7 + j, cVar2.b, new c(-j7, v, cVar, cVar8.d(cVar8.a + j7)), cVar9);
                }
                c<V> cVar10 = cVar8.c;
                c<V> cVar11 = cVar8.d;
                long j8 = cVar8.a;
                long j9 = cVar2.a;
                long j10 = j8 + j9 + j;
                V v3 = cVar8.b;
                c cVar12 = new c((-j9) - j8, v, cVar, cVar10.d(cVar10.a + j8 + j9));
                long j11 = cVar8.a;
                return new c<>(j10, v3, cVar12, new c(-j11, cVar2.b, cVar11.d(cVar11.a + j11), cVar9));
            }
        }
        return new c<>(j, v, cVar, cVar2);
    }

    public final c<V> d(long j) {
        return (this.e == 0 || j == this.a) ? this : new c<>(j, this.b, this.c, this.d);
    }
}
