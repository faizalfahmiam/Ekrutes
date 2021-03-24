package n0.a.a.a.u0.d.a;

import n0.a.a.a.u0.b.b;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class w extends j implements l<b, Boolean> {
    public static final w g = new w();

    public w() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(b bVar) {
        b bVar2 = bVar;
        if (bVar2 != null) {
            return Boolean.valueOf(g.e.b(n0.a.a.a.u0.j.u.b.m(bVar2)));
        }
        i.f("it");
        throw null;
    }
}
