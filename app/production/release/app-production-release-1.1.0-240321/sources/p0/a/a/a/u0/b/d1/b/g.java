package p0.a.a.a.u0.b.d1.b;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import p0.a.a.a.u0.d.a.d0.e;
import p0.a.a.a.u0.f.d;
import p0.a.c;
import p0.z.c.i;

public final class g extends d implements e {
    public final Object[] b;

    public g(d dVar, Object[] objArr) {
        super(dVar);
        this.b = objArr;
    }

    @Override // p0.a.a.a.u0.d.a.d0.e
    public List<d> c() {
        Object[] objArr = this.b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            if (obj == null) {
                i.e();
                throw null;
            } else if (obj != null) {
                Class<?> cls = obj.getClass();
                List<c<? extends Object>> list = b.a;
                if (cls != null) {
                    arrayList.add(Enum.class.isAssignableFrom(cls) ? new v(null, (Enum) obj) : obj instanceof Annotation ? new e(null, (Annotation) obj) : obj instanceof Object[] ? new g(null, (Object[]) obj) : obj instanceof Class ? new r(null, (Class) obj) : new x(null, obj));
                } else {
                    i.f("$this$isEnumClassOrSpecializedEnumEntryClass");
                    throw null;
                }
            } else {
                i.f("value");
                throw null;
            }
        }
        return arrayList;
    }
}
