package p0.a.a.a;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.regex.Matcher;
import p0.a.a.a.t0.h;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.e0;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.g0;
import p0.a.a.a.u0.b.h0;
import p0.a.a.a.u0.b.z0;
import p0.a.f;
import p0.a.j;
import p0.t;
import p0.z.c.b;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.q;
import p0.z.c.u;

public abstract class b0<R> extends f<R> implements j<R> {
    public static final Object m = new Object();
    public final k0<Field> g;
    public final j0<f0> h;
    public final m i;
    public final String j;
    public final String k;
    public final Object l;

    public static abstract class a<PropertyType, ReturnType> extends f<ReturnType> implements f<ReturnType> {
        @Override // p0.a.a.a.f
        public m c() {
            return m().i;
        }

        @Override // p0.a.a.a.f
        public boolean k() {
            Object obj = m().l;
            int i = p0.z.c.b.h;
            return !i.a(obj, b.a.f);
        }

        public abstract e0 l();

        public abstract b0<PropertyType> m();
    }

    public static abstract class b<R> extends a<R, R> implements Object<R> {
        public static final /* synthetic */ j[] i = {u.c(new p(u.a(b.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;")), u.c(new p(u.a(b.class), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))};
        public final j0 g = o0.k.a.a.b2(new C0126b(this));
        public final k0 h = o0.k.a.a.Z1(new a(this));

        public static final class a extends p0.z.c.j implements p0.z.b.a<h<?>> {
            public final /* synthetic */ b g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.g = bVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public h<?> invoke() {
                return o0.k.a.a.g(this.g, true);
            }
        }

        /* renamed from: p0.a.a.a.b0$b$b  reason: collision with other inner class name */
        public static final class C0126b extends p0.z.c.j implements p0.z.b.a<g0> {
            public final /* synthetic */ b g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0126b(b bVar) {
                super(0);
                this.g = bVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public g0 invoke() {
                g0 q = this.g.m().f().q();
                if (q != null) {
                    return q;
                }
                f0 m = this.g.m().f();
                Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
                return o0.k.a.a.Q(m, h.a.a);
            }
        }

        @Override // p0.a.a.a.f
        public p0.a.a.a.t0.h<?> a() {
            k0 k0Var = this.h;
            j jVar = i[1];
            return (p0.a.a.a.t0.h) k0Var.a();
        }

        @Override // p0.a.b
        public String d() {
            StringBuilder s = o0.b.a.a.a.s("<get-");
            s.append(m().j);
            s.append('>');
            return s.toString();
        }

        @Override // p0.a.a.a.f
        public p0.a.a.a.u0.b.b f() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (g0) j0Var.a();
        }

        @Override // p0.a.a.a.b0.a
        public e0 l() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (g0) j0Var.a();
        }
    }

    public static abstract class c<R> extends a<R, t> implements Object<R> {
        public static final /* synthetic */ j[] i = {u.c(new p(u.a(c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;")), u.c(new p(u.a(c.class), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))};
        public final j0 g = o0.k.a.a.b2(new b(this));
        public final k0 h = o0.k.a.a.Z1(new a(this));

        public static final class a extends p0.z.c.j implements p0.z.b.a<p0.a.a.a.t0.h<?>> {
            public final /* synthetic */ c g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(c cVar) {
                super(0);
                this.g = cVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public p0.a.a.a.t0.h<?> invoke() {
                return o0.k.a.a.g(this.g, false);
            }
        }

        public static final class b extends p0.z.c.j implements p0.z.b.a<h0> {
            public final /* synthetic */ c g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(c cVar) {
                super(0);
                this.g = cVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public h0 invoke() {
                h0 L0 = this.g.m().f().L0();
                if (L0 != null) {
                    return L0;
                }
                f0 m = this.g.m().f();
                Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
                p0.a.a.a.u0.b.a1.h hVar = h.a.a;
                return o0.k.a.a.R(m, hVar, hVar);
            }
        }

        @Override // p0.a.a.a.f
        public p0.a.a.a.t0.h<?> a() {
            k0 k0Var = this.h;
            j jVar = i[1];
            return (p0.a.a.a.t0.h) k0Var.a();
        }

        @Override // p0.a.b
        public String d() {
            StringBuilder s = o0.b.a.a.a.s("<set-");
            s.append(m().j);
            s.append('>');
            return s.toString();
        }

        @Override // p0.a.a.a.f
        public p0.a.a.a.u0.b.b f() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (h0) j0Var.a();
        }

        @Override // p0.a.a.a.b0.a
        public e0 l() {
            j0 j0Var = this.g;
            j jVar = i[0];
            return (h0) j0Var.a();
        }
    }

    public static final class d extends p0.z.c.j implements p0.z.b.a<f0> {
        public final /* synthetic */ b0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(b0 b0Var) {
            super(0);
            this.g = b0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public f0 invoke() {
            Object obj;
            b0 b0Var = this.g;
            m mVar = b0Var.i;
            String str = b0Var.j;
            String str2 = b0Var.k;
            Objects.requireNonNull(mVar);
            p0.d0.c cVar = null;
            if (str == null) {
                i.f("name");
                throw null;
            } else if (str2 != null) {
                Matcher matcher = m.b.f.matcher(str2);
                i.b(matcher, "nativePattern.matcher(input)");
                if (matcher.matches()) {
                    cVar = new p0.d0.c(matcher, str2);
                }
                boolean z = true;
                if (cVar != null) {
                    String str3 = cVar.a().get(1);
                    f0 h = mVar.h(Integer.parseInt(str3));
                    if (h != null) {
                        return h;
                    }
                    StringBuilder w = o0.b.a.a.a.w("Local property #", str3, " not found in ");
                    w.append(mVar.c());
                    throw new h0(w.toString());
                }
                p0.a.a.a.u0.f.d n = p0.a.a.a.u0.f.d.n(str);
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
                        List list = (List) p0.v.f.y(values);
                        if (list.size() == 1) {
                            i.b(list, "mostVisibleProperties");
                            obj = p0.v.f.o(list);
                        } else {
                            p0.a.a.a.u0.f.d n2 = p0.a.a.a.u0.f.d.n(str);
                            i.b(n2, "Name.identifier(name)");
                            String x = p0.v.f.x(mVar.k(n2), "\n", null, null, 0, null, o.g, 30);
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
                        obj = p0.v.f.O(arrayList);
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

    public static final class e extends p0.z.c.j implements p0.z.b.a<Field> {
        public final /* synthetic */ b0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(b0 b0Var) {
            super(0);
            this.g = b0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
            if (((r4 == null || !r4.r().q(p0.a.a.a.u0.d.a.s.a)) ? r1.r().q(p0.a.a.a.u0.d.a.s.a) : true) != false) goto L_0x0083;
         */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0057  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0085  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00b4 A[SYNTHETIC, Splitter:B:38:0x00b4] */
        /* JADX WARNING: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
        @Override // p0.z.b.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.reflect.Field invoke() {
            /*
            // Method dump skipped, instructions count: 224
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.b0.e.invoke():java.lang.Object");
        }
    }

    public b0(m mVar, String str, String str2, f0 f0Var, Object obj) {
        this.i = mVar;
        this.j = str;
        this.k = str2;
        this.l = obj;
        k0<Field> Z1 = o0.k.a.a.Z1(new e(this));
        i.b(Z1, "ReflectProperties.lazy {…y -> null\n        }\n    }");
        this.g = Z1;
        j0<f0> a2 = o0.k.a.a.a2(f0Var, new d(this));
        i.b(a2, "ReflectProperties.lazySo…or(name, signature)\n    }");
        this.h = a2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b0(p0.a.a.a.m r8, p0.a.a.a.u0.b.f0 r9) {
        /*
            r7 = this;
            p0.a.a.a.u0.f.d r0 = r9.d()
            java.lang.String r3 = r0.j()
            java.lang.String r0 = "descriptor.name.asString()"
            p0.z.c.i.b(r3, r0)
            p0.a.a.a.p0 r0 = p0.a.a.a.p0.b
            p0.a.a.a.e r0 = p0.a.a.a.p0.c(r9)
            java.lang.String r4 = r0.a()
            p0.z.c.b$a r6 = p0.z.c.b.a.f
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.b0.<init>(p0.a.a.a.m, p0.a.a.a.u0.b.f0):void");
    }

    @Override // p0.a.a.a.f
    public p0.a.a.a.t0.h<?> a() {
        return n().a();
    }

    @Override // p0.a.a.a.f
    public m c() {
        return this.i;
    }

    @Override // p0.a.b
    public String d() {
        return this.j;
    }

    public boolean equals(Object obj) {
        p0.a.a.a.u0.f.b bVar = r0.a;
        b0 b0Var = null;
        b0 b0Var2 = (b0) (!(obj instanceof b0) ? null : obj);
        if (b0Var2 == null) {
            if (!(obj instanceof q)) {
                obj = null;
            }
            q qVar = (q) obj;
            p0.a.b a2 = qVar != null ? qVar.a() : null;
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

    @Override // p0.a.a.a.f
    public boolean k() {
        Object obj = this.l;
        int i2 = p0.z.c.b.h;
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
