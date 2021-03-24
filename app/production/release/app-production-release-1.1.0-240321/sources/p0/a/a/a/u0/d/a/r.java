package p0.a.a.a.u0.d.a;

import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.o;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.j.g;
import p0.a.a.a.u0.j.w.o.d;

public class r {
    public static final z0 a = new a("package", false);
    public static final z0 b = new b("protected_static", true);
    public static final z0 c = new c("protected_and_package", true);

    public static class a extends z0 {
        public a(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            String str = (i == 3 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 3 || i == 5) ? 2 : 3)];
            if (i == 1) {
                objArr[0] = "from";
            } else if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        objArr[0] = "classDescriptor";
                    } else if (i != 5) {
                        objArr[0] = "what";
                    }
                }
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$1";
            } else {
                objArr[0] = "visibility";
            }
            if (i == 3) {
                objArr[1] = "normalize";
            } else if (i != 5) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$1";
            } else {
                objArr[1] = "effectiveVisibility";
            }
            if (i == 2) {
                objArr[2] = "compareTo";
            } else if (i != 3) {
                if (i == 4) {
                    objArr[2] = "effectiveVisibility";
                } else if (i != 5) {
                    objArr[2] = "isVisible";
                }
            }
            String format = String.format(str, objArr);
            if (i == 3 || i == 5) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        @Override // p0.a.a.a.u0.b.z0
        public Integer a(z0 z0Var) {
            if (z0Var != null) {
                return Integer.valueOf(this == z0Var ? 0 : y0.e(z0Var) ? 1 : -1);
            }
            e(2);
            throw null;
        }

        @Override // p0.a.a.a.u0.b.z0
        public String b() {
            return "public/*package*/";
        }

        @Override // p0.a.a.a.u0.b.z0
        public boolean c(d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                return r.c(oVar, kVar);
            } else {
                e(1);
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.b.z0
        public z0 d() {
            z0 z0Var = y0.c;
            if (z0Var != null) {
                return z0Var;
            }
            e(3);
            throw null;
        }
    }

    public static class b extends z0 {
        public b(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i != 2 ? 3 : 2)];
            if (i == 1) {
                objArr[0] = "from";
            } else if (i != 2) {
                objArr[0] = "what";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$2";
            }
            if (i != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$2";
            } else {
                objArr[1] = "normalize";
            }
            if (i != 2) {
                objArr[2] = "isVisible";
            }
            String format = String.format(str, objArr);
            if (i != 2) {
                throw new IllegalArgumentException(format);
            }
            throw new IllegalStateException(format);
        }

        @Override // p0.a.a.a.u0.b.z0
        public String b() {
            return "protected/*protected static*/";
        }

        @Override // p0.a.a.a.u0.b.z0
        public boolean c(d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                return r.b(dVar, oVar, kVar);
            } else {
                e(1);
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.b.z0
        public z0 d() {
            z0 z0Var = y0.c;
            if (z0Var != null) {
                return z0Var;
            }
            e(2);
            throw null;
        }
    }

    public static class c extends z0 {
        public c(String str, boolean z) {
            super(str, z);
        }

        public static /* synthetic */ void e(int i) {
            String str = i != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i != 3 ? 3 : 2)];
            if (i == 1) {
                objArr[0] = "from";
            } else if (i == 2) {
                objArr[0] = "visibility";
            } else if (i != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$3";
            }
            if (i != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities$3";
            } else {
                objArr[1] = "normalize";
            }
            if (i == 2) {
                objArr[2] = "compareTo";
            } else if (i != 3) {
                objArr[2] = "isVisible";
            }
            String format = String.format(str, objArr);
            if (i != 3) {
                throw new IllegalArgumentException(format);
            }
            throw new IllegalStateException(format);
        }

        @Override // p0.a.a.a.u0.b.z0
        public Integer a(z0 z0Var) {
            int i;
            if (z0Var != null) {
                if (this == z0Var) {
                    i = 0;
                } else if (z0Var == y0.d) {
                    return null;
                } else {
                    i = y0.e(z0Var) ? 1 : -1;
                }
                return Integer.valueOf(i);
            }
            e(2);
            throw null;
        }

        @Override // p0.a.a.a.u0.b.z0
        public String b() {
            return "protected/*protected and package*/";
        }

        @Override // p0.a.a.a.u0.b.z0
        public boolean c(d dVar, o oVar, k kVar) {
            if (oVar == null) {
                e(0);
                throw null;
            } else if (kVar != null) {
                return r.b(dVar, oVar, kVar);
            } else {
                e(1);
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.b.z0
        public z0 d() {
            z0 z0Var = y0.c;
            if (z0Var != null) {
                return z0Var;
            }
            e(3);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "from";
        } else if (i == 2) {
            objArr[0] = "first";
        } else if (i != 3) {
            objArr[0] = "what";
        } else {
            objArr[0] = "second";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaVisibilities";
        if (i == 2 || i == 3) {
            objArr[2] = "areInSamePackage";
        } else {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(d dVar, o oVar, k kVar) {
        if (oVar == null) {
            a(0);
            throw null;
        } else if (kVar == null) {
            a(1);
            throw null;
        } else if (c(g.A(oVar), kVar)) {
            return true;
        } else {
            return y0.c.c(dVar, oVar, kVar);
        }
    }

    public static boolean c(k kVar, k kVar2) {
        if (kVar == null) {
            a(2);
            throw null;
        } else if (kVar2 != null) {
            y yVar = (y) g.k(kVar, y.class, false);
            y yVar2 = (y) g.k(kVar2, y.class, false);
            return (yVar2 == null || yVar == null || !yVar.f().equals(yVar2.f())) ? false : true;
        } else {
            a(3);
            throw null;
        }
    }
}
