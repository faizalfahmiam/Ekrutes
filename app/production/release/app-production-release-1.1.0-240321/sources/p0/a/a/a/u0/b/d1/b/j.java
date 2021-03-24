package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Constructor;
import p0.a.e;
import p0.z.b.l;
import p0.z.c.h;
import p0.z.c.i;
import p0.z.c.u;

public final /* synthetic */ class j extends h implements l<Constructor<?>, t> {
    public static final j j = new j();

    public j() {
        super(1);
    }

    @Override // p0.z.c.b, p0.a.b
    public final String d() {
        return "<init>";
    }

    @Override // p0.z.c.b
    public final e f() {
        return u.a(t.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(Constructor<?> constructor) {
        Constructor<?> constructor2 = constructor;
        if (constructor2 != null) {
            return new t(constructor2);
        }
        i.f("p1");
        throw null;
    }

    @Override // p0.z.c.b
    public final String j() {
        return "<init>(Ljava/lang/reflect/Constructor;)V";
    }
}
