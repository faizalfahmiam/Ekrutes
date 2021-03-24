package p0.a.a.a.u0.b.d1.b;

import p0.a.a.a.u0.f.d;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class n extends j implements l<Class<?>, d> {
    public static final n g = new n();

    public n() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public d i(Class<?> cls) {
        Class<?> cls2 = cls;
        i.b(cls2, "it");
        String simpleName = cls2.getSimpleName();
        if (!d.p(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return d.n(simpleName);
        }
        return null;
    }
}
