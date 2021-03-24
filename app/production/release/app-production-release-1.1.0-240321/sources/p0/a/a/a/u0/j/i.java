package p0.a.a.a.u0.j;

import java.util.Comparator;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.j;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.b.s;

public class i implements Comparator<k> {
    public static final i f = new i();

    public static int a(k kVar) {
        if (g.r(kVar)) {
            return 8;
        }
        if (kVar instanceof j) {
            return 7;
        }
        if (kVar instanceof f0) {
            return ((f0) kVar).S() == null ? 6 : 5;
        }
        if (kVar instanceof s) {
            return ((s) kVar).S() == null ? 4 : 3;
        }
        if (kVar instanceof e) {
            return 2;
        }
        return kVar instanceof q0 ? 1 : 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public int compare(k kVar, k kVar2) {
        Integer num;
        k kVar3 = kVar;
        k kVar4 = kVar2;
        int a = a(kVar4) - a(kVar3);
        if (a != 0) {
            num = Integer.valueOf(a);
        } else if (!g.r(kVar3) || !g.r(kVar4)) {
            int compareTo = kVar3.d().f.compareTo(kVar4.d().f);
            num = compareTo != 0 ? Integer.valueOf(compareTo) : null;
        } else {
            num = 0;
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
