package p0.a.a.a.u0.e.z;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import o0.k.a.a;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.e.t;
import p0.a.a.a.u0.h.v;
import p0.v.f;
import p0.z.c.i;

public final class e {
    public final List<q> a;

    public e(t tVar) {
        List<q> list = tVar.h;
        int i = 0;
        if ((tVar.g & 1) == 1) {
            int i2 = tVar.i;
            i.b(list, "typeTable.typeList");
            ArrayList arrayList = new ArrayList(a.A(list, 10));
            for (T t : list) {
                int i3 = i + 1;
                if (i >= 0) {
                    T t2 = t;
                    if (i >= i2) {
                        Objects.requireNonNull(t2);
                        q.c x = q.x(t2);
                        x.i |= 2;
                        x.k = true;
                        t2 = x.q();
                        if (!t2.k()) {
                            throw new v();
                        }
                    }
                    arrayList.add(t2);
                    i = i3;
                } else {
                    f.T();
                    throw null;
                }
            }
            list = arrayList;
        } else {
            i.b(list, "originalTypes");
        }
        this.a = list;
    }

    public final q a(int i) {
        return this.a.get(i);
    }
}
