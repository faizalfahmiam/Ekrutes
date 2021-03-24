package n0.a.a.a.u0.j.w;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.q;
import n0.v.l;
import n0.z.c.f;
import n0.z.c.i;

public final class d {
    public static int c = 1;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final int m;
    public static final d n;
    public static final d o;
    public static final d p;
    public static final d q;
    public static final d r;
    public static final List<a.C0175a> s;
    public static final List<a.C0175a> t;
    public static final a u = new a(null);
    public final int a;
    public final List<c> b;

    public static final class a {

        /* renamed from: n0.a.a.a.u0.j.w.d$a$a  reason: collision with other inner class name */
        public static final class C0175a {
            public final int a;
            public final String b;

            public C0175a(int i, String str) {
                this.a = i;
                this.b = str;
            }
        }

        public a(f fVar) {
        }
    }

    static {
        a.C0175a aVar;
        a.C0175a aVar2;
        int i2 = c;
        int i3 = i2 << 1;
        c = i3;
        d = i2;
        int i4 = i3 << 1;
        c = i4;
        e = i3;
        int i5 = i4 << 1;
        c = i5;
        f = i4;
        int i6 = i5 << 1;
        c = i6;
        g = i5;
        int i7 = i6 << 1;
        c = i7;
        h = i6;
        int i8 = i7 << 1;
        c = i8;
        i = i7;
        c = i8 << 1;
        int i9 = i8 - 1;
        j = i9;
        int i10 = i2 | i3 | i4;
        k = i10;
        int i11 = i3 | i6 | i7;
        l = i11;
        int i12 = i6 | i7;
        m = i12;
        n = new d(i9, null, 2);
        o = new d(i12, null, 2);
        new d(i2, null, 2);
        new d(i3, null, 2);
        new d(i4, null, 2);
        p = new d(i10, null, 2);
        new d(i5, null, 2);
        q = new d(i6, null, 2);
        r = new d(i7, null, 2);
        new d(i11, null, 2);
        Field[] fields = d.class.getFields();
        i.b(fields, "T::class.java.fields");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            i.b(field, "it");
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            if (!(obj instanceof d)) {
                obj = null;
            }
            d dVar = (d) obj;
            if (dVar != null) {
                int i13 = dVar.a;
                i.b(field2, "field");
                String name = field2.getName();
                i.b(name, "field.name");
                aVar2 = new a.C0175a(i13, name);
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                arrayList2.add(aVar2);
            }
        }
        s = n0.v.f.V(arrayList2);
        Field[] fields2 = d.class.getFields();
        i.b(fields2, "T::class.java.fields");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            i.b(field3, "it");
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Field field4 = (Field) next;
            i.b(field4, "it");
            if (i.a(field4.getType(), Integer.TYPE)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            Field field5 = (Field) it3.next();
            Object obj2 = field5.get(null);
            if (obj2 != null) {
                int intValue = ((Integer) obj2).intValue();
                if (intValue == ((-intValue) & intValue)) {
                    i.b(field5, "field");
                    String name2 = field5.getName();
                    i.b(name2, "field.name");
                    aVar = new a.C0175a(intValue, name2);
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    arrayList5.add(aVar);
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlin.Int");
            }
        }
        t = n0.v.f.V(arrayList5);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends n0.a.a.a.u0.j.w.c> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(int i2, List<? extends c> list) {
        if (list != 0) {
            this.b = list;
            for (c cVar : list) {
                i2 &= ~cVar.a();
            }
            this.a = i2;
            return;
        }
        i.f("excludes");
        throw null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2, List list, int i3) {
        this(i2, (i3 & 2) != 0 ? l.f : null);
    }

    public final boolean a(int i2) {
        return (i2 & this.a) != 0;
    }

    public String toString() {
        T t2;
        boolean z;
        Iterator<T> it = s.iterator();
        while (true) {
            if (!it.hasNext()) {
                t2 = null;
                break;
            }
            t2 = it.next();
            if (t2.a == this.a) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        T t3 = t2;
        String str = t3 != null ? t3.b : null;
        if (str == null) {
            List<a.C0175a> list = t;
            ArrayList arrayList = new ArrayList();
            for (T t4 : list) {
                String str2 = a(t4.a) ? t4.b : null;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            str = n0.v.f.x(arrayList, " | ", null, null, 0, null, null, 62);
        }
        StringBuilder w = m0.b.a.a.a.w("DescriptorKindFilter(", str, ", ");
        w.append(this.b);
        w.append(')');
        return w.toString();
    }
}
