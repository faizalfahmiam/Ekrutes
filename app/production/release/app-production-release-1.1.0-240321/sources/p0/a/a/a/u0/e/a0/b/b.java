package p0.a.a.a.u0.e.a0.b;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p0.b0.d;
import p0.d0.g;
import p0.t;
import p0.v.f;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class b {
    public static final Map<String, String> a;

    public static final class a extends j implements p<String, String, t> {
        public final /* synthetic */ Map g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Map map) {
            super(2);
            this.g = map;
        }

        public final void a(String str, String str2) {
            if (str == null) {
                i.f("kotlinSimpleName");
                throw null;
            } else if (str2 != null) {
                Map map = this.g;
                String h = o0.b.a.a.a.h("kotlin/", str);
                map.put(h, 'L' + str2 + ';');
            } else {
                i.f("javaInternalName");
                throw null;
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // p0.z.b.p
        public /* bridge */ /* synthetic */ t h(String str, String str2) {
            a(str, str2);
            return t.a;
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List B = f.B("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        p0.b0.a c = d.c(f.r(B), 2);
        int i = c.f;
        int i2 = c.g;
        int i3 = c.h;
        if (i3 < 0 ? i >= i2 : i <= i2) {
            while (true) {
                StringBuilder s = o0.b.a.a.a.s("kotlin/");
                s.append((String) B.get(i));
                int i4 = i + 1;
                linkedHashMap.put(s.toString(), B.get(i4));
                StringBuilder sb = new StringBuilder();
                sb.append("kotlin/");
                String l = o0.b.a.a.a.l(sb, (String) B.get(i), "Array");
                StringBuilder q = o0.b.a.a.a.q('[');
                q.append((String) B.get(i4));
                linkedHashMap.put(l, q.toString());
                if (i == i2) {
                    break;
                }
                i += i3;
            }
        }
        linkedHashMap.put("kotlin/Unit", "V");
        a aVar = new a(linkedHashMap);
        aVar.a("Any", "java/lang/Object");
        aVar.a("Nothing", "java/lang/Void");
        aVar.a("Annotation", "java/lang/annotation/Annotation");
        for (String str : f.B("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            aVar.a(str, "java/lang/" + str);
        }
        for (String str2 : f.B("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            aVar.a(o0.b.a.a.a.h("collections/", str2), "java/util/" + str2);
            aVar.a("collections/Mutable" + str2, "java/util/" + str2);
        }
        aVar.a("collections/Iterable", "java/lang/Iterable");
        aVar.a("collections/MutableIterable", "java/lang/Iterable");
        aVar.a("collections/Map.Entry", "java/util/Map$Entry");
        aVar.a("collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i5 = 0; i5 <= 22; i5++) {
            aVar.a(o0.b.a.a.a.c("Function", i5), "kotlin/jvm/functions/Function" + i5);
            aVar.a("reflect/KFunction" + i5, "kotlin/reflect/KFunction");
        }
        for (String str3 : f.B("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            aVar.a(o0.b.a.a.a.h(str3, ".Companion"), "kotlin/jvm/internal/" + str3 + "CompanionObject");
        }
        a = linkedHashMap;
    }

    public static final String a(String str) {
        if (str != null) {
            String str2 = a.get(str);
            if (str2 != null) {
                return str2;
            }
            StringBuilder q = o0.b.a.a.a.q('L');
            q.append(g.v(str, '.', '$', false, 4));
            q.append(';');
            return q.toString();
        }
        i.f("classId");
        throw null;
    }
}
