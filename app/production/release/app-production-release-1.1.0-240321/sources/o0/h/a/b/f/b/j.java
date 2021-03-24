package o0.h.a.b.f.b;

import o0.g.a.a.c;

public final class j {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final Long h;
    public final Long i;
    public final Long j;
    public final Boolean k;

    public j(String str, String str2, long j2) {
        this(str, str2, 0, 0, 0, j2, 0, null, null, null, null);
    }

    public j(String str, String str2, long j2, long j3, long j4, long j5, long j6, Long l, Long l2, Long l3, Boolean bool) {
        c.e(str);
        c.e(str2);
        boolean z = true;
        c.a(j2 >= 0);
        c.a(j3 >= 0);
        c.a(j4 >= 0);
        c.a(j6 < 0 ? false : z);
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = l;
        this.i = l2;
        this.j = l3;
        this.k = bool;
    }

    public final j a(long j2) {
        return new j(this.a, this.b, this.c, this.d, this.e, j2, this.g, this.h, this.i, this.j, this.k);
    }

    public final j b(long j2, long j3) {
        return new j(this.a, this.b, this.c, this.d, this.e, this.f, j2, Long.valueOf(j3), this.i, this.j, this.k);
    }

    public final j c(Long l, Long l2, Boolean bool) {
        return new j(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }
}
