package n0.a.a.a.u0.d.a;

import m0.k.a.a;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.s;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class f extends j implements l<b, Boolean> {
    public static final f g = new f();

    public f() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(b bVar) {
        boolean z;
        b bVar2 = bVar;
        if (bVar2 != null) {
            if (bVar2 instanceof s) {
                e eVar = e.g;
                if (n0.v.f.e(e.f, a.G(bVar2))) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
        i.f("it");
        throw null;
    }
}
