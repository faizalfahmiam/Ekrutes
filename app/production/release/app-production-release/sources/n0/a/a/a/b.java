package n0.a.a.a;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.t0.i;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.m.d0;
import n0.a.f;
import n0.z.b.c;
import n0.z.b.d;
import n0.z.b.e;
import n0.z.b.h;
import n0.z.b.i;
import n0.z.b.j;
import n0.z.b.k;
import n0.z.b.l;
import n0.z.b.m;
import n0.z.b.n;
import n0.z.b.o;
import n0.z.b.p;
import n0.z.b.q;
import n0.z.b.r;
import n0.z.b.s;
import n0.z.b.t;
import n0.z.b.u;
import n0.z.b.v;
import n0.z.b.w;
import n0.z.c.b;
import n0.z.c.g;

public final class b extends f<Object> implements g<Object>, f<Object>, Object, l, n0.z.b.b, c, d, e, n0.z.b.f, n0.z.b.g, h, i, j, k, p, m, n, o, q, r, s, t, u, v, w, n0.a.b {
    public static final /* synthetic */ n0.a.j[] l = {n0.z.c.u.c(new n0.z.c.p(n0.z.c.u.a(b.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;")), n0.z.c.u.c(new n0.z.c.p(n0.z.c.u.a(b.class), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")), n0.z.c.u.c(new n0.z.c.p(n0.z.c.u.a(b.class), "defaultCaller", "getDefaultCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))};
    public final j0 g;
    public final k0 h;
    public final m i;
    public final String j;
    public final Object k;

    /* compiled from: kotlin-style lambda group */
    public static final class a extends n0.z.c.j implements n0.z.b.a<n0.a.a.a.t0.h<? extends Member>> {
        public final /* synthetic */ int g;
        public final /* synthetic */ Object h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(int i, Object obj) {
            super(0);
            this.g = i;
            this.h = obj;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0174  */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x0183  */
        /* JADX WARNING: Removed duplicated region for block: B:74:0x01e0  */
        @Override // n0.z.b.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final n0.a.a.a.t0.h<? extends java.lang.reflect.Member> invoke() {
            /*
            // Method dump skipped, instructions count: 914
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.b.a.invoke():java.lang.Object");
        }
    }

    /* renamed from: n0.a.a.a.b$b  reason: collision with other inner class name */
    public static final class C0111b extends n0.z.c.j implements n0.z.b.a<n0.a.a.a.u0.b.s> {
        public final /* synthetic */ b g;
        public final /* synthetic */ String h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0111b(b bVar, String str) {
            super(0);
            this.g = bVar;
            this.h = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public n0.a.a.a.u0.b.s invoke() {
            Collection<n0.a.a.a.u0.b.s> collection;
            b bVar = this.g;
            m mVar = bVar.i;
            String str = this.h;
            String str2 = bVar.j;
            Objects.requireNonNull(mVar);
            if (str == null) {
                n0.z.c.i.f("name");
                throw null;
            } else if (str2 != null) {
                if (n0.z.c.i.a(str, "<init>")) {
                    collection = n0.v.f.V(mVar.f());
                } else {
                    n0.a.a.a.u0.f.d n = n0.a.a.a.u0.f.d.n(str);
                    n0.z.c.i.b(n, "Name.identifier(name)");
                    collection = mVar.g(n);
                }
                ArrayList arrayList = new ArrayList();
                for (T t : collection) {
                    p0 p0Var = p0.b;
                    if (n0.z.c.i.a(p0.d(t).a(), str2)) {
                        arrayList.add(t);
                    }
                }
                boolean z = true;
                if (arrayList.size() == 1) {
                    return (n0.a.a.a.u0.b.s) n0.v.f.O(arrayList);
                }
                String x = n0.v.f.x(collection, "\n", null, null, 0, null, n.g, 30);
                StringBuilder sb = new StringBuilder();
                sb.append("Function '");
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
            } else {
                n0.z.c.i.f("signature");
                throw null;
            }
        }
    }

    public b(m mVar, String str, String str2, n0.a.a.a.u0.b.s sVar, Object obj) {
        this.i = mVar;
        this.j = str2;
        this.k = obj;
        this.g = m0.k.a.a.a2(sVar, new C0111b(this, str));
        this.h = new k0(new a(0, this));
        new k0(new a(1, this));
    }

    public static final n0.a.a.a.t0.i l(b bVar, Constructor constructor, n0.a.a.a.u0.b.s sVar) {
        Objects.requireNonNull(bVar);
        if (sVar != null) {
            if (!(sVar instanceof n0.a.a.a.u0.b.d)) {
                sVar = null;
            }
            n0.a.a.a.u0.b.d dVar = (n0.a.a.a.u0.b.d) sVar;
            boolean z = false;
            if (dVar != null && !y0.e(dVar.h())) {
                n0.a.a.a.u0.b.e R = dVar.R();
                n0.z.c.i.b(R, "constructorDescriptor.constructedClass");
                if (!R.u() && !n0.a.a.a.u0.j.g.v(dVar.R())) {
                    List<w0> j2 = dVar.j();
                    n0.z.c.i.b(j2, "constructorDescriptor.valueParameters");
                    if (!j2.isEmpty()) {
                        Iterator<T> it = j2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            T next = it.next();
                            n0.z.c.i.b(next, "it");
                            d0 b = next.b();
                            n0.z.c.i.b(b, "it.type");
                            if (m0.k.a.a.y2(b)) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
            }
            boolean k2 = bVar.k();
            return z ? k2 ? new i.a(constructor, bVar.n()) : new i.b(constructor) : k2 ? new i.c(constructor, bVar.n()) : new i.d(constructor);
        }
        n0.z.c.i.f("descriptor");
        throw null;
    }

    public static final i.g m(b bVar, Method method) {
        return bVar.k() ? new i.g.c(method, bVar.n()) : new i.g.f(method);
    }

    @Override // n0.a.a.a.f
    public n0.a.a.a.t0.h<?> a() {
        k0 k0Var = this.h;
        n0.a.j jVar = l[1];
        return (n0.a.a.a.t0.h) k0Var.a();
    }

    @Override // n0.z.c.g
    public int b() {
        return m0.k.a.a.u0(a());
    }

    @Override // n0.a.a.a.f
    public m c() {
        return this.i;
    }

    @Override // n0.a.b
    public String d() {
        String j2 = f().d().j();
        n0.z.c.i.b(j2, "descriptor.name.asString()");
        return j2;
    }

    public boolean equals(Object obj) {
        b a2 = r0.a(obj);
        if (a2 == null || !n0.z.c.i.a(this.i, a2.i) || !n0.z.c.i.a(d(), a2.d()) || !n0.z.c.i.a(this.j, a2.j) || !n0.z.c.i.a(this.k, a2.k)) {
            return false;
        }
        return true;
    }

    @Override // n0.z.b.q
    public Object g(Object obj, Object obj2, Object obj3) {
        return e(obj, obj2, obj3);
    }

    @Override // n0.z.b.p
    public Object h(Object obj, Object obj2) {
        return e(obj, obj2);
    }

    public int hashCode() {
        int hashCode = d().hashCode();
        return this.j.hashCode() + ((hashCode + (this.i.hashCode() * 31)) * 31);
    }

    @Override // n0.z.b.l
    public Object i(Object obj) {
        return e(obj);
    }

    public Object invoke() {
        return e(new Object[0]);
    }

    @Override // n0.a.a.a.f
    public boolean k() {
        Object obj = this.k;
        int i2 = n0.z.c.b.h;
        return !n0.z.c.i.a(obj, b.a.f);
    }

    public final Object n() {
        return m0.k.a.a.z(this.k, f());
    }

    /* renamed from: o */
    public n0.a.a.a.u0.b.s f() {
        j0 j0Var = this.g;
        n0.a.j jVar = l[0];
        return (n0.a.a.a.u0.b.s) j0Var.a();
    }

    public String toString() {
        n0 n0Var = n0.b;
        return n0.c(f());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(n0.a.a.a.m r8, n0.a.a.a.u0.b.s r9) {
        /*
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L_0x002b
            if (r9 == 0) goto L_0x0025
            n0.a.a.a.u0.f.d r0 = r9.d()
            java.lang.String r3 = r0.j()
            java.lang.String r0 = "descriptor.name.asString()"
            n0.z.c.i.b(r3, r0)
            n0.a.a.a.p0 r0 = n0.a.a.a.p0.b
            n0.a.a.a.d r0 = n0.a.a.a.p0.d(r9)
            java.lang.String r4 = r0.a()
            n0.z.c.b$a r6 = n0.z.c.b.a.f
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        L_0x0025:
            java.lang.String r8 = "descriptor"
            n0.z.c.i.f(r8)
            throw r0
        L_0x002b:
            java.lang.String r8 = "container"
            n0.z.c.i.f(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.b.<init>(n0.a.a.a.m, n0.a.a.a.u0.b.s):void");
    }
}
