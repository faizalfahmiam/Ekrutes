package n0.a.a.a.u0.i;

import java.util.ArrayList;
import java.util.Set;
import m0.k.a.a;
import n0.v.f;

public enum i {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true);
    
    public static final Set<i> t;
    public static final Set<i> u = a.a3(values());
    public final boolean f;

    /* access modifiers changed from: public */
    static {
        i[] values = values();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 12; i++) {
            i iVar = values[i];
            if (iVar.f) {
                arrayList.add(iVar);
            }
        }
        t = f.b0(arrayList);
    }

    /* access modifiers changed from: public */
    i(boolean z) {
        this.f = z;
    }
}
