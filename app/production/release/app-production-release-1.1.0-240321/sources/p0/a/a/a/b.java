package p0.a.a.a;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.t0.i;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.m.d0;
import p0.a.f;
import p0.z.b.c;
import p0.z.b.d;
import p0.z.b.e;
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
import p0.z.c.b;
import p0.z.c.g;

public final class b extends f<Object> implements g<Object>, f<Object>, Object, l, p0.z.b.b, c, d, e, p0.z.b.f, p0.z.b.g, h, i, j, k, p, m, n, o, q, r, s, t, u, v, w, p0.a.b {
    public static final /* synthetic */ p0.a.j[] l = {p0.z.c.u.c(new p0.z.c.p(p0.z.c.u.a(b.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;")), p0.z.c.u.c(new p0.z.c.p(p0.z.c.u.a(b.class), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")), p0.z.c.u.c(new p0.z.c.p(p0.z.c.u.a(b.class), "defaultCaller", "getDefaultCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))};
    public final j0 g;
    public final k0 h;
    public final m i;
    public final String j;
    public final Object k;

    /* compiled from: kotlin-style lambda group */
    public static final class a extends p0.z.c.j implements p0.z.b.a<p0.a.a.a.t0.h<? extends Member>> {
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
        @Override // p0.z.b.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final p0.a.a.a.t0.h<? extends java.lang.reflect.Member> invoke() {
            /*
            // Method dump skipped, instructions count: 914
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.b.a.invoke():java.lang.Object");
        }
    }

    /* renamed from: p0.a.a.a.b$b  reason: collision with other inner class name */
    public static final class C0125b extends p0.z.c.j implements p0.z.b.a<p0.a.a.a.u0.b.s> {
        public final /* synthetic */ b g;
        public final /* synthetic */ String h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0125b(b bVar, String str) {
            super(0);
            this.g = bVar;
            this.h = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public p0.a.a.a.u0.b.s invoke() {
            Collection<p0.a.a.a.u0.b.s> collection;
            b bVar = this.g;
            m mVar = bVar.i;
            String str = this.h;
            String str2 = bVar.j;
            Objects.requireNonNull(mVar);
            if (str == null) {
                p0.z.c.i.f("name");
                throw null;
            } else if (str2 != null) {
                if (p0.z.c.i.a(str, "<init>")) {
                    collection = p0.v.f.V(mVar.f());
                } else {
                    p0.a.a.a.u0.f.d n = p0.a.a.a.u0.f.d.n(str);
                    p0.z.c.i.b(n, "Name.identifier(name)");
                    collection = mVar.g(n);
                }
                ArrayList arrayList = new ArrayList();
                for (T t : collection) {
                    p0 p0Var = p0.b;
                    if (p0.z.c.i.a(p0.d(t).a(), str2)) {
                        arrayList.add(t);
                    }
                }
                boolean z = true;
                if (arrayList.size() == 1) {
                    return (p0.a.a.a.u0.b.s) p0.v.f.O(arrayList);
                }
                String x = p0.v.f.x(collection, "\n", null, null, 0, null, n.g, 30);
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
                p0.z.c.i.f("signature");
                throw null;
            }
        }
    }

    public b(m mVar, String str, String str2, p0.a.a.a.u0.b.s sVar, Object obj) {
        this.i = mVar;
        this.j = str2;
        this.k = obj;
        this.g = o0.k.a.a.a2(sVar, new C0125b(this, str));
        this.h = new k0(new a(0, this));
        new k0(new a(1, this));
    }

    public static final p0.a.a.a.t0.i l(b bVar, Constructor constructor, p0.a.a.a.u0.b.s sVar) {
        Objects.requireNonNull(bVar);
        if (sVar != null) {
            if (!(sVar instanceof p0.a.a.a.u0.b.d)) {
                sVar = null;
            }
            p0.a.a.a.u0.b.d dVar = (p0.a.a.a.u0.b.d) sVar;
            boolean z = false;
            if (dVar != null && !y0.e(dVar.h())) {
                p0.a.a.a.u0.b.e R = dVar.R();
                p0.z.c.i.b(R, "constructorDescriptor.constructedClass");
                if (!R.u() && !p0.a.a.a.u0.j.g.v(dVar.R())) {
                    List<w0> j2 = dVar.j();
                    p0.z.c.i.b(j2, "constructorDescriptor.valueParameters");
                    if (!j2.isEmpty()) {
                        Iterator<T> it = j2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            T next = it.next();
                            p0.z.c.i.b(next, "it");
                            d0 b = next.b();
                            p0.z.c.i.b(b, "it.type");
                            if (o0.k.a.a.y2(b)) {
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
        p0.z.c.i.f("descriptor");
        throw null;
    }

    public static final i.g m(b bVar, Method method) {
        return bVar.k() ? new i.g.c(method, bVar.n()) : new i.g.f(method);
    }

    @Override // p0.a.a.a.f
    public p0.a.a.a.t0.h<?> a() {
        k0 k0Var = this.h;
        p0.a.j jVar = l[1];
        return (p0.a.a.a.t0.h) k0Var.a();
    }

    @Override // p0.z.c.g
    public int b() {
        return o0.k.a.a.u0(a());
    }

    @Override // p0.a.a.a.f
    public m c() {
        return this.i;
    }

    @Override // p0.a.b
    public String d() {
        String j2 = f().d().j();
        p0.z.c.i.b(j2, "descriptor.name.asString()");
        return j2;
    }

    public boolean equals(Object obj) {
        b a2 = r0.a(obj);
        if (a2 == null || !p0.z.c.i.a(this.i, a2.i) || !p0.z.c.i.a(d(), a2.d()) || !p0.z.c.i.a(this.j, a2.j) || !p0.z.c.i.a(this.k, a2.k)) {
            return false;
        }
        return true;
    }

    @Override // p0.z.b.q
    public Object g(Object obj, Object obj2, Object obj3) {
        return e(obj, obj2, obj3);
    }

    @Override // p0.z.b.p
    public Object h(Object obj, Object obj2) {
        return e(obj, obj2);
    }

    public int hashCode() {
        int hashCode = d().hashCode();
        return this.j.hashCode() + ((hashCode + (this.i.hashCode() * 31)) * 31);
    }

    @Override // p0.z.b.l
    public Object i(Object obj) {
        return e(obj);
    }

    public Object invoke() {
        return e(new Object[0]);
    }

    @Override // p0.a.a.a.f
    public boolean k() {
        Object obj = this.k;
        int i2 = p0.z.c.b.h;
        return !p0.z.c.i.a(obj, b.a.f);
    }

    public final Object n() {
        return o0.k.a.a.z(this.k, f());
    }

    /* renamed from: o */
    public p0.a.a.a.u0.b.s f() {
        j0 j0Var = this.g;
        p0.a.j jVar = l[0];
        return (p0.a.a.a.u0.b.s) j0Var.a();
    }

    public String toString() {
        n0 n0Var = n0.b;
        return n0.c(f());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(p0.a.a.a.m r8, p0.a.a.a.u0.b.s r9) {
        /*
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L_0x002b
            if (r9 == 0) goto L_0x0025
            p0.a.a.a.u0.f.d r0 = r9.d()
            java.lang.String r3 = r0.j()
            java.lang.String r0 = "descriptor.name.asString()"
            p0.z.c.i.b(r3, r0)
            p0.a.a.a.p0 r0 = p0.a.a.a.p0.b
            p0.a.a.a.d r0 = p0.a.a.a.p0.d(r9)
            java.lang.String r4 = r0.a()
            p0.z.c.b$a r6 = p0.z.c.b.a.f
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        L_0x0025:
            java.lang.String r8 = "descriptor"
            p0.z.c.i.f(r8)
            throw r0
        L_0x002b:
            java.lang.String r8 = "container"
            p0.z.c.i.f(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.b.<init>(p0.a.a.a.m, p0.a.a.a.u0.b.s):void");
    }
}
