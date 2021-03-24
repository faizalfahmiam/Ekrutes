package n0.a.a.a.u0.b;

import n0.a.a.a.u0.f.a;
import n0.a.e;
import n0.z.b.l;
import n0.z.c.h;
import n0.z.c.i;
import n0.z.c.u;

public final /* synthetic */ class q extends h implements l<a, a> {
    public static final q j = new q();

    public q() {
        super(1);
    }

    @Override // n0.a.b, n0.z.c.b
    public final String d() {
        return "getOuterClassId";
    }

    @Override // n0.z.c.b
    public final e f() {
        return u.a(a.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public a i(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            return aVar2.g();
        }
        i.f("p1");
        throw null;
    }

    @Override // n0.z.c.b
    public final String j() {
        return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
    }
}
