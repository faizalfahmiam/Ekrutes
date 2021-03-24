package p0.a.a.a;

import java.util.Comparator;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.b.z0;

public final class p<T> implements Comparator<z0> {
    public static final p f = new p();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public int compare(z0 z0Var, z0 z0Var2) {
        Integer b = y0.b(z0Var, z0Var2);
        if (b != null) {
            return b.intValue();
        }
        return 0;
    }
}
