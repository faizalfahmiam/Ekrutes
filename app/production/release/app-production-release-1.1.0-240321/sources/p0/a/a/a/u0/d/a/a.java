package p0.a.a.a.u0.d.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p0.a.a.a.u0.j.s.g;
import p0.a.a.a.u0.j.s.k;
import p0.a.a.a.u0.l.e;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.o.i;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.h;
import p0.z.c.u;

public final class a {
    public final e<p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.a1.c> a;
    public final boolean b;
    public final i c;

    /* renamed from: p0.a.a.a.u0.d.a.a$a  reason: collision with other inner class name */
    public enum EnumC0145a {
        METHOD_RETURN_TYPE,
        VALUE_PARAMETER,
        FIELD,
        TYPE_USE
    }

    public static final class b {
        public final p0.a.a.a.u0.b.a1.c a;
        public final int b;

        public b(p0.a.a.a.u0.b.a1.c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }
    }

    public static final /* synthetic */ class c extends h implements l<p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.a1.c> {
        public c(a aVar) {
            super(1, aVar);
        }

        @Override // p0.z.c.b, p0.a.b
        public final String d() {
            return "computeTypeQualifierNickname";
        }

        @Override // p0.z.c.b
        public final p0.a.e f() {
            return u.a(a.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public p0.a.a.a.u0.b.a1.c i(p0.a.a.a.u0.b.e eVar) {
            p0.a.a.a.u0.b.e eVar2 = eVar;
            if (eVar2 != null) {
                a aVar = (a) this.g;
                Objects.requireNonNull(aVar);
                if (!eVar2.r().q(b.a)) {
                    return null;
                }
                for (p0.a.a.a.u0.b.a1.c cVar : eVar2.r()) {
                    p0.a.a.a.u0.b.a1.c d = aVar.d(cVar);
                    if (d != null) {
                        return d;
                    }
                }
                return null;
            }
            p0.z.c.i.f("p1");
            throw null;
        }

        @Override // p0.z.c.b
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
        p0.z.c.i.f("jsr305State");
        throw null;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public final List<EnumC0145a> a(g<?> gVar) {
        EnumC0145a aVar;
        if (gVar instanceof p0.a.a.a.u0.j.s.b) {
            ArrayList arrayList = new ArrayList();
            for (g<?> gVar2 : ((p0.a.a.a.u0.j.s.b) gVar).a) {
                f.b(arrayList, a(gVar2));
            }
            return arrayList;
        } else if (!(gVar instanceof k)) {
            return p0.v.l.f;
        } else {
            String l = ((k) gVar).c.l();
            switch (l.hashCode()) {
                case -2024225567:
                    if (l.equals("METHOD")) {
                        aVar = EnumC0145a.METHOD_RETURN_TYPE;
                        break;
                    }
                    aVar = null;
                    break;
                case 66889946:
                    if (l.equals("FIELD")) {
                        aVar = EnumC0145a.FIELD;
                        break;
                    }
                    aVar = null;
                    break;
                case 107598562:
                    if (l.equals("TYPE_USE")) {
                        aVar = EnumC0145a.TYPE_USE;
                        break;
                    }
                    aVar = null;
                    break;
                case 446088073:
                    if (l.equals("PARAMETER")) {
                        aVar = EnumC0145a.VALUE_PARAMETER;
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

    public final p0.a.a.a.u0.o.k b(p0.a.a.a.u0.b.a1.c cVar) {
        if (cVar != null) {
            p0.a.a.a.u0.o.k c2 = c(cVar);
            return c2 != null ? c2 : this.c.b;
        }
        p0.z.c.i.f("annotationDescriptor");
        throw null;
    }

    public final p0.a.a.a.u0.o.k c(p0.a.a.a.u0.b.a1.c cVar) {
        Map<String, p0.a.a.a.u0.o.k> map = this.c.d;
        p0.a.a.a.u0.f.b f = cVar.f();
        p0.a.a.a.u0.o.k kVar = map.get(f != null ? f.b() : null);
        if (kVar != null) {
            return kVar;
        }
        p0.a.a.a.u0.b.e e = p0.a.a.a.u0.j.u.b.e(cVar);
        if (e == null) {
            return null;
        }
        p0.a.a.a.u0.b.a1.c k = e.r().k(b.d);
        g<?> b2 = k != null ? p0.a.a.a.u0.j.u.b.b(k) : null;
        if (!(b2 instanceof k)) {
            b2 = null;
        }
        k kVar2 = (k) b2;
        if (kVar2 == null) {
            return null;
        }
        p0.a.a.a.u0.o.k kVar3 = this.c.c;
        if (kVar3 != null) {
            return kVar3;
        }
        String j = kVar2.c.j();
        int hashCode = j.hashCode();
        if (hashCode != -2137067054) {
            if (hashCode != -1838656823) {
                if (hashCode == 2656902 && j.equals("WARN")) {
                    return p0.a.a.a.u0.o.k.WARN;
                }
                return null;
            } else if (j.equals("STRICT")) {
                return p0.a.a.a.u0.o.k.STRICT;
            } else {
                return null;
            }
        } else if (j.equals("IGNORE")) {
            return p0.a.a.a.u0.o.k.IGNORE;
        } else {
            return null;
        }
    }

    public final p0.a.a.a.u0.b.a1.c d(p0.a.a.a.u0.b.a1.c cVar) {
        p0.a.a.a.u0.b.e e;
        if (cVar == null) {
            p0.z.c.i.f("annotationDescriptor");
            throw null;
        } else if (this.c.a() || (e = p0.a.a.a.u0.j.u.b.e(cVar)) == null) {
            return null;
        } else {
            if (b.f.contains(p0.a.a.a.u0.j.u.b.h(e)) || e.r().q(b.b)) {
                return cVar;
            }
            if (e.o() != p0.a.a.a.u0.b.f.ANNOTATION_CLASS) {
                return null;
            }
            return this.a.i(e);
        }
    }
}
