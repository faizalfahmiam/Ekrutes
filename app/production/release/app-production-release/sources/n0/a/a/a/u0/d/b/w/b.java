package n0.a.a.a.u0.d.b.w;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.d.a.t;
import n0.a.a.a.u0.d.b.l;
import n0.a.a.a.u0.d.b.w.a;
import n0.a.a.a.u0.j.s.f;

public class b implements l.c {
    public static final boolean j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
    public static final Map<n0.a.a.a.u0.f.a, a.EnumC0145a> k;
    public int[] a = null;
    public n0.a.a.a.u0.e.a0.b.c b = null;
    public String c = null;
    public int d = 0;
    public String e = null;
    public String[] f = null;
    public String[] g = null;
    public String[] h = null;
    public a.EnumC0145a i = null;

    /* renamed from: n0.a.a.a.u0.d.b.w.b$b  reason: collision with other inner class name */
    public static abstract class AbstractC0147b implements l.b {
        public final List<String> a = new ArrayList();

        @Override // n0.a.a.a.u0.d.b.l.b
        public void a() {
            e((String[]) this.a.toArray(new String[0]));
        }

        @Override // n0.a.a.a.u0.d.b.l.b
        public void b(f fVar) {
        }

        @Override // n0.a.a.a.u0.d.b.l.b
        public void c(Object obj) {
            if (obj instanceof String) {
                this.a.add((String) obj);
            }
        }

        @Override // n0.a.a.a.u0.d.b.l.b
        public void d(n0.a.a.a.u0.f.a aVar, n0.a.a.a.u0.f.d dVar) {
        }

        public abstract void e(String[] strArr);
    }

    public class c implements l.a {
        public c(a aVar) {
        }

