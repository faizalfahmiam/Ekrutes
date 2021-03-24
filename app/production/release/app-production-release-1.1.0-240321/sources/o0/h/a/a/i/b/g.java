package o0.h.a.a.i.b;

import java.util.List;
import o0.b.a.a.a;

public final class g extends m {
    public final long a;
    public final long b;
    public final k c;
    public final Integer d;
    public final String e;
    public final List<l> f;
    public final p g;

    public /* synthetic */ g(long j, long j2, k kVar, Integer num, String str, List list, p pVar) {
        this.a = j;
        this.b = j2;
        this.c = kVar;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = pVar;
    }

    @Override // o0.h.a.a.i.b.m
    public k a() {
        return this.c;
    }

    @Override // o0.h.a.a.i.b.m
    public List<l> b() {
        return this.f;
    }

    @Override // o0.h.a.a.i.b.m
    public Integer c() {
        return this.d;
    }

    @Override // o0.h.a.a.i.b.m
    public String d() {
        return this.e;
    }

    @Override // o0.h.a.a.i.b.m
    public p e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.a == mVar.f() && this.b == mVar.g() && ((kVar = this.c) != null ? kVar.equals(((g) mVar).c) : ((g) mVar).c == null) && ((num = this.d) != null ? num.equals(((g) mVar).d) : ((g) mVar).d == null) && ((str = this.e) != null ? str.equals(((g) mVar).e) : ((g) mVar).e == null) && ((list = this.f) != null ? list.equals(((g) mVar).f) : ((g) mVar).f == null)) {
            p pVar = this.g;
            p pVar2 = ((g) mVar).g;
            if (pVar == null) {
                if (pVar2 == null) {
                    return true;
                }
            } else if (pVar.equals(pVar2)) {
                return true;
            }
        }
        return false;
    }

    @Override // o0.h.a.a.i.b.m
    public long f() {
        return this.a;
    }

    @Override // o0.h.a.a.i.b.m
    public long g() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        k kVar = this.c;
        int i2 = 0;
        int hashCode = (i ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<l> list = this.f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.g;
        if (pVar != null) {
            i2 = pVar.hashCode();
        }
        return hashCode4 ^ i2;
    }

    public String toString() {
        StringBuilder s = a.s("LogRequest{requestTimeMs=");
        s.append(this.a);
        s.append(", requestUptimeMs=");
        s.append(this.b);
        s.append(", clientInfo=");
        s.append(this.c);
        s.append(", logSource=");
        s.append(this.d);
        s.append(", logSourceName=");
        s.append(this.e);
        s.append(", logEvents=");
        s.append(this.f);
        s.append(", qosTier=");
        s.append(this.g);
        s.append("}");
        return s.toString();
    }
}
