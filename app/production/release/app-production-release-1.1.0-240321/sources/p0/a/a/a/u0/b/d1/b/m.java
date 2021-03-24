package p0.a.a.a.u0.b.d1.b;

import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class m extends j implements l<Class<?>, Boolean> {
    public static final m g = new m();

    public m() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public Boolean i(Class<?> cls) {
        Class<?> cls2 = cls;
        i.b(cls2, "it");
        String simpleName = cls2.getSimpleName();
        i.b(simpleName, "it.simpleName");
        return Boolean.valueOf(simpleName.length() == 0);
    }
}
