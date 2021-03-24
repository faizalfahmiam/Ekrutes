package p0.a.a.a.u0.m.l1;

import p0.a.a.a.u0.m.g;
import p0.a.a.a.u0.m.i1;
import p0.z.c.f;
import p0.z.c.i;

public final class s {
    public static final s a = new s();

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    public static final class a extends Enum<a> {
        public static final a f;
        public static final a g;
        public static final a h;
        public static final a i;
        public static final /* synthetic */ a[] j;

        /* renamed from: p0.a.a.a.u0.m.l1.s$a$a  reason: collision with other inner class name */
        public static final class C0200a extends a {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public C0200a(String str, int i) {
                super(str, i, null);
            }

            @Override // p0.a.a.a.u0.m.l1.s.a
            public a f(i1 i1Var) {
                if (i1Var != null) {
                    return j(i1Var);
                }
                i.f("nextType");
                throw null;
            }
        }

        public static final class b extends a {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b(String str, int i) {
                super(str, i, null);
            }

            @Override // p0.a.a.a.u0.m.l1.s.a
            public a f(i1 i1Var) {
                if (i1Var != null) {
                    return this;
                }
                i.f("nextType");
                throw null;
            }
        }

        public static final class c extends a {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public c(String str, int i) {
                super(str, i, null);
            }

            @Override // p0.a.a.a.u0.m.l1.s.a
            public a f(i1 i1Var) {
                if (i1Var != null) {
                    return j(i1Var);
                }
                i.f("nextType");
                throw null;
            }
        }

        public static final class d extends a {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public d(String str, int i) {
                super(str, i, null);
            }

            @Override // p0.a.a.a.u0.m.l1.s.a
            public a f(i1 i1Var) {
                if (i1Var != null) {
                    a j = j(i1Var);
                    return j == a.g ? this : j;
                }
                i.f("nextType");
                throw null;
            }
        }

        static {
            c cVar = new c("START", 0);
            f = cVar;
            C0200a aVar = new C0200a("ACCEPT_NULL", 1);
            g = aVar;
            d dVar = new d("UNKNOWN", 2);
            h = dVar;
            b bVar = new b("NOT_NULL", 3);
            i = bVar;
            j = new a[]{cVar, aVar, dVar, bVar};
        }

        public a(String str, int i2, f fVar) {
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) j.clone();
        }

        public abstract a f(i1 i1Var);

        public final a j(i1 i1Var) {
            if (i1Var.X0()) {
                return g;
            }
            return p0.a.a.a.u0.m.c.a(new b(false, true, false, null, 12), o0.k.a.a.f2(i1Var), g.a.b.a) ? i : h;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0050 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Collection<p0.a.a.a.u0.m.k0> a(java.util.Collection<? extends p0.a.a.a.u0.m.k0> r8, p0.z.b.p<? super p0.a.a.a.u0.m.k0, ? super p0.a.a.a.u0.m.k0, java.lang.Boolean> r9) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r8)
            java.util.Iterator r8 = r0.iterator()
            java.lang.String r1 = "filteredTypes.iterator()"
            p0.z.c.i.b(r8, r1)
        L_0x000e:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x0057
            java.lang.Object r1 = r8.next()
            p0.a.a.a.u0.m.k0 r1 = (p0.a.a.a.u0.m.k0) r1
            boolean r2 = r0.isEmpty()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0023
            goto L_0x0051
        L_0x0023:
            java.util.Iterator r2 = r0.iterator()
        L_0x0027:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0051
            java.lang.Object r5 = r2.next()
            p0.a.a.a.u0.m.k0 r5 = (p0.a.a.a.u0.m.k0) r5
            if (r5 == r1) goto L_0x004d
            java.lang.String r6 = "lower"
            p0.z.c.i.b(r5, r6)
            java.lang.String r6 = "upper"
            p0.z.c.i.b(r1, r6)
            java.lang.Object r5 = r9.h(r5, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x004d
            r5 = 1
            goto L_0x004e
        L_0x004d:
            r5 = 0
        L_0x004e:
            if (r5 == 0) goto L_0x0027
            r3 = 1
        L_0x0051:
            if (r3 == 0) goto L_0x000e
            r8.remove()
            goto L_0x000e
        L_0x0057:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.m.l1.s.a(java.util.Collection, p0.z.b.p):java.util.Collection");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:89:0x00eb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:96:0x00eb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [p0.a.a.a.u0.m.l1.s] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [p0.a.a.a.u0.m.d0, java.lang.Object, p0.a.a.a.u0.m.k0] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v19, types: [p0.a.a.a.u0.m.k0] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.m.k0 b(java.util.List<? extends p0.a.a.a.u0.m.k0> r11) {
        /*
        // Method dump skipped, instructions count: 414
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.m.l1.s.b(java.util.List):p0.a.a.a.u0.m.k0");
    }
}
