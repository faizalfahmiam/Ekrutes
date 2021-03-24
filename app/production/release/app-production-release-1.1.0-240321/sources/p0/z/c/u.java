package p0.z.c;

import p0.a.c;
import p0.a.g;
import p0.a.i;

public class u {
    public static final v a;
    public static final c[] b = new c[0];

    static {
        v vVar;
        try {
            vVar = (v) Class.forName("p0.a.a.a.m0").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            vVar = null;
        }
        if (vVar == null) {
            vVar = new v();
        }
        a = vVar;
    }

    public static c a(Class cls) {
        return a.b(cls);
    }

    public static g b(k kVar) {
        return a.d(kVar);
    }

    public static i c(o oVar) {
        return a.e(oVar);
    }
}
