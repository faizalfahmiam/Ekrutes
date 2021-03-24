package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Method;
import p0.a.e;
import p0.z.b.l;
import p0.z.c.h;
import p0.z.c.i;
import p0.z.c.u;

public final /* synthetic */ class p extends h implements l<Method, z> {
    public static final p j = new p();

    public p() {
        super(1);
    }

    @Override // p0.z.c.b, p0.a.b
    public final String d() {
        return "<init>";
    }

    @Override // p0.z.c.b
    public final e f() {
        return u.a(z.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public z i(Method method) {
        Method method2 = method;
        if (method2 != null) {
            return new z(method2);
        }
        i.f("p1");
        throw null;
    }

    @Override // p0.z.c.b
    public final String j() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }
}
