package n0.a.a.a.u0.o;

import java.util.Map;
import m0.k.a.a;
import n0.g;
import n0.v.m;

public final class i {
    public static final i f;
    public final g a;
    public final k b;
    public final k c;
    public final Map<String, k> d;
    public final boolean e;

    static {
        k kVar = k.WARN;
        m mVar = m.f;
        new i(kVar, null, mVar, false, 8);
        k kVar2 = k.IGNORE;
        f = new i(kVar2, kVar2, mVar, false, 8);
        k kVar3 = k.STRICT;
        new i(kVar3, kVar3, mVar, false, 8);
    }

    public i(k kVar, k kVar2, Map map, boolean z, int i) {
        z = (i & 8) != 0 ? true : z;
        this.b = kVar;
        this.c = kVar2;
        this.d = map;
        this.e = z;
        this.a = a.Y1(new h(this));
    }

    public final boolean a() {
        return this == f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return n0.z.c.i.a(this.b, iVar.b) && n0.z.c.i.a(this.c, iVar.c) && n0.z.c.i.a(this.d, iVar.d) && this.e == iVar.e;
    }

    public int hashCode() {
        k kVar = this.b;
        int i = 0;
        int hashCode = (kVar != null ? kVar.hashCode() : 0) * 31;
        k kVar2 = this.c;
        int hashCode2 = (hashCode + (kVar2 != null ? kVar2.hashCode() : 0)) * 31;
        Map<String, k> map = this.d;
        if (map != null) {
            i = map.hashCode();
        }
        int i2 = (hashCode2 + i) * 31;
        boolean z = this.e;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        return i2 + i3;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Jsr305State(global=");
        s.append(this.b);
        s.append(", migration=");
        s.append(this.c);
        s.append(", user=");
        s.append(this.d);
        s.append(", enableCompatqualCheckerFrameworkAnnotations=");
        s.append(this.e);
        s.append(")");
        return s.toString();
    }
}
