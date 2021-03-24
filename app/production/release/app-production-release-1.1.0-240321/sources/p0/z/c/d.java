package p0.z.c;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p0.a.c;
import p0.v.f;
import p0.z.b.b;
import p0.z.b.e;
import p0.z.b.g;
import p0.z.b.h;
import p0.z.b.i;
import p0.z.b.j;
import p0.z.b.k;
import p0.z.b.l;
import p0.z.b.m;
import p0.z.b.n;
import p0.z.b.o;
import p0.z.b.p;
import p0.z.b.q;
import p0.z.b.r;
import p0.z.b.s;
import p0.z.b.t;
import p0.z.b.u;
import p0.z.b.v;
import p0.z.b.w;

public final class d implements c<Object>, c {
    public static final Map<Class<? extends p0.c<?>>, Integer> b;
    public static final HashMap<String, String> c;
    public static final HashMap<String, String> d;
    public static final HashMap<String, String> e;
    public static final a f = new a(null);
    public final Class<?> a;

    public static final class a {
        public a(f fVar) {
        }
    }

    static {
        int i = 0;
        List B = f.B(p0.z.b.a.class, l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, b.class, p0.z.b.c.class, p0.z.b.d.class, e.class, p0.z.b.f.class, g.class, h.class, i.class, j.class, k.class, m.class, n.class, o.class);
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(B, 10));
        for (Object obj : B) {
            int i2 = i + 1;
            if (i >= 0) {
                arrayList.add(new p0.l((Class) obj, Integer.valueOf(i)));
                i = i2;
            } else {
                f.T();
                throw null;
            }
        }
        b = f.W(arrayList);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        c = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        d = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        i.b(values, "primitiveFqNames.values");
        for (T t : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            i.b(t, "kotlinName");
            sb.append(p0.d0.g.F(t, '.', t));
            sb.append("CompanionObject");
            String sb2 = sb.toString();
            hashMap3.put(sb2, ((String) t) + ".Companion");
        }
        for (Map.Entry<Class<? extends p0.c<?>>, Integer> entry : b.entrySet()) {
            int intValue = entry.getValue().intValue();
            String name = entry.getKey().getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        e = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.k.a.a.h2(hashMap3.size()));
        for (T t2 : hashMap3.entrySet()) {
            linkedHashMap.put(t2.getKey(), p0.d0.g.G((String) t2.getValue(), '.', null, 2));
        }
    }

    public d(Class<?> cls) {
        if (cls != null) {
            this.a = cls;
        } else {
            i.f("jClass");
            throw null;
        }
    }

    @Override // p0.a.c
    public String a() {
        String str;
        Class<?> cls = this.a;
        String str2 = null;
        if (cls == null) {
            i.f("jClass");
            throw null;
        } else if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        } else {
            if (cls.isArray()) {
                Class<?> componentType = cls.getComponentType();
                i.b(componentType, "componentType");
                if (componentType.isPrimitive() && (str = e.get(componentType.getName())) != null) {
                    str2 = o0.b.a.a.a.h(str, "Array");
                }
                if (str2 != null) {
                    return str2;
                }
                return "kotlin.Array";
            }
            String str3 = e.get(cls.getName());
            return str3 != null ? str3 : cls.getCanonicalName();
        }
    }

    @Override // p0.a.c
    public boolean b(Object obj) {
        Class<?> cls = this.a;
        if (cls != null) {
            Map<Class<? extends p0.c<?>>, Integer> map = b;
            if (map != null) {
                Integer num = map.get(cls);
                if (num != null) {
                    return x.b(obj, num.intValue());
                }
                if (cls.isPrimitive()) {
                    cls = o0.k.a.a.I0(o0.k.a.a.M0(cls));
                }
                return cls.isInstance(obj);
            }
            throw new p0.q("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        }
        i.f("jClass");
        throw null;
    }

    @Override // p0.z.c.c
    public Class<?> c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && i.a(o0.k.a.a.I0(this), o0.k.a.a.I0((c) obj));
    }

    @Override // p0.a.c
    public int hashCode() {
        return o0.k.a.a.I0(this).hashCode();
    }

    public String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
