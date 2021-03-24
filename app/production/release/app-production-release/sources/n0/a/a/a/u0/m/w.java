package n0.a.a.a.u0.m;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.b0;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.m;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.j.w.i;
import n0.v.l;

public class w {
    public static final n0.a.a.a.u0.b.w a = new a();
    public static final c b;
    public static final k0 c = d("<LOOP IN SUPERTYPES>");
    public static final d0 d;
    public static final f0 e;
    public static final Set<f0> f;

    public static class a implements n0.a.a.a.u0.b.w {
        public static /* synthetic */ void Z(int i) {
            String str = (i == 1 || i == 4 || i == 5 || i == 6 || i == 8 || i == 9 || i == 12 || i == 13) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 1 || i == 4 || i == 5 || i == 6 || i == 8 || i == 9 || i == 12 || i == 13) ? 2 : 3)];
            switch (i) {
                case 1:
                case 4:
                case 5:
                case 6:
                case 8:
                case 9:
                case 12:
                case 13:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$1";
                    break;
                case 2:
                case 7:
                    objArr[0] = "fqName";
                    break;
                case 3:
                    objArr[0] = "nameFilter";
                    break;
                case 10:
                    objArr[0] = "visitor";
                    break;
                case 11:
                    objArr[0] = "targetModule";
                    break;
                default:
                    objArr[0] = "capability";
                    break;
            }
            if (i == 1) {
                objArr[1] = "getAnnotations";
            } else if (i == 4) {
                objArr[1] = "getSubPackagesOf";
            } else if (i == 5) {
                objArr[1] = "getName";
            } else if (i == 6) {
                objArr[1] = "getStableName";
            } else if (i == 8) {
                objArr[1] = "getAllDependencyModules";
            } else if (i == 9) {
                objArr[1] = "getExpectedByModules";
            } else if (i == 12) {
                objArr[1] = "getOriginal";
            } else if (i != 13) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$1";
            } else {
                objArr[1] = "getBuiltIns";
            }
            switch (i) {
                case 1:
                case 4:
                case 5:
                case 6:
                case 8:
                case 9:
                case 12:
                case 13:
                    break;
                case 2:
                case 3:
                    objArr[2] = "getSubPackagesOf";
                    break;
                case 7:
                    objArr[2] = "getPackage";
                    break;
                case 10:
                    objArr[2] = "accept";
                    break;
                case 11:
                    objArr[2] = "shouldSeeInternalsOf";
                    break;
                default:
                    objArr[2] = "getCapability";
                    break;
            }
            String format = String.format(str, objArr);
            if (i == 1 || i == 4 || i == 5 || i == 6 || i == 8 || i == 9 || i == 12 || i == 13) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        @Override // n0.a.a.a.u0.b.w
        public <T> T D0(w.a<T> aVar) {
            if (aVar != null) {
                return null;
            }
            Z(0);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.w
        public boolean G(n0.a.a.a.u0.b.w wVar) {
            if (wVar != null) {
                return false;
            }
            Z(11);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.k
        public k a() {
            return this;
        }

        @Override // n0.a.a.a.u0.b.k
        public k c() {
            return null;
        }

        @Override // n0.a.a.a.u0.b.k
        public n0.a.a.a.u0.f.d d() {
            return n0.a.a.a.u0.f.d.t("<ERROR MODULE>");
        }

        @Override // n0.a.a.a.u0.b.w
        public List<n0.a.a.a.u0.b.w> f0() {
            return l.f;
        }

        @Override // n0.a.a.a.u0.b.k
        public <R, D> R i0(m<R, D> mVar, D d) {
            if (mVar != null) {
                return null;
            }
            Z(10);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.w
        public b0 n0(n0.a.a.a.u0.f.b bVar) {
            if (bVar == null) {
                Z(7);
                throw null;
            }
            throw new IllegalStateException("Should not be called!");
        }

        @Override // n0.a.a.a.u0.b.a1.a
        public h r() {
            Objects.requireNonNull(h.c);
            h hVar = h.a.a;
            if (hVar != null) {
                return hVar;
            }
            Z(1);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.w
        public g t() {
            n0.a.a.a.u0.a.d dVar = n0.a.a.a.u0.a.d.m;
            if (dVar != null) {
                return dVar;
            }
            Z(13);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.w
        public Collection<n0.a.a.a.u0.f.b> x(n0.a.a.a.u0.f.b bVar, n0.z.b.l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
            if (bVar != null) {
                return l.f;
            }
            Z(2);
            throw null;
        }
    }

    public static class b implements v0 {
        public final /* synthetic */ c a;
        public final /* synthetic */ String b;

        public b(c cVar, String str) {
            this.a = cVar;
            this.b = str;
        }

        public static /* synthetic */ void g(int i) {
            String str = i != 3 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i != 3 ? 2 : 3)];
            if (i != 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$2";
            } else {
                objArr[0] = "kotlinTypeRefiner";
            }
            if (i == 1) {
                objArr[1] = "getSupertypes";
            } else if (i == 2) {
                objArr[1] = "getBuiltIns";
            } else if (i == 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$2";
            } else if (i != 4) {
                objArr[1] = "getParameters";
            } else {
                objArr[1] = "refine";
            }
            if (i == 3) {
                objArr[2] = "refine";
            }
            String format = String.format(str, objArr);
            if (i != 3) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        @Override // n0.a.a.a.u0.m.v0
        public v0 a(n0.a.a.a.u0.m.l1.f fVar) {
            return this;
        }

        @Override // n0.a.a.a.u0.m.v0
        public boolean b() {
            return false;
        }

        @Override // n0.a.a.a.u0.m.v0
        public n0.a.a.a.u0.b.h d() {
            return this.a;
        }

        @Override // n0.a.a.a.u0.m.v0
        public Collection<d0> e() {
            return l.f;
        }

        @Override // n0.a.a.a.u0.m.v0
        public List<r0> f() {
            return l.f;
        }

        @Override // n0.a.a.a.u0.m.v0
        public g t() {
            n0.a.a.a.u0.a.d dVar = n0.a.a.a.u0.a.d.m;
            if (dVar != null) {
                return dVar;
            }
            g(2);
            throw null;
        }

        public String toString() {
            return this.b;
        }
    }

    public static class c extends n0.a.a.a.u0.b.c1.k {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public c(n0.a.a.a.u0.f.d r14) {
            /*
                r13 = this;
                n0.a.a.a.u0.b.w r1 = n0.a.a.a.u0.m.w.i()
                n0.a.a.a.u0.b.v r3 = n0.a.a.a.u0.b.v.OPEN
                n0.a.a.a.u0.b.f r4 = n0.a.a.a.u0.b.f.CLASS
                java.util.List r5 = java.util.Collections.emptyList()
                n0.a.a.a.u0.b.m0 r12 = n0.a.a.a.u0.b.m0.a
                r7 = 0
                n0.a.a.a.u0.l.j r8 = n0.a.a.a.u0.l.b.e
                r0 = r13
                r2 = r14
                r6 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                n0.a.a.a.u0.b.a1.h$a r14 = n0.a.a.a.u0.b.a1.h.c
                java.util.Objects.requireNonNull(r14)
                n0.a.a.a.u0.b.a1.h r9 = n0.a.a.a.u0.b.a1.h.a.a
                r10 = 1
                if (r9 == 0) goto L_0x005d
                n0.a.a.a.u0.b.c1.i r14 = new n0.a.a.a.u0.b.c1.i
                r8 = 0
                n0.a.a.a.u0.b.b$a r11 = n0.a.a.a.u0.b.b.a.DECLARATION
                r6 = r14
                r7 = r13
                r6.<init>(r7, r8, r9, r10, r11, r12)
                java.util.List r0 = java.util.Collections.emptyList()
                n0.a.a.a.u0.b.z0 r1 = n0.a.a.a.u0.b.y0.d
                r14.d1(r0, r1)
                n0.a.a.a.u0.f.d r0 = r13.d()
                java.lang.String r0 = r0.j()
                n0.a.a.a.u0.j.w.i r0 = n0.a.a.a.u0.m.w.b(r0)
                n0.a.a.a.u0.m.v r8 = new n0.a.a.a.u0.m.v
                java.lang.String r1 = "<ERROR>"
                n0.a.a.a.u0.m.v0 r2 = n0.a.a.a.u0.m.w.f(r1, r13)
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 28
                r1 = r8
                r3 = r0
                r1.<init>(r2, r3, r4, r5, r6, r7)
                r14.a1(r8)
                java.util.Set r1 = java.util.Collections.singleton(r14)
                r13.J0(r0, r1, r14)
                return
            L_0x005d:
                r14 = 5
                n0.a.a.a.u0.b.c1.i.Z(r14)
                r14 = 0
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.m.w.c.<init>(n0.a.a.a.u0.f.d):void");
        }

        public static /* synthetic */ void g0(int i) {
            String str = (i == 2 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 2 || i == 5 || i == 8) ? 2 : 3)];
            switch (i) {
                case 1:
                    objArr[0] = "substitutor";
                    break;
                case 2:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ErrorClassDescriptor";
                    break;
                case 3:
                    objArr[0] = "typeArguments";
                    break;
                case 4:
                case 7:
                    objArr[0] = "kotlinTypeRefiner";
                    break;
                case 6:
                    objArr[0] = "typeSubstitution";
                    break;
                default:
                    objArr[0] = "name";
                    break;
            }
            if (i == 2) {
                objArr[1] = "substitute";
            } else if (i == 5 || i == 8) {
                objArr[1] = "getMemberScope";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ErrorClassDescriptor";
            }
            switch (i) {
                case 1:
                    objArr[2] = "substitute";
                    break;
                case 2:
                case 5:
                case 8:
                    break;
                case 3:
                case 4:
                case 6:
                case 7:
                    objArr[2] = "getMemberScope";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String format = String.format(str, objArr);
            if (i == 2 || i == 5 || i == 8) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        @Override // n0.a.a.a.u0.b.c1.w, n0.a.a.a.u0.b.c1.b
        public i Z(b1 b1Var, n0.a.a.a.u0.m.l1.f fVar) {
            if (b1Var == null) {
                g0(6);
                throw null;
            } else if (fVar != null) {
                StringBuilder s = m0.b.a.a.a.s("Error scope for class ");
                s.append(d());
                s.append(" with arguments: ");
                s.append(b1Var);
                return w.b(s.toString());
            } else {
                g0(7);
                throw null;
            }
        }

        /* Return type fixed from 'n0.a.a.a.u0.b.l' to match base method */
        @Override // n0.a.a.a.u0.b.c1.b, n0.a.a.a.u0.b.o0
        public n0.a.a.a.u0.b.i e(d1 d1Var) {
            if (d1Var != null) {
                return this;
            }
            g0(1);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.c1.k
        public String toString() {
            return d().j();
        }

        @Override // n0.a.a.a.u0.b.c1.b
        public n0.a.a.a.u0.b.e v0(d1 d1Var) {
            if (d1Var != null) {
                return this;
            }
            g0(1);
            throw null;
        }
    }

    public static class d implements i {
        public final String b;

        public d(String str, a aVar) {
            if (str != null) {
                this.b = str;
            } else {
                g(0);
                throw null;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0017  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0022  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0027  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x002c  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0036  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0039  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x003e  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x004b  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0068  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x006d  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0072  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x0077  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x007c  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x007f  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x0084  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x0087  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x008a  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x008f  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x009e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static /* synthetic */ void g(int r10) {
            /*
            // Method dump skipped, instructions count: 306
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.m.w.d.g(int):void");
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Collection a(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(8);
                throw null;
            } else if (bVar != null) {
                n0.a.a.a.u0.m.m1.a aVar = new n0.a.a.a.u0.m.m1.a(w.b, this);
                aVar.V0(null, null, Collections.emptyList(), Collections.emptyList(), w.d("<ERROR FUNCTION RETURN TYPE>"), v.OPEN, y0.e);
                Set singleton = Collections.singleton(aVar);
                if (singleton != null) {
                    return singleton;
                }
                g(10);
                throw null;
            } else {
                g(9);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.j.w.k
        public n0.a.a.a.u0.b.h b(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(1);
                throw null;
            } else if (bVar != null) {
                String j = dVar.j();
                if (j != null) {
                    return new c(n0.a.a.a.u0.f.d.t("<ERROR CLASS: " + j + ">"));
                }
                w.a(1);
                throw null;
            } else {
                g(2);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.j.w.k
        public Collection<k> c(n0.a.a.a.u0.j.w.d dVar, n0.z.b.l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
            if (dVar == null) {
                g(16);
                throw null;
            } else if (lVar != null) {
                List emptyList = Collections.emptyList();
                if (emptyList != null) {
                    return emptyList;
                }
                g(18);
                throw null;
            } else {
                g(17);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Collection d(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(5);
                throw null;
            } else if (bVar != null) {
                Set<f0> set = w.f;
                if (set != null) {
                    return set;
                }
                g(7);
                throw null;
            } else {
                g(6);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Set<n0.a.a.a.u0.f.d> e() {
            Set<n0.a.a.a.u0.f.d> emptySet = Collections.emptySet();
            if (emptySet != null) {
                return emptySet;
            }
            g(11);
            throw null;
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Set<n0.a.a.a.u0.f.d> f() {
            Set<n0.a.a.a.u0.f.d> emptySet = Collections.emptySet();
            if (emptySet != null) {
                return emptySet;
            }
            g(12);
            throw null;
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("ErrorScope{");
            s.append(this.b);
            s.append('}');
            return s.toString();
        }
    }

    public static class e implements i {
        public final String b;

        public e(String str, a aVar) {
            if (str != null) {
                this.b = str;
            } else {
                g(0);
                throw null;
            }
        }

        public static /* synthetic */ void g(int i) {
            Object[] objArr = new Object[3];
            switch (i) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 11:
                case 13:
                    objArr[0] = "name";
                    break;
                case 2:
                case 4:
                case 6:
                case 8:
                case 12:
                    objArr[0] = "location";
                    break;
                case 9:
                    objArr[0] = "kindFilter";
                    break;
                case 10:
                    objArr[0] = "nameFilter";
                    break;
                case 14:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "message";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ThrowingScope";
            switch (i) {
                case 1:
                case 2:
                    objArr[2] = "getContributedClassifier";
                    break;
                case 3:
                case 4:
                    objArr[2] = "getContributedClassifierIncludeDeprecated";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedVariables";
                    break;
                case 7:
                case 8:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 9:
                case 10:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 11:
                case 12:
                    objArr[2] = "recordLookup";
                    break;
                case 13:
                    objArr[2] = "definitelyDoesNotContainName";
                    break;
                case 14:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Collection<? extends l0> a(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(7);
                throw null;
            } else if (bVar == null) {
                g(8);
                throw null;
            } else {
                throw new IllegalStateException(this.b + ", required name: " + dVar);
            }
        }

        @Override // n0.a.a.a.u0.j.w.k
        public n0.a.a.a.u0.b.h b(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(1);
                throw null;
            } else if (bVar == null) {
                g(2);
                throw null;
            } else {
                throw new IllegalStateException(this.b + ", required name: " + dVar);
            }
        }

        @Override // n0.a.a.a.u0.j.w.k
        public Collection<k> c(n0.a.a.a.u0.j.w.d dVar, n0.z.b.l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
            if (dVar == null) {
                g(9);
                throw null;
            } else if (lVar == null) {
                g(10);
                throw null;
            } else {
                throw new IllegalStateException(this.b);
            }
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Collection<? extends f0> d(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(5);
                throw null;
            } else if (bVar == null) {
                g(6);
                throw null;
            } else {
                throw new IllegalStateException(this.b + ", required name: " + dVar);
            }
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Set<n0.a.a.a.u0.f.d> e() {
            throw new IllegalStateException();
        }

        @Override // n0.a.a.a.u0.j.w.i
        public Set<n0.a.a.a.u0.f.d> f() {
            throw new IllegalStateException();
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("ThrowingScope{");
            s.append(this.b);
            s.append('}');
            return s.toString();
        }
    }

    public static class f implements v0 {
        public static /* synthetic */ void g(int i) {
            String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 1 || i == 2 || i == 3 || i == 4 || i == 6) ? 2 : 3)];
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$UninferredParameterTypeConstructor";
                    break;
                case 5:
                    objArr[0] = "kotlinTypeRefiner";
                    break;
                default:
                    objArr[0] = "descriptor";
                    break;
            }
            if (i == 1) {
                objArr[1] = "getTypeParameterDescriptor";
            } else if (i == 2) {
                objArr[1] = "getParameters";
            } else if (i == 3) {
                objArr[1] = "getSupertypes";
            } else if (i == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i != 6) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$UninferredParameterTypeConstructor";
            } else {
                objArr[1] = "refine";
            }
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                    break;
                case 5:
                    objArr[2] = "refine";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String format = String.format(str, objArr);
            if (i == 1 || i == 2 || i == 3 || i == 4 || i == 6) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        @Override // n0.a.a.a.u0.m.v0
        public v0 a(n0.a.a.a.u0.m.l1.f fVar) {
            return this;
        }

        @Override // n0.a.a.a.u0.m.v0
        public boolean b() {
            throw null;
        }

        @Override // n0.a.a.a.u0.m.v0
        public n0.a.a.a.u0.b.h d() {
            throw null;
        }

        @Override // n0.a.a.a.u0.m.v0
        public Collection<d0> e() {
            throw null;
        }

        @Override // n0.a.a.a.u0.m.v0
        public List<r0> f() {
            throw null;
        }

        @Override // n0.a.a.a.u0.m.v0
        public g t() {
            throw null;
        }
    }

    static {
        c cVar = new c(n0.a.a.a.u0.f.d.t("<ERROR CLASS>"));
        b = cVar;
        k0 d2 = d("<ERROR PROPERTY TYPE>");
        d = d2;
        Objects.requireNonNull(h.c);
        h hVar = h.a.a;
        v vVar = v.OPEN;
        z0 z0Var = y0.e;
        n0.a.a.a.u0.f.d t = n0.a.a.a.u0.f.d.t("<ERROR PROPERTY>");
        b.a aVar = b.a.DECLARATION;
        m0 m0Var = m0.a;
        if (cVar == null) {
            n0.a.a.a.u0.b.c1.f0.Z(7);
            throw null;
        } else if (hVar == null) {
            n0.a.a.a.u0.b.c1.f0.Z(8);
            throw null;
        } else if (z0Var != null) {
            n0.a.a.a.u0.b.c1.f0 f0Var = new n0.a.a.a.u0.b.c1.f0(cVar, null, hVar, vVar, z0Var, true, t, aVar, m0Var, false, false, false, false, false, false);
            f0Var.W0(d2, Collections.emptyList(), null, null);
            e = f0Var;
            f = Collections.singleton(f0Var);
        } else {
            n0.a.a.a.u0.b.c1.f0.Z(10);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 4 || i == 6 || i == 19) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 4 || i == 6 || i == 19) ? 2 : 3)];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 7:
            case 11:
            case 15:
                objArr[0] = "debugMessage";
                break;
            case 4:
            case 6:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils";
                break;
            case 5:
                objArr[0] = "ownerScope";
                break;
            case 8:
            case 9:
            case 16:
            case 17:
                objArr[0] = "debugName";
                break;
            case 10:
                objArr[0] = "typeConstructor";
                break;
            case 12:
            case 14:
                objArr[0] = "arguments";
                break;
            case 13:
                objArr[0] = "presentableName";
                break;
            case 18:
                objArr[0] = "errorClass";
                break;
            case 20:
                objArr[0] = "typeParameterDescriptor";
                break;
            default:
                objArr[0] = "function";
                break;
        }
        if (i == 4) {
            objArr[1] = "createErrorProperty";
        } else if (i == 6) {
            objArr[1] = "createErrorFunction";
        } else if (i != 19) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils";
        } else {
            objArr[1] = "getErrorModule";
        }
        switch (i) {
            case 1:
                objArr[2] = "createErrorClass";
                break;
            case 2:
            case 3:
                objArr[2] = "createErrorScope";
                break;
            case 4:
            case 6:
            case 19:
                break;
            case 5:
                objArr[2] = "createErrorFunction";
                break;
            case 7:
                objArr[2] = "createErrorType";
                break;
            case 8:
                objArr[2] = "createErrorTypeWithCustomDebugName";
                break;
            case 9:
            case 10:
                objArr[2] = "createErrorTypeWithCustomConstructor";
                break;
            case 11:
            case 12:
                objArr[2] = "createErrorTypeWithArguments";
                break;
            case 13:
            case 14:
                objArr[2] = "createUnresolvedType";
                break;
            case 15:
                objArr[2] = "createErrorTypeConstructor";
                break;
            case 16:
            case 17:
            case 18:
                objArr[2] = "createErrorTypeConstructorWithCustomDebugName";
                break;
            case 20:
                objArr[2] = "createUninferredParameterType";
                break;
            default:
                objArr[2] = "containsErrorTypeInParameters";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 4 || i == 6 || i == 19) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    public static i b(String str) {
        if (str != null) {
            return c(str, false);
        }
        a(2);
        throw null;
    }

    public static i c(String str, boolean z) {
        if (str != null) {
            return z ? new e(str, null) : new d(str, null);
        }
        a(3);
        throw null;
    }

    public static k0 d(String str) {
        if (str != null) {
            return g(str, Collections.emptyList());
        }
        a(7);
        throw null;
    }

    public static v0 e(String str) {
        if (str != null) {
            return f(m0.b.a.a.a.i("[ERROR : ", str, "]"), b);
        }
        a(15);
        throw null;
    }

    public static v0 f(String str, c cVar) {
        if (str == null) {
            a(17);
            throw null;
        } else if (cVar != null) {
            return new b(cVar, str);
        } else {
            a(18);
            throw null;
        }
    }

    public static k0 g(String str, List<y0> list) {
        if (str == null) {
            a(11);
            throw null;
        } else if (list != null) {
            return new v(e(str), b(str), list, false, null, 16);
        } else {
            a(12);
            throw null;
        }
    }

    public static k0 h(String str, v0 v0Var) {
        if (str == null) {
            a(9);
            throw null;
        } else if (v0Var != null) {
            return new v(v0Var, b(str), null, false, null, 28);
        } else {
            a(10);
            throw null;
        }
    }

    public static n0.a.a.a.u0.b.w i() {
        n0.a.a.a.u0.b.w wVar = a;
        if (wVar != null) {
            return wVar;
        }
        a(19);
        throw null;
    }

    public static boolean j(k kVar) {
        if (kVar == null) {
            return false;
        }
        if ((kVar instanceof c) || (kVar.c() instanceof c) || kVar == a) {
            return true;
        }
        return false;
    }
}
