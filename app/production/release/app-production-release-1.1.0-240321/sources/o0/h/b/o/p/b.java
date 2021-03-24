package o0.h.b.o.p;

import com.karumi.dexter.BuildConfig;
import o0.h.b.o.p.e;

public final class b extends e {
    public final String a;
    public final long b;
    public final e.b c;

    /* renamed from: o0.h.b.o.p.b$b  reason: collision with other inner class name */
    public static final class C0104b extends e.a {
        public String a;
        public Long b;
        public e.b c;

        @Override // o0.h.b.o.p.e.a
        public e a() {
            String str = this.b == null ? " tokenExpirationTimestamp" : BuildConfig.FLAVOR;
            if (str.isEmpty()) {
                return new b(this.a, this.b.longValue(), this.c, null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }

        @Override // o0.h.b.o.p.e.a
        public e.a b(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    public b(String str, long j, e.b bVar, a aVar) {
        this.a = str;
        this.b = j;
        this.c = bVar;
    }

    @Override // o0.h.b.o.p.e
    public e.b b() {
        return this.c;
    }

    @Override // o0.h.b.o.p.e
    public String c() {
        return this.a;
    }

    @Override // o0.h.b.o.p.e
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        String str = this.a;
        if (str != null ? str.equals(eVar.c()) : eVar.c() == null) {
            if (this.b == eVar.d()) {
                e.b bVar = this.c;
                e.b b2 = eVar.b();
                if (bVar == null) {
                    if (b2 == null) {
                        return true;
                    }
                } else if (bVar.equals(b2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i2 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        e.b bVar = this.c;
        if (bVar != null) {
            i = bVar.hashCode();
        }
        return i2 ^ i;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("TokenResult{token=");
        s.append(this.a);
        s.append(", tokenExpirationTimestamp=");
        s.append(this.b);
        s.append(", responseCode=");
        s.append(this.c);
        s.append("}");
        return s.toString();
    }
}
