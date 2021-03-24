package p0.a.a;

import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.e.i;
import p0.a.a.a.u0.k.b.v;
import p0.a.e;
import p0.z.b.p;
import p0.z.c.h;
import p0.z.c.u;

public final /* synthetic */ class b extends h implements p<v, i, l0> {
    public static final b j = new b();

    public b() {
        super(2);
    }

    @Override // p0.z.c.b, p0.a.b
    public final String d() {
        return "loadFunction";
    }

    @Override // p0.z.c.b
    public final e f() {
        return u.a(v.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public l0 h(v vVar, i iVar) {
        v vVar2 = vVar;
        i iVar2 = iVar;
        if (vVar2 == null) {
            p0.z.c.i.f("p1");
            throw null;
        } else if (iVar2 != null) {
            return vVar2.i(iVar2);
        } else {
            p0.z.c.i.f("p2");
            throw null;
        }
    }

    @Override // p0.z.c.b
    public final String j() {
        return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
    }
}
