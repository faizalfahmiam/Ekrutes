package p0.a.a.a.u0.d.b.w;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.d.a.t;
import p0.a.a.a.u0.d.b.l;
import p0.a.a.a.u0.d.b.w.a;
import p0.a.a.a.u0.j.s.f;

public class b implements l.c {
    public static final boolean j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
    public static final Map<p0.a.a.a.u0.f.a, a.EnumC0159a> k;
    public int[] a = null;
    public p0.a.a.a.u0.e.a0.b.c b = null;
    public String c = null;
    public int d = 0;
    public String e = null;
    public String[] f = null;
    public String[] g = null;
    public String[] h = null;
    public a.EnumC0159a i = null;

    /* renamed from: p0.a.a.a.u0.d.b.w.b$b  reason: collision with other inner class name */
    public static abstract class AbstractC0161b implements l.b {
        public final List<String> a = new ArrayList();

        @Override // p0.a.a.a.u0.d.b.l.b
        public void a() {
            e((String[]) this.a.toArray(new String[0]));
        }

        @Override // p0.a.a.a.u0.d.b.l.b
        public void b(f fVar) {
        }

        @Override // p0.a.a.a.u0.d.b.l.b
        public void c(Object obj) {
            if (obj instanceof String) {
                this.a.add((String) obj);
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.b
        public void d(p0.a.a.a.u0.f.a aVar, p0.a.a.a.u0.f.d dVar) {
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

        @Override // p0.a.a.a.u0.d.b.l.a
        public void a() {
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void b(p0.a.a.a.u0.f.d dVar, f fVar) {
            if (dVar == null) {
                g(0);
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public l.a c(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.f.a aVar) {
            if (dVar != null) {
                return null;
            }
            g(6);
            throw null;
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void d(p0.a.a.a.u0.f.d dVar, Object obj) {
            if (dVar != null) {
                String j = dVar.j();
                if ("k".equals(j)) {
                    if (obj instanceof Integer) {
                        b bVar = b.this;
                        a.EnumC0159a aVar = a.EnumC0159a.n.get(Integer.valueOf(((Integer) obj).intValue()));
                        if (aVar == null) {
                            aVar = a.EnumC0159a.UNKNOWN;
                        }
                        bVar.i = aVar;
                    }
                } else if ("mv".equals(j)) {
                    if (obj instanceof int[]) {
                        b.this.a = (int[]) obj;
                    }
                } else if ("bv".equals(j)) {
                    if (obj instanceof int[]) {
                        b.this.b = new p0.a.a.a.u0.e.a0.b.c((int[]) obj);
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

        @Override // p0.a.a.a.u0.d.b.l.a
        public void e(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.f.a aVar, p0.a.a.a.u0.f.d dVar2) {
            if (dVar == null) {
                g(3);
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public l.b f(p0.a.a.a.u0.f.d dVar) {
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

        @Override // p0.a.a.a.u0.d.b.l.a
        public void a() {
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void b(p0.a.a.a.u0.f.d dVar, f fVar) {
            if (dVar == null) {
                g(0);
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public l.a c(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.f.a aVar) {
            if (dVar != null) {
                return null;
            }
            g(6);
            throw null;
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void d(p0.a.a.a.u0.f.d dVar, Object obj) {
            if (dVar != null) {
                String j = dVar.j();
                if ("version".equals(j)) {
                    if (obj instanceof int[]) {
                        b bVar = b.this;
                        int[] iArr = (int[]) obj;
                        bVar.a = iArr;
                        if (bVar.b == null) {
                            bVar.b = new p0.a.a.a.u0.e.a0.b.c(iArr);
                        }
                    }
                } else if ("multifileClassName".equals(j)) {
                    b.this.c = obj instanceof String ? (String) obj : null;
                }
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void e(p0.a.a.a.u0.f.d dVar, p0.a.a.a.u0.f.a aVar, p0.a.a.a.u0.f.d dVar2) {
            if (dVar == null) {
                g(3);
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public l.b f(p0.a.a.a.u0.f.d dVar) {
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
        hashMap.put(p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinClass")), a.EnumC0159a.CLASS);
        hashMap.put(p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinFileFacade")), a.EnumC0159a.FILE_FACADE);
        hashMap.put(p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinMultifileClass")), a.EnumC0159a.MULTIFILE_CLASS);
        hashMap.put(p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinMultifileClassPart")), a.EnumC0159a.MULTIFILE_CLASS_PART);
        hashMap.put(p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b("kotlin.jvm.internal.KotlinSyntheticClass")), a.EnumC0159a.SYNTHETIC_CLASS);
    }

    @Override // p0.a.a.a.u0.d.b.l.c
    public l.a a(p0.a.a.a.u0.f.a aVar, m0 m0Var) {
        a.EnumC0159a aVar2;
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
