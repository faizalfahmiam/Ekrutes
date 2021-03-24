package p0.a.a.a.u0.d.a.b0;

import java.util.EnumMap;
import p0.a.a.a.u0.d.a.a;
import p0.a.a.a.u0.d.a.e0.d;
import p0.a.a.a.u0.d.a.e0.h;
import p0.z.c.i;

public final class e {
    public final EnumMap<a.EnumC0145a, h> a;

    public e(EnumMap<a.EnumC0145a, h> enumMap) {
        this.a = enumMap;
    }

    public final d a(a.EnumC0145a aVar) {
        h hVar = this.a.get(aVar);
        if (hVar == null) {
            return null;
        }
        i.b(hVar, "nullabilityQualifiers[ap…ilityType] ?: return null");
        return new d(hVar.a, null, false, hVar.b);
    }
}
