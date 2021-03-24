package p0.a.a.a.u0.n;

import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.a.i;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;
import p0.z.c.f;
import p0.z.c.j;

public abstract class l implements b {
    public final String a;
    public final String b;
    public final p0.z.b.l<g, d0> c;

    public static final class a extends l {
        public static final a d = new a();

        /* renamed from: p0.a.a.a.u0.n.l$a$a  reason: collision with other inner class name */
        public static final class C0203a extends j implements p0.z.b.l<g, k0> {
            public static final C0203a g = new C0203a();

            public C0203a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public k0 i(g gVar) {
                g gVar2 = gVar;
                if (gVar2 != null) {
                    k0 u = gVar2.u(i.BOOLEAN);
                    if (u != null) {
                        p0.z.c.i.b(u, "booleanType");
                        return u;
                    }
                    g.a(62);
                    throw null;
                }
                p0.z.c.i.f("$receiver");
                throw null;
            }
        }

        public a() {
            super("Boolean", C0203a.g, null);
        }
    }

    public static final class b extends l {
        public static final b d = new b();

        public static final class a extends j implements p0.z.b.l<g, k0> {
            public static final a g = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public k0 i(g gVar) {
                g gVar2 = gVar;
                if (gVar2 != null) {
                    k0 n = gVar2.n();
                    p0.z.c.i.b(n, "intType");
                    return n;
                }
                p0.z.c.i.f("$receiver");
                throw null;
            }
        }

        public b() {
            super("Int", a.g, null);
        }
    }

    public static final class c extends l {
        public static final c d = new c();

        public static final class a extends j implements p0.z.b.l<g, k0> {
            public static final a g = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public k0 i(g gVar) {
                g gVar2 = gVar;
                if (gVar2 != null) {
                    k0 y = gVar2.y();
                    p0.z.c.i.b(y, "unitType");
                    return y;
                }
                p0.z.c.i.f("$receiver");
                throw null;
            }
        }

        public c() {
            super("Unit", a.g, null);
        }
    }

    public l(String str, p0.z.b.l lVar, f fVar) {
        this.b = str;
        this.c = lVar;
        this.a = o0.b.a.a.a.h("must return ", str);
    }

    @Override // p0.a.a.a.u0.n.b
    public String a(s sVar) {
        if (!b(sVar)) {
            return this.a;
        }
        return null;
    }

    @Override // p0.a.a.a.u0.n.b
    public boolean b(s sVar) {
        return p0.z.c.i.a(sVar.i(), this.c.i(p0.a.a.a.u0.j.u.b.f(sVar)));
    }
}