        public static /* synthetic */ void g(int i) {
            Object[] objArr = new Object[3];
            if (i == 1) {
                objArr[0] = "classLiteralValue";
            } else if (i == 7) {
                objArr[0] = "classId";
            } else if (i == 4) {
                objArr[0] = "enumClassId";
            } else if (i != 5) {
                objArr[0] = "name";
            } else {
                objArr[0] = "enumEntryName";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            switch (i) {
                case 2:
                    objArr[2] = "visitArray";
                    break;
                case 3:
                case 4:
                case 5:
                    objArr[2] = "visitEnum";
                    break;
                case 6:
                case 7:
                    objArr[2] = "visitAnnotation";
                    break;
                default:
                    objArr[2] = "visitClassLiteral";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void a() {
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void b(n0.a.a.a.u0.f.d dVar, f fVar) {
            if (dVar == null) {
                g(0);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public l.a c(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.f.a aVar) {
            if (dVar != null) {
                return null;
            }
            g(6);
            throw null;
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void d(n0.a.a.a.u0.f.d dVar, Object obj) {
            if (dVar != null) {
                String j = dVar.j();
                if ("k".equals(j)) {
                    if (obj instanceof Integer) {
                        b bVar = b.this;
                        a.EnumC0145a aVar = a.EnumC0145a.n.get(Integer.valueOf(((Integer) obj).intValue()));
                        if (aVar == null) {
                            aVar = a.EnumC0145a.UNKNOWN;
                        }
                        bVar.i = aVar;
                    }
                } else if ("mv".equals(j)) {
                    if (obj instanceof int[]) {
                        b.this.a = (int[]) obj;
                    }
                } else if ("bv".equals(j)) {
                    if (obj instanceof int[]) {
                        b.this.b = new n0.a.a.a.u0.e.a0.b.c((int[]) obj);
                    }
                } else if ("xs".equals(j)) {
                    if (obj instanceof String) {
                        b.this.c = (String) obj;
                    }
                } else if ("xi".equals(j)) {
                    if (obj instanceof Integer) {
                        b.this.d = ((Integer) obj).intValue();
                    }
                } else if ("pn".equals(j) && (obj instanceof String)) {
                    b.this.e = (String) obj;
                }
            }
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void e(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.f.a aVar, n0.a.a.a.u0.f.d dVar2) {
            if (dVar == null) {
                g(3);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public l.b f(n0.a.a.a.u0.f.d dVar) {
            if (dVar != null) {
                String j = dVar.j();
                if ("d1".equals(j)) {
                    return new c(this);
                }
                if ("d2".equals(j)) {
                    return new d(this);
                }
                return null;
            }
            g(2);
            throw null;
        }
    }

    public class d implements l.a {
        public d(a aVar) {
        }

        public static /* synthetic */ void g(int i) {
            Object[] objArr = new Object[3];
            if (i == 1) {
                objArr[0] = "classLiteralValue";
            } else if (i == 7) {
                objArr[0] = "classId";
            } else if (i == 4) {
                objArr[0] = "enumClassId";
            } else if (i != 5) {
                objArr[0] = "name";
            } else {
                objArr[0] = "enumEntryName";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            switch (i) {
                case 2:
                    objArr[2] = "visitArray";
                    break;
                case 3:
                case 4:
                case 5:
                    objArr[2] = "visitEnum";
                    break;
                case 6:
                case 7:
                    objArr[2] = "visitAnnotation";
                    break;
                default:
                    objArr[2] = "visitClassLiteral";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void a() {
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void b(n0.a.a.a.u0.f.d dVar, f fVar) {
            if (dVar == null) {
                g(0);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public l.a c(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.f.a aVar) {
            if (dVar != null) {
                return null;
            }
            g(6);
            throw null;
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void d(n0.a.a.a.u0.f.d dVar, Object obj) {
            if (dVar != null) {
                String j = dVar.j();
                if ("version".equals(j)) {
                    if (obj instanceof int[]) {
                        b bVar = b.this;
                        int[] iArr = (int[]) obj;
                        bVar.a = iArr;
                        if (bVar.b == null) {
                            bVar.b = new n0.a.a.a.u0.e.a0.b.c(iArr);
                        }
                    }
                } else if ("multifileClassName".equals(j)) {
                    b.this.c = obj instanceof String ? (String) obj : null;
                }
            }
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public void e(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.f.a aVar, n0.a.a.a.u0.f.d dVar2) {
            if (dVar == null) {
                g(3);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.d.b.l.a
        public l.b f(n0.a.a.a.u0.f.d dVar) {
            if (dVar != null) {
                String j = dVar.j();
                if ("data".equals(j) || "filePartClassNames".equals(j)) {
                    return new e(this);
                }
                if ("strings".equals(j)) {
                    return new f(this);
                }
                return null;
            }
            g(2);
            throw null;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        k = hashMap;
        hashMap.put(n0.a.a.a.u0.f.a.l(new n0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinClass")), a.EnumC0145a.CLASS);
        hashMap.put(n0.a.a.a.u0.f.a.l(new n0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinFileFacade")), a.EnumC0145a.FILE_FACADE);
        hashMap.put(n0.a.a.a.u0.f.a.l(new n0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinMultifileClass")), a.EnumC0145a.MULTIFILE_CLASS);
        hashMap.put(n0.a.a.a.u0.f.a.l(new n0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinMultifileClassPart")), a.EnumC0145a.MULTIFILE_CLASS_PART);
        hashMap.put(n0.a.a.a.u0.f.a.l(new n0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinSyntheticClass")), a.EnumC0145a.SYNTHETIC_CLASS);
    }

    @Override // n0.a.a.a.u0.d.b.l.c
    public l.a a(n0.a.a.a.u0.f.a aVar, m0 m0Var) {
        a.EnumC0145a aVar2;
        if (aVar.b().equals(t.a)) {
            return new c(null);
        }
        if (j || this.i != null || (aVar2 = k.get(aVar)) == null) {
            return null;
        }
        this.i = aVar2;
        return new d(null);
    }
}
