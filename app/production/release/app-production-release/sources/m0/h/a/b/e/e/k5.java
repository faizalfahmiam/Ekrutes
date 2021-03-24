package m0.h.a.b.e.e;

import java.util.Iterator;
import java.util.Map;

public final class k5 implements l5 {
    @Override // m0.h.a.b.e.e.l5
    public final Map<?, ?> b(Object obj) {
        return (i5) obj;
    }

    @Override // m0.h.a.b.e.e.l5
    public final boolean c(Object obj) {
        return !((i5) obj).f;
    }

    @Override // m0.h.a.b.e.e.l5
    public final Object d(Object obj, Object obj2) {
        i5 i5Var = (i5) obj;
        i5 i5Var2 = (i5) obj2;
        if (!i5Var2.isEmpty()) {
            if (!i5Var.f) {
                i5Var = i5Var.isEmpty() ? new i5() : new i5(i5Var);
            }
            i5Var.c();
            if (!i5Var2.isEmpty()) {
                i5Var.putAll(i5Var2);
            }
        }
        return i5Var;
    }

    @Override // m0.h.a.b.e.e.l5
    public final Map<?, ?> e(Object obj) {
        return (i5) obj;
    }

    @Override // m0.h.a.b.e.e.l5
    public final j5<?, ?> f(Object obj) {
        g5 g5Var = (g5) obj;
        throw new NoSuchMethodError();
    }

    @Override // m0.h.a.b.e.e.l5
    public final Object g(Object obj) {
        i5 i5Var = i5.g;
        return i5Var.isEmpty() ? new i5() : new i5(i5Var);
    }

    @Override // m0.h.a.b.e.e.l5
    public final Object h(Object obj) {
        ((i5) obj).f = false;
        return obj;
    }

    @Override // m0.h.a.b.e.e.l5
    public final int i(int i, Object obj, Object obj2) {
        i5 i5Var = (i5) obj;
        g5 g5Var = (g5) obj2;
        if (i5Var.isEmpty()) {
            return 0;
        }
        Iterator it = i5Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
