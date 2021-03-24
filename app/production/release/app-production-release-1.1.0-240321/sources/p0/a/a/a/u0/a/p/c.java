package p0.a.a.a.u0.a.p;

import com.karumi.dexter.BuildConfig;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.a.o.b;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.q;
import p0.v.f;
import p0.z.c.i;

public final class c {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final p0.a.a.a.u0.f.a e;
    public static final b f;
    public static final p0.a.a.a.u0.f.a g;
    public static final HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.a> h = new HashMap<>();
    public static final HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.a> i = new HashMap<>();
    public static final HashMap<p0.a.a.a.u0.f.c, b> j = new HashMap<>();
    public static final HashMap<p0.a.a.a.u0.f.c, b> k = new HashMap<>();
    public static final List<a> l;
    public static final c m;

    public static final class a {
        public final p0.a.a.a.u0.f.a a;
        public final p0.a.a.a.u0.f.a b;
        public final p0.a.a.a.u0.f.a c;

        public a(p0.a.a.a.u0.f.a aVar, p0.a.a.a.u0.f.a aVar2, p0.a.a.a.u0.f.a aVar3) {
            this.a = aVar;
            this.b = aVar2;
            this.c = aVar3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public int hashCode() {
            p0.a.a.a.u0.f.a aVar = this.a;
            int i = 0;
            int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
            p0.a.a.a.u0.f.a aVar2 = this.b;
            int hashCode2 = (hashCode + (aVar2 != null ? aVar2.hashCode() : 0)) * 31;
            p0.a.a.a.u0.f.a aVar3 = this.c;
            if (aVar3 != null) {
                i = aVar3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            StringBuilder s = o0.b.a.a.a.s("PlatformMutabilityMapping(javaClass=");
            s.append(this.a);
            s.append(", kotlinReadOnly=");
            s.append(this.b);
            s.append(", kotlinMutable=");
            s.append(this.c);
            s.append(")");
            return s.toString();
        }
    }

    static {
        c cVar = new c();
        m = cVar;
        StringBuilder sb = new StringBuilder();
        b.EnumC0136b bVar = b.EnumC0136b.Function;
        sb.append(bVar.f.toString());
        sb.append(".");
        sb.append(bVar.g);
        a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        b.EnumC0136b bVar2 = b.EnumC0136b.KFunction;
        sb2.append(bVar2.f.toString());
        sb2.append(".");
        sb2.append(bVar2.g);
        b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        b.EnumC0136b bVar3 = b.EnumC0136b.SuspendFunction;
        sb3.append(bVar3.f.toString());
        sb3.append(".");
        sb3.append(bVar3.g);
        c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        b.EnumC0136b bVar4 = b.EnumC0136b.KSuspendFunction;
        sb4.append(bVar4.f.toString());
        sb4.append(".");
        sb4.append(bVar4.g);
        d = sb4.toString();
        p0.a.a.a.u0.f.a l2 = p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b("kotlin.jvm.functions.FunctionN"));
        i.b(l2, "ClassId.topLevel(FqName(…vm.functions.FunctionN\"))");
        e = l2;
        p0.a.a.a.u0.f.b b2 = l2.b();
        i.b(b2, "FUNCTION_N_CLASS_ID.asSingleFqName()");
        f = b2;
        p0.a.a.a.u0.f.a l3 = p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b("kotlin.reflect.KFunction"));
        i.b(l3, "ClassId.topLevel(FqName(…tlin.reflect.KFunction\"))");
        g = l3;
        g.d dVar = g.k;
        p0.a.a.a.u0.f.a l4 = p0.a.a.a.u0.f.a.l(dVar.H);
        i.b(l4, "ClassId.topLevel(FQ_NAMES.iterable)");
        p0.a.a.a.u0.f.b bVar5 = dVar.P;
        i.b(bVar5, "FQ_NAMES.mutableIterable");
        p0.a.a.a.u0.f.b h2 = l4.h();
        p0.a.a.a.u0.f.b h3 = l4.h();
        i.b(h3, "kotlinReadOnly.packageFqName");
        p0.a.a.a.u0.f.b T2 = o0.k.a.a.T2(bVar5, h3);
        p0.a.a.a.u0.f.a aVar = new p0.a.a.a.u0.f.a(h2, T2, false);
        p0.a.a.a.u0.f.a l5 = p0.a.a.a.u0.f.a.l(dVar.G);
        i.b(l5, "ClassId.topLevel(FQ_NAMES.iterator)");
        p0.a.a.a.u0.f.b bVar6 = dVar.O;
        i.b(bVar6, "FQ_NAMES.mutableIterator");
        p0.a.a.a.u0.f.b h4 = l5.h();
        p0.a.a.a.u0.f.b h5 = l5.h();
        i.b(h5, "kotlinReadOnly.packageFqName");
        p0.a.a.a.u0.f.a aVar2 = new p0.a.a.a.u0.f.a(h4, o0.k.a.a.T2(bVar6, h5), false);
        p0.a.a.a.u0.f.a l6 = p0.a.a.a.u0.f.a.l(dVar.I);
        i.b(l6, "ClassId.topLevel(FQ_NAMES.collection)");
        p0.a.a.a.u0.f.b bVar7 = dVar.Q;
        i.b(bVar7, "FQ_NAMES.mutableCollection");
        p0.a.a.a.u0.f.b h6 = l6.h();
        p0.a.a.a.u0.f.b h7 = l6.h();
        i.b(h7, "kotlinReadOnly.packageFqName");
        p0.a.a.a.u0.f.a aVar3 = new p0.a.a.a.u0.f.a(h6, o0.k.a.a.T2(bVar7, h7), false);
        p0.a.a.a.u0.f.a l7 = p0.a.a.a.u0.f.a.l(dVar.J);
        i.b(l7, "ClassId.topLevel(FQ_NAMES.list)");
        p0.a.a.a.u0.f.b bVar8 = dVar.R;
        i.b(bVar8, "FQ_NAMES.mutableList");
        p0.a.a.a.u0.f.b h8 = l7.h();
        p0.a.a.a.u0.f.b h9 = l7.h();
        i.b(h9, "kotlinReadOnly.packageFqName");
        p0.a.a.a.u0.f.a aVar4 = new p0.a.a.a.u0.f.a(h8, o0.k.a.a.T2(bVar8, h9), false);
        p0.a.a.a.u0.f.a l8 = p0.a.a.a.u0.f.a.l(dVar.L);
        i.b(l8, "ClassId.topLevel(FQ_NAMES.set)");
        p0.a.a.a.u0.f.b bVar9 = dVar.T;
        i.b(bVar9, "FQ_NAMES.mutableSet");
        p0.a.a.a.u0.f.b h10 = l8.h();
        p0.a.a.a.u0.f.b h11 = l8.h();
        i.b(h11, "kotlinReadOnly.packageFqName");
        p0.a.a.a.u0.f.a aVar5 = new p0.a.a.a.u0.f.a(h10, o0.k.a.a.T2(bVar9, h11), false);
        p0.a.a.a.u0.f.a l9 = p0.a.a.a.u0.f.a.l(dVar.K);
        i.b(l9, "ClassId.topLevel(FQ_NAMES.listIterator)");
        p0.a.a.a.u0.f.b bVar10 = dVar.S;
        i.b(bVar10, "FQ_NAMES.mutableListIterator");
        p0.a.a.a.u0.f.b h12 = l9.h();
        p0.a.a.a.u0.f.b h13 = l9.h();
        i.b(h13, "kotlinReadOnly.packageFqName");
        p0.a.a.a.u0.f.a aVar6 = new p0.a.a.a.u0.f.a(h12, o0.k.a.a.T2(bVar10, h13), false);
        p0.a.a.a.u0.f.a l10 = p0.a.a.a.u0.f.a.l(dVar.M);
        i.b(l10, "ClassId.topLevel(FQ_NAMES.map)");
        p0.a.a.a.u0.f.b bVar11 = dVar.U;
        i.b(bVar11, "FQ_NAMES.mutableMap");
        p0.a.a.a.u0.f.b h14 = l10.h();
        p0.a.a.a.u0.f.b h15 = l10.h();
        i.b(h15, "kotlinReadOnly.packageFqName");
        p0.a.a.a.u0.f.a aVar7 = new p0.a.a.a.u0.f.a(h14, o0.k.a.a.T2(bVar11, h15), false);
        p0.a.a.a.u0.f.a d2 = p0.a.a.a.u0.f.a.l(dVar.M).d(dVar.N.f());
        i.b(d2, "ClassId.topLevel(FQ_NAME…MES.mapEntry.shortName())");
        p0.a.a.a.u0.f.b bVar12 = dVar.V;
        i.b(bVar12, "FQ_NAMES.mutableMapEntry");
        p0.a.a.a.u0.f.b h16 = d2.h();
        p0.a.a.a.u0.f.b h17 = d2.h();
        i.b(h17, "kotlinReadOnly.packageFqName");
        List<a> B = f.B(new a(cVar.d(Iterable.class), l4, aVar), new a(cVar.d(Iterator.class), l5, aVar2), new a(cVar.d(Collection.class), l6, aVar3), new a(cVar.d(List.class), l7, aVar4), new a(cVar.d(Set.class), l8, aVar5), new a(cVar.d(ListIterator.class), l9, aVar6), new a(cVar.d(Map.class), l10, aVar7), new a(cVar.d(Map.Entry.class), d2, new p0.a.a.a.u0.f.a(h16, o0.k.a.a.T2(bVar12, h17), false)));
        l = B;
        p0.a.a.a.u0.f.c cVar2 = dVar.a;
        i.b(cVar2, "FQ_NAMES.any");
        cVar.c(Object.class, cVar2);
        p0.a.a.a.u0.f.c cVar3 = dVar.f;
        i.b(cVar3, "FQ_NAMES.string");
        cVar.c(String.class, cVar3);
        p0.a.a.a.u0.f.c cVar4 = dVar.e;
        i.b(cVar4, "FQ_NAMES.charSequence");
        cVar.c(CharSequence.class, cVar4);
        p0.a.a.a.u0.f.b bVar13 = dVar.r;
        i.b(bVar13, "FQ_NAMES.throwable");
        p0.a.a.a.u0.f.a d3 = cVar.d(Throwable.class);
        p0.a.a.a.u0.f.a l11 = p0.a.a.a.u0.f.a.l(bVar13);
        i.b(l11, "ClassId.topLevel(kotlinFqName)");
        cVar.a(d3, l11);
        p0.a.a.a.u0.f.c cVar5 = dVar.c;
        i.b(cVar5, "FQ_NAMES.cloneable");
        cVar.c(Cloneable.class, cVar5);
        p0.a.a.a.u0.f.c cVar6 = dVar.p;
        i.b(cVar6, "FQ_NAMES.number");
        cVar.c(Number.class, cVar6);
        p0.a.a.a.u0.f.b bVar14 = dVar.s;
        i.b(bVar14, "FQ_NAMES.comparable");
        p0.a.a.a.u0.f.a d4 = cVar.d(Comparable.class);
        p0.a.a.a.u0.f.a l12 = p0.a.a.a.u0.f.a.l(bVar14);
        i.b(l12, "ClassId.topLevel(kotlinFqName)");
        cVar.a(d4, l12);
        p0.a.a.a.u0.f.c cVar7 = dVar.q;
        i.b(cVar7, "FQ_NAMES._enum");
        cVar.c(Enum.class, cVar7);
        p0.a.a.a.u0.f.b bVar15 = dVar.y;
        i.b(bVar15, "FQ_NAMES.annotation");
        p0.a.a.a.u0.f.a d5 = cVar.d(Annotation.class);
        p0.a.a.a.u0.f.a l13 = p0.a.a.a.u0.f.a.l(bVar15);
        i.b(l13, "ClassId.topLevel(kotlinFqName)");
        cVar.a(d5, l13);
        for (a aVar8 : B) {
            p0.a.a.a.u0.f.a aVar9 = aVar8.a;
            p0.a.a.a.u0.f.a aVar10 = aVar8.b;
            p0.a.a.a.u0.f.a aVar11 = aVar8.c;
            cVar.a(aVar9, aVar10);
            p0.a.a.a.u0.f.b b3 = aVar11.b();
            i.b(b3, "mutableClassId.asSingleFqName()");
            HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.a> hashMap = i;
            p0.a.a.a.u0.f.c i2 = b3.i();
            i.b(i2, "kotlinFqNameUnsafe.toUnsafe()");
            hashMap.put(i2, aVar9);
            p0.a.a.a.u0.f.b b4 = aVar10.b();
            i.b(b4, "readOnlyClassId.asSingleFqName()");
            p0.a.a.a.u0.f.b b5 = aVar11.b();
            i.b(b5, "mutableClassId.asSingleFqName()");
            HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.b> hashMap2 = j;
            p0.a.a.a.u0.f.c i3 = aVar11.b().i();
            i.b(i3, "mutableClassId.asSingleFqName().toUnsafe()");
            hashMap2.put(i3, b4);
            HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.b> hashMap3 = k;
            p0.a.a.a.u0.f.c i4 = b4.i();
            i.b(i4, "readOnlyFqName.toUnsafe()");
            hashMap3.put(i4, b5);
        }
        p0.a.a.a.u0.j.v.c[] values = p0.a.a.a.u0.j.v.c.values();
        for (int i5 = 0; i5 < 8; i5++) {
            p0.a.a.a.u0.j.v.c cVar8 = values[i5];
            p0.a.a.a.u0.f.a l14 = p0.a.a.a.u0.f.a.l(cVar8.p());
            i.b(l14, "ClassId.topLevel(jvmType.wrapperFqName)");
            p0.a.a.a.u0.f.a l15 = p0.a.a.a.u0.f.a.l(g.t(cVar8.n()));
            i.b(l15, "ClassId.topLevel(KotlinB…e(jvmType.primitiveType))");
            cVar.a(l14, l15);
        }
        p0.a.a.a.u0.a.c cVar9 = p0.a.a.a.u0.a.c.b;
        Set<p0.a.a.a.u0.f.a> unmodifiableSet = Collections.unmodifiableSet(p0.a.a.a.u0.a.c.a);
        i.b(unmodifiableSet, "Collections.unmodifiableSet(classIds)");
        for (p0.a.a.a.u0.f.a aVar12 : unmodifiableSet) {
            StringBuilder s = o0.b.a.a.a.s("kotlin.jvm.internal.");
            s.append(aVar12.j().j());
            s.append("CompanionObject");
            p0.a.a.a.u0.f.a l16 = p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b(s.toString()));
            i.b(l16, "ClassId.topLevel(FqName(…g() + \"CompanionObject\"))");
            p0.a.a.a.u0.f.a d6 = aVar12.d(p0.a.a.a.u0.f.f.b);
            i.b(d6, "classId.createNestedClas…AME_FOR_COMPANION_OBJECT)");
            cVar.a(l16, d6);
        }
        for (int i6 = 0; i6 < 23; i6++) {
            p0.a.a.a.u0.f.a l17 = p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b(o0.b.a.a.a.c("kotlin.jvm.functions.Function", i6)));
            i.b(l17, "ClassId.topLevel(FqName(…m.functions.Function$i\"))");
            p0.a.a.a.u0.f.a aVar13 = new p0.a.a.a.u0.f.a(g.f, d.n(g.m(i6)));
            i.b(aVar13, "KotlinBuiltIns.getFunctionClassId(i)");
            cVar.a(l17, aVar13);
            cVar.b(new p0.a.a.a.u0.f.b(b + i6), g);
        }
        for (int i7 = 0; i7 < 22; i7++) {
            b.EnumC0136b bVar16 = b.EnumC0136b.KSuspendFunction;
            cVar.b(new p0.a.a.a.u0.f.b(o0.b.a.a.a.c(bVar16.f.toString() + "." + bVar16.g, i7)), g);
        }
        p0.a.a.a.u0.f.b i8 = g.k.b.i();
        i.b(i8, "FQ_NAMES.nothing.toSafe()");
        p0.a.a.a.u0.f.a d7 = cVar.d(Void.class);
        HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.a> hashMap4 = i;
        p0.a.a.a.u0.f.c i9 = i8.i();
        i.b(i9, "kotlinFqNameUnsafe.toUnsafe()");
        hashMap4.put(i9, d7);
    }

    public static e k(c cVar, p0.a.a.a.u0.f.b bVar, g gVar, Integer num, int i2) {
        int i3 = i2 & 4;
        Objects.requireNonNull(cVar);
        if (bVar == null) {
            i.f("fqName");
            throw null;
        } else if (gVar != null) {
            p0.a.a.a.u0.f.a j2 = cVar.j(bVar);
            if (j2 != null) {
                return gVar.i(j2.b());
            }
            return null;
        } else {
            i.f("builtIns");
            throw null;
        }
    }

    public final void a(p0.a.a.a.u0.f.a aVar, p0.a.a.a.u0.f.a aVar2) {
        HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.a> hashMap = h;
        p0.a.a.a.u0.f.c i2 = aVar.b().i();
        i.b(i2, "javaClassId.asSingleFqName().toUnsafe()");
        hashMap.put(i2, aVar2);
        p0.a.a.a.u0.f.b b2 = aVar2.b();
        i.b(b2, "kotlinClassId.asSingleFqName()");
        HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.a> hashMap2 = i;
        p0.a.a.a.u0.f.c i3 = b2.i();
        i.b(i3, "kotlinFqNameUnsafe.toUnsafe()");
        hashMap2.put(i3, aVar);
    }

    public final void b(p0.a.a.a.u0.f.b bVar, p0.a.a.a.u0.f.a aVar) {
        HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.a> hashMap = i;
        p0.a.a.a.u0.f.c i2 = bVar.i();
        i.b(i2, "kotlinFqNameUnsafe.toUnsafe()");
        hashMap.put(i2, aVar);
    }

    public final void c(Class<?> cls, p0.a.a.a.u0.f.c cVar) {
        p0.a.a.a.u0.f.b i2 = cVar.i();
        i.b(i2, "kotlinFqName.toSafe()");
        p0.a.a.a.u0.f.a d2 = d(cls);
        p0.a.a.a.u0.f.a l2 = p0.a.a.a.u0.f.a.l(i2);
        i.b(l2, "ClassId.topLevel(kotlinFqName)");
        a(d2, l2);
    }

    public final p0.a.a.a.u0.f.a d(Class<?> cls) {
        p0.a.a.a.u0.f.a aVar;
        String str;
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            aVar = p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b(cls.getCanonicalName()));
            str = "ClassId.topLevel(FqName(clazz.canonicalName))";
        } else {
            aVar = d(declaringClass).d(d.n(cls.getSimpleName()));
            str = "classId(outer).createNes…tifier(clazz.simpleName))";
        }
        i.b(aVar, str);
        return aVar;
    }

    public final e e(e eVar) {
        if (eVar != null) {
            return f(eVar, k, "read-only");
        }
        i.f("readOnly");
        throw null;
    }

    public final e f(e eVar, Map<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.b> map, String str) {
        p0.a.a.a.u0.f.b bVar = map.get(p0.a.a.a.u0.j.g.g(eVar));
        if (bVar != null) {
            e i2 = p0.a.a.a.u0.j.u.b.f(eVar).i(bVar);
            i.b(i2, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
            return i2;
        }
        throw new IllegalArgumentException("Given class " + eVar + " is not a " + str + " collection");
    }

    public final boolean g(p0.a.a.a.u0.f.c cVar, String str) {
        Integer I;
        String b2 = cVar.b();
        i.b(b2, "kotlinFqName.asString()");
        String E = p0.d0.g.E(b2, str, BuildConfig.FLAVOR);
        if (E.length() > 0) {
            if ((E.length() > 0 && p0.a.a.a.u0.m.o1.c.z(E.charAt(0), '0', false)) || (I = p0.d0.g.I(E, 10)) == null || I.intValue() < 23) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean h(e eVar) {
        if (eVar != null) {
            p0.a.a.a.u0.f.c g2 = p0.a.a.a.u0.j.g.g(eVar);
            HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.b> hashMap = j;
            if (hashMap != null) {
                return hashMap.containsKey(g2);
            }
            throw new q("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        }
        i.f("mutable");
        throw null;
    }

    public final boolean i(e eVar) {
        if (eVar != null) {
            p0.a.a.a.u0.f.c g2 = p0.a.a.a.u0.j.g.g(eVar);
            HashMap<p0.a.a.a.u0.f.c, p0.a.a.a.u0.f.b> hashMap = k;
            if (hashMap != null) {
                return hashMap.containsKey(g2);
            }
            throw new q("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        }
        i.f("readOnly");
        throw null;
    }

    public final p0.a.a.a.u0.f.a j(p0.a.a.a.u0.f.b bVar) {
        return h.get(bVar.i());
    }

    public final p0.a.a.a.u0.f.a l(p0.a.a.a.u0.f.c cVar) {
        return (!g(cVar, a) && !g(cVar, c)) ? (!g(cVar, b) && !g(cVar, d)) ? i.get(cVar) : g : e;
    }
}
