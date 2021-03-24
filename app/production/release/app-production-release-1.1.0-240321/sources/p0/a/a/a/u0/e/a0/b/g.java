package p0.a.a.a.u0.e.a0.b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p0.a.a.a.u0.e.a0.a;
import p0.a.a.a.u0.e.z.c;
import p0.v.f;
import p0.v.n;
import p0.v.o;
import p0.v.p;
import p0.v.q;
import p0.z.c.i;

public final class g implements c {
    public static final List<String> e;
    public final Set<Integer> a;
    public final List<a.e.c> b;
    public final a.e c;
    public final String[] d;

    static {
        List<String> B = f.B("kotlin/Any", "kotlin/Nothing", "kotlin/Unit", "kotlin/Throwable", "kotlin/Number", "kotlin/Byte", "kotlin/Double", "kotlin/Float", "kotlin/Int", "kotlin/Long", "kotlin/Short", "kotlin/Boolean", "kotlin/Char", "kotlin/CharSequence", "kotlin/String", "kotlin/Comparable", "kotlin/Enum", "kotlin/Array", "kotlin/ByteArray", "kotlin/DoubleArray", "kotlin/FloatArray", "kotlin/IntArray", "kotlin/LongArray", "kotlin/ShortArray", "kotlin/BooleanArray", "kotlin/CharArray", "kotlin/Cloneable", "kotlin/Annotation", "kotlin/collections/Iterable", "kotlin/collections/MutableIterable", "kotlin/collections/Collection", "kotlin/collections/MutableCollection", "kotlin/collections/List", "kotlin/collections/MutableList", "kotlin/collections/Set", "kotlin/collections/MutableSet", "kotlin/collections/Map", "kotlin/collections/MutableMap", "kotlin/collections/Map.Entry", "kotlin/collections/MutableMap.MutableEntry", "kotlin/collections/Iterator", "kotlin/collections/MutableIterator", "kotlin/collections/ListIterator", "kotlin/collections/MutableListIterator");
        e = B;
        Iterable c0 = f.c0(B);
        int h2 = o0.k.a.a.h2(o0.k.a.a.A(c0, 10));
        if (h2 < 16) {
            h2 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(h2);
        Iterator it = ((p) c0).iterator();
        while (true) {
            q qVar = (q) it;
            if (qVar.hasNext()) {
                o oVar = (o) qVar.next();
                linkedHashMap.put(oVar.b, Integer.valueOf(oVar.a));
            } else {
                return;
            }
        }
    }

    public g(a.e eVar, String[] strArr) {
        if (strArr != null) {
            this.c = eVar;
            this.d = strArr;
            List<Integer> list = eVar.h;
            this.a = list.isEmpty() ? n.f : f.b0(list);
            ArrayList arrayList = new ArrayList();
            List<a.e.c> list2 = eVar.g;
            arrayList.ensureCapacity(list2.size());
            for (a.e.c cVar : list2) {
                i.b(cVar, "record");
                int i = cVar.h;
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(cVar);
                }
            }
            arrayList.trimToSize();
            this.b = arrayList;
            return;
        }
        i.f("strings");
        throw null;
    }

    @Override // p0.a.a.a.u0.e.z.c
    public String a(int i) {
        String str;
        a.e.c cVar = this.b.get(i);
        int i2 = cVar.g;
        if ((i2 & 4) == 4) {
            Object obj = cVar.j;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                p0.a.a.a.u0.h.c cVar2 = (p0.a.a.a.u0.h.c) obj;
                String B = cVar2.B();
                if (cVar2.n()) {
                    cVar.j = B;
                }
                str = B;
            }
        } else {
            if ((i2 & 2) == 2) {
                List<String> list = e;
                int size = list.size();
                int i3 = cVar.i;
                if (i3 >= 0 && size > i3) {
                    str = list.get(i3);
                }
            }
            str = this.d[i];
        }
        if (cVar.l.size() >= 2) {
            List<Integer> list2 = cVar.l;
            Integer num = list2.get(0);
            Integer num2 = list2.get(1);
            i.b(num, "begin");
            if (i.c(0, num.intValue()) <= 0) {
                int intValue = num.intValue();
                i.b(num2, "end");
                if (i.c(intValue, num2.intValue()) <= 0 && i.c(num2.intValue(), str.length()) <= 0) {
                    i.b(str, "string");
                    str = str.substring(num.intValue(), num2.intValue());
                    i.b(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
            }
        }
        if (cVar.n.size() >= 2) {
            List<Integer> list3 = cVar.n;
            i.b(str, "string");
            str = p0.d0.g.v(str, (char) list3.get(0).intValue(), (char) list3.get(1).intValue(), false, 4);
        }
        a.e.c.EnumC0169c cVar3 = cVar.k;
        if (cVar3 == null) {
            cVar3 = a.e.c.EnumC0169c.NONE;
        }
        int ordinal = cVar3.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                if (str.length() >= 2) {
                    i.b(str, "string");
                    str = str.substring(1, str.length() - 1);
                    i.b(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
            }
            i.b(str, "string");
            return str;
        }
        i.b(str, "string");
        str = p0.d0.g.v(str, '$', '.', false, 4);
        i.b(str, "string");
        return str;
    }

    @Override // p0.a.a.a.u0.e.z.c
    public boolean b(int i) {
        return this.a.contains(Integer.valueOf(i));
    }

    @Override // p0.a.a.a.u0.e.z.c
    public String c(int i) {
        return a(i);
    }
}
