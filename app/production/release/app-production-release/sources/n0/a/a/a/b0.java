package n0.a.a.a;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.regex.Matcher;
import n0.a.a.a.t0.h;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.e0;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.g0;
import n0.a.a.a.u0.b.h0;
import n0.a.a.a.u0.b.z0;
import n0.a.f;
import n0.a.j;
import n0.t;
import n0.z.c.b;
import n0.z.c.i;
import n0.z.c.p;
import n0.z.c.q;
import n0.z.c.u;

public abstract class b0<R> extends f<R> implements j<R> {
    public static final Object m = new Object();
    public final k0<Field> g;
    public final j0<f0> h;
    public final m i;
    public final String j;
    public final String k;
    public final Object l;

    public static abstract class a<PropertyType, ReturnType> extends f<ReturnType> implements f<ReturnType> {
        @Override // n0.a.a.a.f
        public m c() {
            return m().i;
        }

        @Override // n0.a.a.a.f
        public boolean k() {
            Object obj = m().l;
            int i = n0.z.c.b.h;
            return !i.a(obj, b.a.f);
        }

        public abstract e0 l();

        public abstract b0<PropertyType> m();
    }

    public static abstract class b<R> extends a<R, R> implements Object<R> {
        public static final /* synthetic */ j[] i = {u.c(new p(u.a(b.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;")), u.c(new p(u.a(b.class), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))};
        public final j0 g = m0.k.a.a.b2(new C0112b(this));
        public final k0 h = m0.k.a.a.Z1(new a(this));

        public static final class a extends n0.z.c.j implements n0.z.b.a<h<?>> {
            public final /* synthetic */ b g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.g = bVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public h<?> invoke() {
                return m0.k.a.a.g(this.g, true);
            }
        }

        /* renamed from: n0.a.a.a.b0$b$b  reason: collision with other inner class name */
        public static final class C0112b extends n0.z.c.j implements n0.z.b.a<g0> {
            public final /* synthetic */ b g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0112b(b bVar) {
                super(0);
                this.g = bVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public g0 invoke() {
                g0 q = this.g.m().f().q();
                if (q != null) {
                    return q;
                }
                f0 m = this.g.m().f();
                Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
                return m0.k.a.a.Q(m, h.a.a);
            }
        }

        @Override // n0.a.a.a.f
        public n0.a.a.a.t0.h<?> a() {
            k0 k0Var = this.h;
            j jVar = i[1];
            return (n0.a.a.a.t0.h) k0Var.a();
        }

        @Override // n0.a.b
        public String d() {
            StringBuilder s = m0.b.a.a.a.s("<get-");
            s.append(m().j);
            s.append('>');
            return s.toString();
        }

        @Override // n0.a.a.a.f
        public n0.a.a.a.u0.b.b f() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (g0) j0Var.a();
        }

        @Override // n0.a.a.a.b0.a
        public e0 l() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (g0) j0Var.a();
        }
    }

    public static abstract class c<R> extends a<R, t> implements Object<R> {
        public static final /* synthetic */ j[] i = {u.c(new p(u.a(c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;")), u.c(new p(u.a(c.class), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))};
        public final j0 g = m0.k.a.a.b2(new b(this));
        public final k0 h = m0.k.a.a.Z1(new a(this));

        public static final class a extends n0.z.c.j implements n0.z.b.a<n0.a.a.a.t0.h<?>> {
            public final /* synthetic */ c g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(c cVar) {
                super(0);
                this.g = cVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public n0.a.a.a.t0.h<?> invoke() {
                return m0.k.a.a.g(this.g, false);
            }
        }

        public static final class b extends n0.z.c.j implements n0.z.b.a<h0> {
            public final /* synthetic */ c g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(c cVar) {
                super(0);
                this.g = cVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public h0 invoke() {
                h0 L0 = this.g.m().f().L0();
                if (L0 != null) {
                    return L0;
                }
                f0 m = this.g.m().f();
                Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
                n0.a.a.a.u0.b.a1.h hVar = h.a.a;
                return m0.k.a.a.R(m, hVar, hVar);
            }
        }

        @Override // n0.a.a.a.f
        public n0.a.a.a.t0.h<?> a() {
            k0 k0Var = this.h;
            j jVar = i[1];
            return (n0.a.a.a.t0.h) k0Var.a();
        }

        @Override // n0.a.b
        public String d() {
            StringBuilder s = m0.b.a.a.a.s("<set-");
            s.append(m().j);
            s.append('>');
            return s.toString();
        }

        @Override // n0.a.a.a.f
        public n0.a.a.a.u0.b.b f() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (h0) j0Var.a();
        }

        @Override // n0.a.a.a.b0.a
        public e0 l() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (h0) j0Var.a();
        }
    }

    public static final class d extends n0.z.c.j implements n0.z.b.a<f0> {
        public final /* synthetic */ b0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(b0 b0Var) {
            super(0);
            this.g = b0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public f0 invoke() {
            Object obj;
            b0 b0Var = this.g;
            m mVar = b0Var.i;
            String str = b0Var.j;
            String str2 = b0Var.k;
            Objects.requireNonNull(mVar);
            n0.d0.c cVar = null;
            if (str == null) {
                i.f("name");
                throw null;
            } else if (str2 != null) {
                Matcher matcher = m.b.f.matcher(str2);
                i.b(matcher, "nativePattern.matcher(input)");
                if (matcher.matches()) {
                    cVar = new n0.d0.c(matcher, str2);
                }
                boolean z = true;
                if (cVar != null) {
                    String str3 = cVar.a().get(1);
                    f0 h = mVar.h(Integer.parseInt(str3));
                    if (h != null) {
                        return h;
                    }
                    StringBuilder w = m0.b.a.a.a.w("Local property #", str3, " not found in ");
                    w.append(mVar.c());
                    throw new h0(w.toString());
                }
                n0.a.a.a.u0.f.d n = n0.a.a.a.u0.f.d.n(str);
                i.b(n, "Name.identifier(name)");
                Collection<f0> k = mVar.k(n);
                ArrayList arrayList = new ArrayList();
                for (T t : k) {
                    p0 p0Var = p0.b;
                    if (i.a(p0.c(t).a(), str2)) {
                        arrayList.add(t);
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (arrayList.size() != 1) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            z0 h2 = ((f0) next).h();
                            Object obj2 = linkedHashMap.get(h2);
                            if (obj2 == null) {
                                obj2 = new ArrayList();
                                linkedHashMap.put(h2, obj2);
                            }
                            ((List) obj2).add(next);
                        }
                        TreeMap treeMap = new TreeMap(p.f);
                        treeMap.putAll(linkedHashMap);
                        Collection values = treeMap.values();
                        i.b(values, "properties\n             …                }).values");
                        List list = (List) n0.v.f.y(values);
                        if (list.size() == 1) {
                            i.b(list, "mostVisibleProperties");
                            obj = n0.v.f.o(list);
                        } else {
                            n0.a.a.a.u0.f.d n2 = n0.a.a.a.u0.f.d.n(str);
                            i.b(n2, "Name.identifier(name)");
                            String x = n0.v.f.x(mVar.k(n2), "\n", null, null, 0, null, o.g, 30);
                            StringBuilder sb = new StringBuilder();
                            sb.append("Property '");
                            sb.append(str);
                            sb.append("' (JVM signature: ");
                            sb.append(str2);
                            sb.append(") not resolved in ");
                            sb.append(mVar);
                            sb.append(':');
                            if (x.length() != 0) {
                                z = false;
                            }
                            sb.append(z ? " no members found" : '\n' + x);
                            throw new h0(sb.toString());
                        }
                    } else {
                        obj = n0.v.f.O(arrayList);
                    }
                    return (f0) obj;
                }
                throw new h0("Property '" + str + "' (JVM signature: " + str2 + ") not resolved in " + mVar);
            } else {
                i.f("signature");
                throw null;
            }
        }
    }

    public static final class e extends n0.z.c.j implements n0.z.b.a<Field> {
        public final /* synthetic */ b0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(b0 b0Var) {
            super(0);
            this.g = b0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
            if (((r4 == null || !r4.r().q(n0.a.a.a.u0.d.a.s.a)) ? r1.r().q(n0.a.a.a.u0.d.a.s.a) : true) != false) goto L_0x0083;
         */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0057  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0085  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00b4 A[SYNTHETIC, Splitter:B:38:0x00b4] */
        /* JADX WARNING: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
        @Override // n0.z.b.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.reflect.Field invoke() {
            /*
            // Method dump skipped, instructions count: 224
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.b0.e.invoke():java.lang.Object");
        }
    }

    public b0(m mVar, String str, String str2, f0 f0Var, Object obj) {
        this.i = mVar;
        this.j = str;
        this.k = str2;
        this.l = obj;
        k0<Field> Z1 = m0.k.a.a.Z1(new e(this));
        i.b(Z1, "ReflectProperties.lazy {…y -> null\n        }\n    }");
        this.g = Z1;
        j0<f0> a2 = m0.k.a.a.a2(f0Var, new d(this));
        i.b(a2, "ReflectProperties.lazySo…or(name, signature)\n    }");
        this.h = a2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b0(n0.a.a.a.m r8, n0.a.a.a.u0.b.f0 r9) {
        /*
            r7 = this;
            n0.a.a.a.u0.f.d r0 = r9.d()
            java.lang.String r3 = r0.j()
            java.lang.String r0 = "descriptor.name.asString()"
            n0.z.c.i.b(r3, r0)
            n0.a.a.a.p0 r0 = n0.a.a.a.p0.b
            n0.a.a.a.e r0 = n0.a.a.a.p0.c(r9)
            java.lang.String r4 = r0.a()
            n0.z.c.b$a r6 = n0.z.c.b.a.f
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.b0.<init>(n0.a.a.a.m, n0.a.a.a.u0.b.f0):void");
    }

    @Override // n0.a.a.a.f
    public n0.a.a.a.t0.h<?> a() {
        return n().a();
    }

    @Override // n0.a.a.a.f
    public m c() {
        return this.i;
    }

    @Override // n0.a.b
    public String d() {
        return this.j;
    }

    public boolean equals(Object obj) {
        n0.a.a.a.u0.f.b bVar = r0.a;
        b0 b0Var = null;
        b0 b0Var2 = (b0) (!(obj instanceof b0) ? null : obj);
        if (b0Var2 == null) {
            if (!(obj instanceof q)) {
                obj = null;
            }
            q qVar = (q) obj;
            n0.a.b a2 = qVar != null ? qVar.a() : null;
            if (a2 instanceof b0) {
                b0Var = a2;
            }
            b0Var2 = b0Var;
        }
        if (b0Var2 == null || !i.a(this.i, b0Var2.i) || !i.a(this.j, b0Var2.j) || !i.a(this.k, b0Var2.k) || !i.a(this.l, b0Var2.l)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = this.j.hashCode();
        return this.k.hashCode() + ((hashCode + (this.i.hashCode() * 31)) * 31);
    }

    @Override // n0.a.a.a.f
    public boolean k() {
        Object obj = this.l;
        int i2 = n0.z.c.b.h;
        return !i.a(obj, b.a.f);
    }

    public final Field l() {
        if (f().o0()) {
            return this.g.a();
        }
        return null;
    }

    /* renamed from: m */
    public f0 f() {
        f0 a2 = this.h.a();
        i.b(a2, "_descriptor()");
        return a2;
    }

    public abstract b<R> n();

    public String toString() {
        n0 n0Var = n0.b;
        return n0.d(f());
    }
}
