package m0.h.a.a.i.b;

import java.util.Arrays;
import m0.h.a.a.i.b.l;

public final class f extends l {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final o g;

    public static final class a extends l.a {
        public Long a;
        public Integer b;
        public Long c;
        public byte[] d;
        public String e;
        public Long f;
        public o g;
    }

    public /* synthetic */ f(long j, Integer num, long j2, byte[] bArr, String str, long j3, o oVar) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = oVar;
    }

    @Override // m0.h.a.a.i.b.l
    public Integer a() {
        return this.b;
    }

    @Override // m0.h.a.a.i.b.l
    public long b() {
        return this.a;
    }

    @Override // m0.h.a.a.i.b.l
    public long c() {
        return this.c;
    }

    @Override // m0.h.a.a.i.b.l
    public o d() {
        return this.g;
    }

    @Override // m0.h.a.a.i.b.l
    public byte[] e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.a == lVar.b() && ((num = this.b) != null ? num.equals(((f) lVar).b) : ((f) lVar).b == null) && this.c == lVar.c()) {
            if (Arrays.equals(this.d, lVar instanceof f ? ((f) lVar).d : lVar.e()) && ((str = this.e) != null ? str.equals(((f) lVar).e) : ((f) lVar).e == null) && this.f == lVar.g()) {
                o oVar = this.g;
                o oVar2 = ((f) lVar).g;
                if (oVar == null) {
                    if (oVar2 == null) {
                        return true;
                    }
                } else if (oVar.equals(oVar2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // m0.h.a.a.i.b.l
    public String f() {
        return this.e;
    }

    @Override // m0.h.a.a.i.b.l
    public long g() {
        return this.f;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int i2 = 0;
        int hashCode = num == null ? 0 : num.hashCode();
        long j2 = this.c;
        int hashCode2 = (((((i ^ hashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int hashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i3 = (((hashCode2 ^ hashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        o oVar = this.g;
        if (oVar != null) {
            i2 = oVar.hashCode();
        }
        return i3 ^ i2;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("LogEvent{eventTimeMs=");
        s.append(this.a);
        s.append(", eventCode=");
        s.append(this.b);
        s.append(", eventUptimeMs=");
        s.append(this.c);
        s.append(", sourceExtension=");
        s.append(Arrays.toString(this.d));
        s.append(", sourceExtensionJsonProto3=");
        s.append(this.e);
        s.append(", timezoneOffsetSeconds=");
        s.append(this.f);
        s.append(", networkConnectionInfo=");
        s.append(this.g);
        s.append("}");
        return s.toString();
    }
}
