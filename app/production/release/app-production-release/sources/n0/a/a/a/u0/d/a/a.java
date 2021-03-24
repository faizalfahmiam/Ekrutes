package n0.a.a.a.u0.d.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import n0.a.a.a.u0.j.s.g;
import n0.a.a.a.u0.j.s.k;
import n0.a.a.a.u0.l.e;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.o.i;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.h;
import n0.z.c.u;

public final class a {
    public final e<n0.a.a.a.u0.b.e, n0.a.a.a.u0.b.a1.c> a;
    public final boolean b;
    public final i c;

    /* renamed from: n0.a.a.a.u0.d.a.a$a  reason: collision with other inner class name */
    public enum EnumC0131a {
        METHOD_RETURN_TYPE,
        VALUE_PARAMETER,
        FIELD,
        TYPE_USE
    }

    public static final class b {
        public final n0.a.a.a.u0.b.a1.c a;
        public final int b;

        public b(n0.a.a.a.u0.b.a1.c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }
    }

    public static final /* synthetic */ class c extends h implements l<n0.a.a.a.u0.b.e, n0.a.a.a.u0.b.a1.c> {
        public c(a aVar) {
            super(1, aVar);
        }

        @Override // n0.a.b, n0.z.c.b
        public final String d() {
            return "computeTypeQualifierNickname";
        }

        @Override // n0.z.c.b
        public final n0.a.e f() {
            return u.a(a.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public n0.a.a.a.u0.b.a1.c i(n0.a.a.a.u0.b.e eVar) {
            n0.a.a.a.u0.b.e eVar2 = eVar;
            if (eVar2 != null) {
                a aVar = (a) this.g;
                Objects.requireNonNull(aVar);
                if (!eVar2.r().q(b.a)) {
                    return null;
                }
                for (n0.a.a.a.u0.b.a1.c cVar : eVar2.r()) {
                    n0.a.a.a.u0.b.a1.c d = aVar.d(cVar);
                    if (d != null) {
                        return d;
                    }
                }
                return null;
            }
            n0.z.c.i.f("p1");
            throw null;
        }

        @Override // n0.z.c.b
        public final String j() {
            return "computeTypeQualifierNickname(Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;)Lorg/jetbrains/kotlin/descriptors/annotations/AnnotationDescriptor;";
        }
    }

    public a(j jVar, i iVar) {
        if (iVar != null) {
            this.c = iVar;
            this.a = jVar.h(new c(this));
            this.b = iVar.a();
            return;
        }
        n0.z.c.i.f("jsr305State");
        throw null;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public final List<EnumC0131a> a(g<?> gVar) {
        EnumC0131a aVar;
        if (gVar instanceof n0.a.a.a.u0.j.s.b) {
            ArrayList arrayList = new ArrayList();
            for (g<?> gVar2 : ((n0.a.a.a.u0.j.s.b) gVar).a) {
                f.b(arrayList, a(gVar2));
            }
            return arrayList;
        } else if (!(gVar instanceof k)) {
            return n0.v.l.f;
        } else {
            String l = ((k) gVar).c.l();
            switch (l.hashCode()) {
                case -2024225567:
                    if (l.equals("METHOD")) {
                        aVar = EnumC0131a.METHOD_RETURN_TYPE;
                        break;
                    }
                    aVar = null;
                    break;
                case 66889946:
                    if (l.equals("FIELD")) {
                        aVar = EnumC0131a.FIELD;
                        break;
                    }
                    aVar = null;
                    break;
                case 107598562:
                    if (l.equals("TYPE_USE")) {
                        aVar = EnumC0131a.TYPE_USE;
                        break;
                    }
                    aVar = null;
                    break;
                case 446088073:
                    if (l.equals("PARAMETER")) {
                        aVar = EnumC0131a.VALUE_PARAMETER;
                        break;
                    }
                    aVar = null;
                    break;
                default:
                    aVar = null;
                    break;
            }
            return f.C(aVar);
        }
    }

    public final n0.a.a.a.u0.o.k b(n0.a.a.a.u0.b.a1.c cVar) {
        if (cVar != null) {
            n0.a.a.a.u0.o.k c2 = c(cVar);
            return c2 != null ? c2 : this.c.b;
        }
        n0.z.c.i.f("annotationDescriptor");
        throw null;
    }

    public final n0.a.a.a.u0.o.k c(n0.a.a.a.u0.b.a1.c cVar) {
        Map<String, n0.a.a.a.u0.o.k> map = this.c.d;
        n0.a.a.a.u0.f.b f = cVar.f();
        n0.a.a.a.u0.o.k kVar = map.get(f != null ? f.b() : null);
        if (kVar != null) {
            return kVar;
        }
        n0.a.a.a.u0.b.e e = n0.a.a.a.u0.j.u.b.e(cVar);
        if (e == null) {
            return null;
        }
        n0.a.a.a.u0.b.a1.c k = e.r().k(b.d);
        g<?> b2 = k != null ? n0.a.a.a.u0.j.u.b.b(k) : null;
        if (!(b2 instanceof k)) {
            b2 = null;
        }
        k kVar2 = (k) b2;
        if (kVar2 == null) {
            return null;
        }
        n0.a.a.a.u0.o.k kVar3 = this.c.c;
        if (kVar3 != null) {
            return kVar3;
        }
        String j = kVar2.c.j();
        int hashCode = j.hashCode();
        if (hashCode != -2137067054) {
            if (hashCode != -1838656823) {
                if (hashCode == 2656902 && j.equals("WARN")) {
                    return n0.a.a.a.u0.o.k.WARN;
                }
                return null;
            } else if (j.equals("STRICT")) {
                return n0.a.a.a.u0.o.k.STRICT;
            } else {
                return null;
            }
        } else if (j.equals("IGNORE")) {
            return n0.a.a.a.u0.o.k.IGNORE;
        } else {
            return null;
        }
    }

    public final n0.a.a.a.u0.b.a1.c d(n0.a.a.a.u0.b.a1.c cVar) {
        n0.a.a.a.u0.b.e e;
        if (cVar == null) {
            n0.z.c.i.f("annotationDescriptor");
            throw null;
        } else if (this.c.a() || (e = n0.a.a.a.u0.j.u.b.e(cVar)) == null) {
            return null;
        } else {
            if (b.f.contains(n0.a.a.a.u0.j.u.b.h(e)) || e.r().q(b.b)) {
                return cVar;
            }
            if (e.o() != n0.a.a.a.u0.b.f.ANNOTATION_CLASS) {
                return null;
            }
            return this.a.i(e);
        }
    }
}
