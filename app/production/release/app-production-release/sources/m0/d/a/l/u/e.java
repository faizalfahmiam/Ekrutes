package m0.d.a.l.u;

import java.security.MessageDigest;
import m0.b.a.a.a;
import m0.d.a.l.m;

public final class e implements m {
    public final m b;
    public final m c;

    public e(m mVar, m mVar2) {
        this.b = mVar;
        this.c = mVar2;
    }

    @Override // m0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // m0.d.a.l.m
    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.b.equals(eVar.b) && this.c.equals(eVar.c);
    }

    @Override // m0.d.a.l.m
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder s = a.s("DataCacheKey{sourceKey=");
        s.append(this.b);
        s.append(", signature=");
        s.append(this.c);
        s.append('}');
        return s.toString();
    }
}
