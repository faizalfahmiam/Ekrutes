package o0.h.a.b.e.e;

import java.util.Collections;
import java.util.List;

public final class a5 extends y4 {
    public static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public a5(b5 b5Var) {
        super(null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0097  */
    @Override // o0.h.a.b.e.e.y4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <E> void a(java.lang.Object r5, java.lang.Object r6, long r7) {
        /*
        // Method dump skipped, instructions count: 156
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.a5.a(java.lang.Object, java.lang.Object, long):void");
    }

    @Override // o0.h.a.b.e.e.y4
    public final void b(Object obj, long j) {
        Object obj2;
        List list = (List) z6.r(obj, j);
        if (list instanceof z4) {
            obj2 = ((z4) list).e();
        } else if (!c.isAssignableFrom(list.getClass())) {
            if (!(list instanceof z5) || !(list instanceof o4)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                o4 o4Var = (o4) list;
                if (o4Var.a()) {
                    o4Var.b();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        z6.f(obj, j, obj2);
    }
}
