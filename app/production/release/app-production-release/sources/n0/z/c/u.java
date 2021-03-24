package n0.z.c;

import n0.a.c;
import n0.a.g;
import n0.a.i;

public class u {
    public static final v a;
    public static final c[] b = new c[0];

    static {
        v vVar;
        try {
            vVar = (v) Class.forName("n0.a.a.a.m0").newInstance();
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
