package p0.a.a.a.u0.k.b;

import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.b.z;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.f.b;
import p0.z.c.i;

public final class m implements g {
    public final z a;

    public m(z zVar) {
        this.a = zVar;
    }

    @Override // p0.a.a.a.u0.k.b.g
    public f a(a aVar) {
        f a2;
        if (aVar != null) {
            z zVar = this.a;
            b h = aVar.h();
            i.b(h, "classId.packageFqName");
            for (y yVar : zVar.a(h)) {
                if ((yVar instanceof n) && (a2 = ((n) yVar).v0().a(aVar)) != null) {
                    return a2;
                }
            }
            return null;
        }
        i.f("classId");
        throw null;
    }
}
