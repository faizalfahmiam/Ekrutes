package p0.a.a.a.u0.d.a;

import p0.a.a.a.u0.b.b;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class w extends j implements l<b, Boolean> {
    public static final w g = new w();

    public w() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public Boolean i(b bVar) {
        b bVar2 = bVar;
        if (bVar2 != null) {
            return Boolean.valueOf(g.e.b(p0.a.a.a.u0.j.u.b.m(bVar2)));
        }
        i.f("it");
        throw null;
    }
}
