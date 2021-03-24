package p0.a.a.a.u0.d.b;

import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.k.b.f;
import p0.a.a.a.u0.k.b.g;
import p0.z.c.i;

public final class e implements g {
    public final k a;
    public final d b;

    public e(k kVar, d dVar) {
        this.a = kVar;
        this.b = dVar;
    }

    @Override // p0.a.a.a.u0.k.b.g
    public f a(a aVar) {
        if (aVar != null) {
            l j0 = o0.k.a.a.j0(this.a, aVar);
            if (j0 == null) {
                return null;
            }
            i.a(j0.c(), aVar);
            return this.b.e(j0);
        }
        i.f("classId");
        throw null;
    }
}
