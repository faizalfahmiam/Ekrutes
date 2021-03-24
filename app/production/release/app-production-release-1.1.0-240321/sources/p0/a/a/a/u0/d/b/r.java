package p0.a.a.a.u0.d.b;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import o0.b.a.a.a;
import p0.a.a.a.u0.a.p.c;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.j.u.b;
import p0.q;
import p0.z.c.i;

public final class r {
    public static final r a = new r();

    public final String[] a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new q("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final LinkedHashSet<String> b(String str, String... strArr) {
        if (str == null) {
            i.f("internalName");
            throw null;
        } else if (strArr != null) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            for (String str2 : strArr) {
                linkedHashSet.add(str + '.' + str2);
            }
            return linkedHashSet;
        } else {
            i.f("signatures");
            throw null;
        }
    }

    public final LinkedHashSet<String> c(String str, String... strArr) {
        if (strArr != null) {
            return b(f(str), (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        i.f("signatures");
        throw null;
    }

    public final LinkedHashSet<String> d(String str, String... strArr) {
        return b(g(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final String e(String str) {
        return a.h("java/util/function/", str);
    }

    public final String f(String str) {
        return a.h("java/lang/", str);
    }

    public final String g(String str) {
        return a.h("java/util/", str);
    }

    public final String h(String str, String str2) {
        if (str != null) {
            return a.L(str, '.', str2);
        }
        i.f("internalName");
        throw null;
    }

    public final String i(e eVar, String str) {
        String str2;
        if (str != null) {
            c cVar = c.m;
            p0.a.a.a.u0.f.c i = b.h(eVar).i();
            i.b(i, "fqNameSafe.toUnsafe()");
            p0.a.a.a.u0.f.a l = cVar.l(i);
            if (l != null) {
                p0.a.a.a.u0.j.v.b b = p0.a.a.a.u0.j.v.b.b(l);
                i.b(b, "JvmClassName.byClassId(it)");
                str2 = b.e();
                i.b(str2, "JvmClassName.byClassId(it).internalName");
            } else {
                str2 = v.a(eVar, t.a);
            }
            return h(str2, str);
        }
        i.f("jvmDescriptor");
        throw null;
    }
}
