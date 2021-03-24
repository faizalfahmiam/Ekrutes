package o0.h.b.h.e.m;

import com.karumi.dexter.BuildConfig;
import o0.h.b.h.e.m.v;

public final class k extends v.d.AbstractC0093d.a {
    public final v.d.AbstractC0093d.a.b a;
    public final w<v.b> b;
    public final Boolean c;
    public final int d;

    public static final class b extends v.d.AbstractC0093d.a.AbstractC0094a {
        public v.d.AbstractC0093d.a.b a;
        public w<v.b> b;
        public Boolean c;
        public Integer d;

        public b() {
        }

        public b(v.d.AbstractC0093d.a aVar, a aVar2) {
            k kVar = (k) aVar;
            this.a = kVar.a;
            this.b = kVar.b;
            this.c = kVar.c;
            this.d = Integer.valueOf(kVar.d);
        }

        public v.d.AbstractC0093d.a a() {
            String str = this.a == null ? " execution" : BuildConfig.FLAVOR;
            if (this.d == null) {
                str = o0.b.a.a.a.h(str, " uiOrientation");
            }
            if (str.isEmpty()) {
                return new k(this.a, this.b, this.c, this.d.intValue(), null);
            }
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
        }
    }

    public k(v.d.AbstractC0093d.a.b bVar, w wVar, Boolean bool, int i, a aVar) {
        this.a = bVar;
        this.b = wVar;
        this.c = bool;
        this.d = i;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a
    public Boolean a() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a
    public w<v.b> b() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a
    public v.d.AbstractC0093d.a.b c() {
        return this.a;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a
    public int d() {
        return this.d;
    }

    public v.d.AbstractC0093d.a.AbstractC0094a e() {
        return new b(this, null);
    }

    public boolean equals(Object obj) {
        w<v.b> wVar;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d.a)) {
            return false;
        }
        v.d.AbstractC0093d.a aVar = (v.d.AbstractC0093d.a) obj;
        return this.a.equals(aVar.c()) && ((wVar = this.b) != null ? wVar.equals(aVar.b()) : aVar.b() == null) && ((bool = this.c) != null ? bool.equals(aVar.a()) : aVar.a() == null) && this.d == aVar.d();
    }

    public int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        w<v.b> wVar = this.b;
        int i = 0;
        int hashCode2 = (hashCode ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        Boolean bool = this.c;
        if (bool != null) {
            i = bool.hashCode();
        }
        return ((hashCode2 ^ i) * 1000003) ^ this.d;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Application{execution=");
        s.append(this.a);
        s.append(", customAttributes=");
        s.append(this.b);
        s.append(", background=");
        s.append(this.c);
        s.append(", uiOrientation=");
        return o0.b.a.a.a.k(s, this.d, "}");
    }
}
