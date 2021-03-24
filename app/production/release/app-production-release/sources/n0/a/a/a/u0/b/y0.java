package n0.a.a.a.u0.b;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import n0.a.a.a.u0.b.c1.l0;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.n.h;

public class y0 {
    public static final z0 a;
    public static final z0 b;
    public static final z0 c;
    public static final z0 d;
    public static final z0 e;
    public static final z0 f;
    public static final z0 g = new j("inherited", false);
    public static final z0 h = new k("invisible_fake", false);
    public static final z0 i = new l("unknown", false);
    public static final Map<z0, Integer> j;
    public static final z0 k;
    public static final n0.a.a.a.u0.j.w.o.d l = new a();
    public static final n0.a.a.a.u0.j.w.o.d m = new b();
    @Deprecated
    public static final n0.a.a.a.u0.j.w.o.d n = new c();
    public static final n0.a.a.a.u0.n.h o;

    public static class a implements n0.a.a.a.u0.j.w.o.d {
        @Override // n0.a.a.a.u0.j.w.o.d
        public d0 b() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class b implements n0.a.a.a.u0.j.w.o.d {
        @Override // n0.a.a.a.u0.j.w.o.d
        public d0 b() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class c implements n0.a.a.a.u0.j.w.o.d {
        @Override // n0.a.a.a.u0.j.w.o.d
        public d0 b() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class d extends z0 {
        public d(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i == 1) {
                objArr[0] = "what";
            } else if (i != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$1";
            if (i == 1 || i == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x0051 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x0065 */
        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: n0.a.a.a.u0.b.o */
        /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: n0.a.a.a.u0.b.k */
        /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: n0.a.a.a.u0.b.k */
        /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: n0.a.a.a.u0.b.k */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            if (oVar == 0) {
                e(1);
                throw null;
            } else if (kVar != null) {
                if (n0.a.a.a.u0.j.g.y(oVar)) {
                    if (kVar != null) {
                        if (n0.a.a.a.u0.j.g.f(kVar) != n0.a) {
                            return y0.d(oVar, kVar);
                        }
                    } else {
                        e(0);
                        throw null;
                    }
                }
                if (oVar instanceof j) {
                    i c = ((j) oVar).c();
                    if (n0.a.a.a.u0.j.g.v(c) && n0.a.a.a.u0.j.g.y(c) && (kVar instanceof j) && n0.a.a.a.u0.j.g.y(kVar.c()) && y0.d(oVar, kVar)) {
                        return true;
                    }
                }
                while (oVar != 0) {
                    oVar = oVar.c();
                    if (oVar instanceof e) {
                        if (!n0.a.a.a.u0.j.g.p(oVar)) {
                            break;
                        }
                    }
                    if (oVar instanceof y) {
                        break;
                    }
                }
                if (oVar == 0) {
                    return false;
                }
                while (kVar != null) {
                    if (oVar == kVar) {
                        return true;
                    }
                    if (!(kVar instanceof y)) {
                        kVar = kVar.c();
                    } else if (!(oVar instanceof y) || !((y) oVar).f().equals(((y) kVar).f()) || !n0.a.a.a.u0.j.g.d(kVar).equals(n0.a.a.a.u0.j.g.d(oVar))) {
                        return false;
                    } else {
                        return true;
                    }
                }
                return false;
            } else {
                e(2);
                throw null;
            }
        }
    }

    public static class e extends z0 {
        public e(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.b.z0
        public String b() {
            return "private/*private to this*/";
        }

        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            k j;
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                if (y0.a.c(dVar, oVar, kVar)) {
                    if (dVar == y0.m) {
                        return true;
                    }
                    if (!(dVar == y0.l || (j = n0.a.a.a.u0.j.g.j(oVar, e.class)) == null || !(dVar instanceof n0.a.a.a.u0.j.w.o.f))) {
                        return ((n0.a.a.a.u0.j.w.o.f) dVar).k().a().equals(j.a());
                    }
                }
                return false;
            } else {
                e(1);
                throw null;
            }
        }
    }

    public static class f extends z0 {
        public f(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i == 1) {
                objArr[0] = "from";
            } else if (i == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$3";
            if (i == 2 || i == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX WARNING: Code restructure failed: missing block: B:39:0x0079, code lost:
            if (m0.k.a.a.w1(r0) == false) goto L_0x007c;
         */
        @Override // n0.a.a.a.u0.b.z0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean c(n0.a.a.a.u0.j.w.o.d r7, n0.a.a.a.u0.b.o r8, n0.a.a.a.u0.b.k r9) {
            /*
            // Method dump skipped, instructions count: 149
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.b.y0.f.c(n0.a.a.a.u0.j.w.o.d, n0.a.a.a.u0.b.o, n0.a.a.a.u0.b.k):boolean");
        }
    }

    public static class g extends z0 {
        public g(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                if (!n0.a.a.a.u0.j.g.d(kVar).G(n0.a.a.a.u0.j.g.d(oVar))) {
                    return false;
                }
                return y0.o.a(oVar, kVar);
            } else {
                e(1);
                throw null;
            }
        }
    }

    public static class h extends z0 {
        public h(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                return true;
            } else {
                e(1);
                throw null;
            }
        }
    }

    public static class i extends z0 {
        public i(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar == null) {
                e(1);
                throw null;
            } else {
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            }
        }
    }

    public static class j extends z0 {
        public j(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar == null) {
                e(1);
                throw null;
            } else {
                throw new IllegalStateException("Visibility is unknown yet");
            }
        }
    }

    public static class k extends z0 {
        public k(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                return false;
            } else {
                e(1);
                throw null;
            }
        }
    }

    public static class l extends z0 {
        public l(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/Visibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.b.z0
        public boolean c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                return false;
            } else {
                e(1);
                throw null;
            }
        }
    }

    static {
        d dVar = new d("private", false);
        a = dVar;
        e eVar = new e("private_to_this", false);
        b = eVar;
        f fVar = new f("protected", true);
        c = fVar;
        g gVar = new g("internal", false);
        d = gVar;
        h hVar = new h("public", true);
        e = hVar;
        i iVar = new i("local", false);
        f = iVar;
        Collections.unmodifiableSet(n0.v.f.M(dVar, eVar, gVar, iVar));
        HashMap a0 = n0.a.a.a.u0.m.o1.c.a0(4);
        a0.put(eVar, 0);
        a0.put(dVar, 0);
        a0.put(gVar, 1);
        a0.put(fVar, 1);
        a0.put(hVar, 2);
        j = Collections.unmodifiableMap(a0);
        k = hVar;
        Iterator it = ServiceLoader.load(n0.a.a.a.u0.n.h.class, n0.a.a.a.u0.n.h.class.getClassLoader()).iterator();
        o = it.hasNext() ? (n0.a.a.a.u0.n.h) it.next() : h.a.a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void a(int r4) {
        /*
        // Method dump skipped, instructions count: 148
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.b.y0.a(int):void");
    }

    public static Integer b(z0 z0Var, z0 z0Var2) {
        if (z0Var == null) {
            a(12);
            throw null;
        } else if (z0Var2 != null) {
            Integer a2 = z0Var.a(z0Var2);
            if (a2 != null) {
                return a2;
            }
            Integer a3 = z0Var2.a(z0Var);
            if (a3 != null) {
                return Integer.valueOf(-a3.intValue());
            }
            return null;
        } else {
            a(13);
            throw null;
        }
    }

    public static o c(n0.a.a.a.u0.j.w.o.d dVar, o oVar, k kVar) {
        o c2;
        if (oVar == null) {
            a(8);
            throw null;
        } else if (kVar != null) {
            k a2 = oVar.a();
            while (true) {
                o oVar2 = (o) a2;
                if (oVar2 != null && oVar2.h() != f) {
                    if (!oVar2.h().c(dVar, oVar2, kVar)) {
                        return oVar2;
                    }
                    a2 = n0.a.a.a.u0.j.g.j(oVar2, o.class);
                }
            }
            if (!(oVar instanceof l0) || (c2 = c(dVar, ((l0) oVar).X(), kVar)) == null) {
                return null;
            }
            return c2;
        } else {
            a(9);
            throw null;
        }
    }

    public static boolean d(k kVar, k kVar2) {
        if (kVar != null) {
            n0 f2 = n0.a.a.a.u0.j.g.f(kVar2);
            if (f2 != n0.a) {
                return f2.equals(n0.a.a.a.u0.j.g.f(kVar));
            }
            return false;
        }
        a(6);
        throw null;
    }

    public static boolean e(z0 z0Var) {
        if (z0Var != null) {
            return z0Var == a || z0Var == b;
        }
        a(14);
        throw null;
    }

    public static boolean f(o oVar, k kVar) {
        if (kVar != null) {
            return c(m, oVar, kVar) == null;
        }
        a(3);
        throw null;
    }
}
