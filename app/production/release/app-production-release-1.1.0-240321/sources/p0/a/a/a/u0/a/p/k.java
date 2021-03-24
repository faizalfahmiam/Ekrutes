package p0.a.a.a.u0.a.p;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.x;
import p0.a.a.a.u0.d.b.r;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.g0;
import p0.a.a.a.u0.m.k0;
import p0.a.j;
import p0.g;
import p0.l;
import p0.v.n;
import p0.z.c.f;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public class k implements p0.a.a.a.u0.b.b1.a, p0.a.a.a.u0.b.b1.c {
    public static final /* synthetic */ j[] i = {u.c(new p(u.a(k.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), u.c(new p(u.a(k.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};
    public static final Set<String> j;
    public static final Set<String> k;
    public static final Set<String> l;
    public static final Set<String> m;
    public static final Set<String> n;
    public static final Set<String> o;
    public static final a p;
    public final c a;
    public final g b;
    public final g c;
    public final d0 d;
    public final p0.a.a.a.u0.l.g e;
    public final p0.a.a.a.u0.l.a<p0.a.a.a.u0.f.b, e> f;
    public final p0.a.a.a.u0.l.g g;
    public final w h;

    public static final class a {
        public a(f fVar) {
        }

        public final boolean a(p0.a.a.a.u0.f.c cVar) {
            g.d dVar = p0.a.a.a.u0.a.g.k;
            if (!i.a(cVar, dVar.g)) {
                if (cVar != null) {
                    return dVar.k0.get(cVar) != null;
                }
                p0.a.a.a.u0.a.g.a(75);
                throw null;
            }
        }
    }

    public enum b {
        BLACK_LIST,
        WHITE_LIST,
        NOT_CONSIDERED,
        DROP
    }

    public static final class c extends p0.z.c.j implements p0.z.b.a<k0> {
        public final /* synthetic */ k g;
        public final /* synthetic */ p0.a.a.a.u0.l.j h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(k kVar, p0.a.a.a.u0.l.j jVar) {
            super(0);
            this.g = kVar;
            this.h = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public k0 invoke() {
            Objects.requireNonNull(e.h);
            return o0.k.a.a.k0((w) this.g.b.getValue(), e.g, new x(this.h, (w) this.g.b.getValue())).p();
        }
    }

    public static final class d extends p0.z.c.j implements p0.z.b.a<h> {
        public final /* synthetic */ k g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(k kVar) {
            super(0);
            this.g = kVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public h invoke() {
            p0.a.a.a.u0.a.g t = this.g.h.t();
            p0.a.a.a.u0.f.d dVar = p0.a.a.a.u0.b.a1.g.a;
            if (t != null) {
                g.d dVar2 = p0.a.a.a.u0.a.g.k;
                p0.a.a.a.u0.f.b bVar = dVar2.v;
                i.b(bVar, "KotlinBuiltIns.FQ_NAMES.replaceWith");
                p0.a.a.a.u0.b.a1.j jVar = new p0.a.a.a.u0.b.a1.j(t, bVar, p0.v.f.E(new l(p0.a.a.a.u0.b.a1.g.d, new p0.a.a.a.u0.j.s.w(BuildConfig.FLAVOR)), new l(p0.a.a.a.u0.b.a1.g.e, new p0.a.a.a.u0.j.s.b(p0.v.l.f, new p0.a.a.a.u0.b.a1.f(t)))));
                p0.a.a.a.u0.f.b bVar2 = dVar2.t;
                i.b(bVar2, "KotlinBuiltIns.FQ_NAMES.deprecated");
                p0.a.a.a.u0.f.d dVar3 = p0.a.a.a.u0.b.a1.g.c;
                p0.a.a.a.u0.f.a l = p0.a.a.a.u0.f.a.l(dVar2.u);
                i.b(l, "ClassId.topLevel(KotlinB…Q_NAMES.deprecationLevel)");
                p0.a.a.a.u0.f.d n = p0.a.a.a.u0.f.d.n("WARNING");
                i.b(n, "Name.identifier(level)");
                return h.c.a(o0.k.a.a.c2(new p0.a.a.a.u0.b.a1.j(t, bVar2, p0.v.f.E(new l(p0.a.a.a.u0.b.a1.g.a, new p0.a.a.a.u0.j.s.w("This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version")), new l(p0.a.a.a.u0.b.a1.g.b, new p0.a.a.a.u0.j.s.a(jVar)), new l(dVar3, new p0.a.a.a.u0.j.s.k(l, n))))));
            }
            i.f("$this$createDeprecatedAnnotation");
            throw null;
        }
    }

    static {
        r rVar = r.a;
        a aVar = new a(null);
        p = aVar;
        j = p0.v.f.L(rVar.d("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        Objects.requireNonNull(aVar);
        List<p0.a.a.a.u0.j.v.c> B = p0.v.f.B(p0.a.a.a.u0.j.v.c.BOOLEAN, p0.a.a.a.u0.j.v.c.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (p0.a.a.a.u0.j.v.c cVar : B) {
            String j2 = cVar.p().f().j();
            i.b(j2, "it.wrapperFqName.shortName().asString()");
            String[] strArr = new String[1];
            StringBuilder sb = new StringBuilder();
            String str = cVar.g;
            if (str != null) {
                sb.append(str);
                sb.append("Value()");
                sb.append(cVar.m());
                strArr[0] = sb.toString();
                p0.v.f.b(linkedHashSet, rVar.c(j2, strArr));
            } else {
                p0.a.a.a.u0.j.v.c.f(11);
                throw null;
            }
        }
        k = p0.v.f.K(p0.v.f.K(p0.v.f.K(p0.v.f.K(p0.v.f.K(linkedHashSet, rVar.d("List", "sort(Ljava/util/Comparator;)V")), rVar.c("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), rVar.c("Double", "isInfinite()Z", "isNaN()Z")), rVar.c("Float", "isInfinite()Z", "isNaN()Z")), rVar.c("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V"));
        l = p0.v.f.K(p0.v.f.K(p0.v.f.K(p0.v.f.K(p0.v.f.K(p0.v.f.K(rVar.c("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), rVar.d("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), rVar.c("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), rVar.c("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), rVar.d("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), rVar.d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), rVar.d("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        m = p0.v.f.K(p0.v.f.K(rVar.d("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), rVar.d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), rVar.d("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Objects.requireNonNull(p);
        p0.a.a.a.u0.j.v.c cVar2 = p0.a.a.a.u0.j.v.c.BYTE;
        List<p0.a.a.a.u0.j.v.c> B2 = p0.v.f.B(p0.a.a.a.u0.j.v.c.BOOLEAN, cVar2, p0.a.a.a.u0.j.v.c.DOUBLE, p0.a.a.a.u0.j.v.c.FLOAT, cVar2, p0.a.a.a.u0.j.v.c.INT, p0.a.a.a.u0.j.v.c.LONG, p0.a.a.a.u0.j.v.c.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (p0.a.a.a.u0.j.v.c cVar3 : B2) {
            String j3 = cVar3.p().f().j();
            i.b(j3, "it.wrapperFqName.shortName().asString()");
            String[] a2 = rVar.a("Ljava/lang/String;");
            p0.v.f.b(linkedHashSet2, rVar.c(j3, (String[]) Arrays.copyOf(a2, a2.length)));
        }
        String[] a3 = rVar.a("D");
        Set K = p0.v.f.K(linkedHashSet2, rVar.c("Float", (String[]) Arrays.copyOf(a3, a3.length)));
        String[] a4 = rVar.a("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        n = p0.v.f.K(K, rVar.c("String", (String[]) Arrays.copyOf(a4, a4.length)));
        String[] a5 = rVar.a("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        o = rVar.c("Throwable", (String[]) Arrays.copyOf(a5, a5.length));
    }

    public k(w wVar, p0.a.a.a.u0.l.j jVar, p0.z.b.a<? extends w> aVar, p0.z.b.a<Boolean> aVar2) {
        if (jVar != null) {
            this.h = wVar;
            this.a = c.m;
            this.b = o0.k.a.a.Y1(aVar);
            this.c = o0.k.a.a.Y1(aVar2);
            p0.a.a.a.u0.b.c1.k kVar = new p0.a.a.a.u0.b.c1.k(new l(this, wVar, new p0.a.a.a.u0.f.b("java.io")), p0.a.a.a.u0.f.d.n("Serializable"), v.ABSTRACT, p0.a.a.a.u0.b.f.INTERFACE, o0.k.a.a.c2(new g0(jVar, new m(this))), m0.a, false, jVar);
            kVar.J0(i.b.b, n.f, null);
            k0 p2 = kVar.p();
            p0.z.c.i.b(p2, "mockSerializableClass.defaultType");
            this.d = p2;
            this.e = jVar.a(new c(this, jVar));
            this.f = jVar.e();
            this.g = jVar.a(new d(this));
            return;
        }
        p0.z.c.i.f("storageManager");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.b1.a
    public Collection<d0> a(e eVar) {
        if (eVar != null) {
            p0.a.a.a.u0.f.c i2 = p0.a.a.a.u0.j.u.b.i(eVar);
            a aVar = p;
            boolean z = true;
            if (aVar.a(i2)) {
                k0 k0Var = (k0) o0.k.a.a.b1(this.e, i[0]);
                p0.z.c.i.b(k0Var, "cloneableType");
                return p0.v.f.B(k0Var, this.d);
            }
            if (!aVar.a(i2)) {
                p0.a.a.a.u0.f.a l2 = c.m.l(i2);
                if (l2 != null) {
                    try {
                        z = Serializable.class.isAssignableFrom(Class.forName(l2.b().b()));
                    } catch (ClassNotFoundException unused) {
                    }
                }
                z = false;
            }
            return z ? o0.k.a.a.c2(this.d) : p0.v.l.f;
        }
        p0.z.c.i.f("classDescriptor");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.b1.a
    public Collection b(e eVar) {
        p0.a.a.a.u0.d.a.b0.n.e f2;
        Set<p0.a.a.a.u0.f.d> e2;
        n nVar = n.f;
        if (eVar != null) {
            return (!g() || (f2 = f(eVar)) == null || (e2 = f2.F0().e()) == null) ? nVar : e2;
        }
        p0.z.c.i.f("classDescriptor");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f5, code lost:
        if (p0.a.a.a.u0.a.p.k.n.contains(r0.i(r2, o0.k.a.a.F(r11, false, false, 3))) == false) goto L_0x00f9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00e1  */
    @Override // p0.a.a.a.u0.b.b1.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Collection<p0.a.a.a.u0.b.d> c(p0.a.a.a.u0.b.e r15) {
        /*
        // Method dump skipped, instructions count: 366
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.a.p.k.c(p0.a.a.a.u0.b.e):java.util.Collection");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.util.ArrayList */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x02bf, code lost:
        if (r1 != 3) goto L_0x02e7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02ed  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x02f1  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0193 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02f6 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0252 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0236  */
    @Override // p0.a.a.a.u0.b.b1.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Collection<p0.a.a.a.u0.b.l0> d(p0.a.a.a.u0.f.d r14, p0.a.a.a.u0.b.e r15) {
        /*
        // Method dump skipped, instructions count: 789
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.a.p.k.d(p0.a.a.a.u0.f.d, p0.a.a.a.u0.b.e):java.util.Collection");
    }

    @Override // p0.a.a.a.u0.b.b1.c
    public boolean e(e eVar, l0 l0Var) {
        if (eVar != null) {
            p0.a.a.a.u0.d.a.b0.n.e f2 = f(eVar);
            if (f2 == null || !l0Var.r().q(p0.a.a.a.u0.b.b1.d.a)) {
                return true;
            }
            if (!g()) {
                return false;
            }
            String F = o0.k.a.a.F(l0Var, false, false, 3);
            p0.a.a.a.u0.d.a.b0.n.g J0 = f2.F0();
            p0.a.a.a.u0.f.d d2 = l0Var.d();
            p0.z.c.i.b(d2, "functionDescriptor.name");
            Collection<l0> a2 = J0.a(d2, p0.a.a.a.u0.c.a.d.g);
            if (!(a2 instanceof Collection) || !a2.isEmpty()) {
                Iterator<T> it = a2.iterator();
                while (it.hasNext()) {
                    if (p0.z.c.i.a(o0.k.a.a.F(it.next(), false, false, 3), F)) {
                        return true;
                    }
                }
            }
            return false;
        }
        p0.z.c.i.f("classDescriptor");
        throw null;
    }

    public final p0.a.a.a.u0.d.a.b0.n.e f(e eVar) {
        p0.a.a.a.u0.f.a l2;
        p0.a.a.a.u0.f.b b2;
        p0.a.a.a.u0.d.a.b0.n.e eVar2 = null;
        if (eVar == null) {
            p0.a.a.a.u0.a.g.a(R.styleable.AppCompatTheme_textAppearancePopupMenuHeader);
            throw null;
        } else if (p0.a.a.a.u0.a.g.c(eVar, p0.a.a.a.u0.a.g.k.a) || !p0.a.a.a.u0.a.g.N(eVar)) {
            return null;
        } else {
            p0.a.a.a.u0.f.c i2 = p0.a.a.a.u0.j.u.b.i(eVar);
            if (!i2.f() || (l2 = this.a.l(i2)) == null || (b2 = l2.b()) == null) {
                return null;
            }
            p0.z.c.i.b(b2, "j2kClassMap.mapKotlinToJ…leFqName() ?: return null");
            e A2 = o0.k.a.a.A2((w) this.b.getValue(), b2, p0.a.a.a.u0.c.a.d.g);
            if (A2 instanceof p0.a.a.a.u0.d.a.b0.n.e) {
                eVar2 = A2;
            }
            return eVar2;
        }
    }

    public final boolean g() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }
}
