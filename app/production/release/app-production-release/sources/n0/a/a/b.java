package n0.a.a;

import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.e.i;
import n0.a.a.a.u0.k.b.v;
import n0.a.e;
import n0.z.b.p;
import n0.z.c.h;
import n0.z.c.u;

public final /* synthetic */ class b extends h implements p<v, i, l0> {
    public static final b j = new b();

    public b() {
        super(2);
    }

    @Override // n0.a.b, n0.z.c.b
    public final String d() {
        return "loadFunction";
    }

    @Override // n0.z.c.b
    public final e f() {
        return u.a(v.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public l0 h(v vVar, i iVar) {
        v vVar2 = vVar;
        i iVar2 = iVar;
        if (vVar2 == null) {
            n0.z.c.i.f("p1");
            throw null;
        } else if (iVar2 != null) {
            return vVar2.i(iVar2);
        } else {
            n0.z.c.i.f("p2");
            throw null;
        }
    }

    @Override // n0.z.c.b
    public final String j() {
        return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
    }
}
