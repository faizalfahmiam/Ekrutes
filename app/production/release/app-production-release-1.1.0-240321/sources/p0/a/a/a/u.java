package p0.a.a.a;

import java.util.Collection;
import java.util.List;
import p0.a.a.a.m;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.e.a0.b.f;
import p0.a.a.a.u0.e.a0.b.g;
import p0.a.a.a.u0.e.a0.b.h;
import p0.a.a.a.u0.e.l;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.e.t;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.k.b.v;
import p0.a.e;
import p0.a.j;
import p0.z.c.p;

public final class u extends m {
    public final k0<a> d;
    public final Class<?> e;

    public final class a extends m.a {
        public static final /* synthetic */ j[] i = {p0.z.c.u.c(new p(p0.z.c.u.a(a.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), p0.z.c.u.c(new p(p0.z.c.u.a(a.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), p0.z.c.u.c(new p(p0.z.c.u.a(a.class), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), p0.z.c.u.c(new p(p0.z.c.u.a(a.class), "metadata", "getMetadata()Lkotlin/Triple;")), p0.z.c.u.c(new p(p0.z.c.u.a(a.class), "members", "getMembers()Ljava/util/Collection;"))};
        public final j0 d = o0.k.a.a.b2(new C0132a(this));
        public final j0 e = o0.k.a.a.b2(new e(this));
        public final k0 f = o0.k.a.a.Z1(new d(this));
        public final k0 g = o0.k.a.a.Z1(new c(this));

        /* renamed from: p0.a.a.a.u$a$a  reason: collision with other inner class name */
        public static final class C0132a extends p0.z.c.j implements p0.z.b.a<p0.a.a.a.u0.b.d1.a.e> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0132a(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public p0.a.a.a.u0.b.d1.a.e invoke() {
                return p0.a.a.a.u0.b.d1.a.e.e(u.this.e);
            }
        }

        public static final class b extends p0.z.c.j implements p0.z.b.a<Collection<? extends f<?>>> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public Collection<? extends f<?>> invoke() {
                a aVar = this.g;
                u uVar = u.this;
                j0 j0Var = aVar.e;
                j jVar = a.i[1];
                return uVar.i((i) j0Var.a(), m.b.DECLARED);
            }
        }

        public static final class c extends p0.z.c.j implements p0.z.b.a<p0.p<? extends g, ? extends l, ? extends f>> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public c(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public p0.p<? extends g, ? extends l, ? extends f> invoke() {
                p0.a.a.a.u0.d.b.w.a aVar;
                p0.a.a.a.u0.b.d1.a.e a = a.a(this.g);
                if (a == null || (aVar = a.b) == null) {
                    return null;
                }
                String[] strArr = aVar.c;
                String[] strArr2 = aVar.e;
                if (strArr == null || strArr2 == null) {
                    return null;
                }
                p0.l<g, l> g2 = h.g(strArr, strArr2);
                return new p0.p(g2.f, g2.g, aVar.b);
            }
        }

        public static final class d extends p0.z.c.j implements p0.z.b.a<Class<?>> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public d(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public Class<?> invoke() {
                p0.a.a.a.u0.d.b.w.a aVar;
                p0.a.a.a.u0.b.d1.a.e a = a.a(this.g);
                String a2 = (a == null || (aVar = a.b) == null) ? null : aVar.a();
                if (a2 == null) {
                    return null;
                }
                if (a2.length() > 0) {
                    return u.this.e.getClassLoader().loadClass(p0.d0.g.v(a2, '/', '.', false, 4));
                }
                return null;
            }
        }

        public static final class e extends p0.z.c.j implements p0.z.b.a<i> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public e(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x009a */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
            /* JADX WARNING: Removed duplicated region for block: B:40:0x010b  */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // p0.z.b.a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public p0.a.a.a.u0.j.w.i invoke() {
                /*
                // Method dump skipped, instructions count: 285
                */
                throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u.a.e.invoke():java.lang.Object");
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            super();
            o0.k.a.a.b2(new b(this));
        }

        public static final p0.a.a.a.u0.b.d1.a.e a(a aVar) {
            j0 j0Var = aVar.d;
            j jVar = i[0];
            return (p0.a.a.a.u0.b.d1.a.e) j0Var.a();
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<a> {
        public final /* synthetic */ u g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(u uVar) {
            super(0);
            this.g = uVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public a invoke() {
            return new a();
        }
    }

    public static final /* synthetic */ class c extends p0.z.c.h implements p0.z.b.p<v, n, f0> {
        public static final c j = new c();

        public c() {
            super(2);
        }

        @Override // p0.z.c.b, p0.a.b
        public final String d() {
            return "loadProperty";
        }

        @Override // p0.z.c.b
        public final e f() {
            return p0.z.c.u.a(v.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // p0.z.b.p
        public f0 h(v vVar, n nVar) {
            v vVar2 = vVar;
            n nVar2 = nVar;
            if (vVar2 == null) {
                p0.z.c.i.f("p1");
                throw null;
            } else if (nVar2 != null) {
                return vVar2.j(nVar2);
            } else {
                p0.z.c.i.f("p2");
                throw null;
            }
        }

        @Override // p0.z.c.b
        public final String j() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }
    }

    public u(Class<?> cls, String str) {
        if (cls != null) {
            this.e = cls;
            k0<a> Z1 = o0.k.a.a.Z1(new b(this));
            p0.z.c.i.b(Z1, "ReflectProperties.lazy { Data() }");
            this.d = Z1;
            return;
        }
        p0.z.c.i.f("jClass");
        throw null;
    }

    @Override // p0.z.c.c
    public Class<?> c() {
        return this.e;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && p0.z.c.i.a(this.e, ((u) obj).e);
    }

    @Override // p0.a.a.a.m
    public Collection<p0.a.a.a.u0.b.j> f() {
        return p0.v.l.f;
    }

    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: java.util.Collection<? extends p0.a.a.a.u0.b.l0>, java.util.Collection<p0.a.a.a.u0.b.s> */
    @Override // p0.a.a.a.m
    public Collection<s> g(d dVar) {
        return r().a(dVar, p0.a.a.a.u0.c.a.d.h);
    }

    @Override // p0.a.a.a.m
    public f0 h(int i) {
        k0 k0Var = this.d.a().g;
        j jVar = a.i[3];
        p0.p pVar = (p0.p) k0Var.a();
        if (pVar != null) {
            A a2 = pVar.f;
            B b2 = pVar.g;
            C c2 = pVar.h;
            h.f<l, List<n>> fVar = p0.a.a.a.u0.e.a0.a.m;
            p0.z.c.i.b(fVar, "JvmProtoBuf.packageLocalVariable");
            n nVar = (n) o0.k.a.a.F0(b2, fVar, i);
            if (nVar != null) {
                Class<?> cls = this.e;
                t tVar = b2.l;
                p0.z.c.i.b(tVar, "packageProto.typeTable");
                return (f0) r0.c(cls, nVar, a2, new p0.a.a.a.u0.e.z.e(tVar), c2, c.j);
            }
        }
        return null;
    }

    public int hashCode() {
        return this.e.hashCode();
    }

    @Override // p0.a.a.a.m
    public Class<?> j() {
        k0 k0Var = this.d.a().f;
        j jVar = a.i[2];
        Class<?> cls = (Class) k0Var.a();
        return cls != null ? cls : this.e;
    }

    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: java.util.Collection<? extends p0.a.a.a.u0.b.f0>, java.util.Collection<p0.a.a.a.u0.b.f0> */
    @Override // p0.a.a.a.m
    public Collection<f0> k(d dVar) {
        return r().d(dVar, p0.a.a.a.u0.c.a.d.h);
    }

    public final i r() {
        j0 j0Var = this.d.a().e;
        j jVar = a.i[1];
        return (i) j0Var.a();
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("file class ");
        s.append(p0.a.a.a.u0.b.d1.b.b.b(this.e).b());
        return s.toString();
    }
}
