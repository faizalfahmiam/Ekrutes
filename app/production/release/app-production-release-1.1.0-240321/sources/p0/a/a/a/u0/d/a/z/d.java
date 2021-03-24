package p0.a.a.a.u0.d.a.z;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.a1.m;
import p0.a.a.a.u0.b.a1.n;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.d.a.d0.b;
import p0.a.a.a.u0.j.s.k;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;
import p0.l;
import p0.v.f;
import p0.z.c.i;
import p0.z.c.j;

public final class d {
    public static final Map<String, EnumSet<n>> a = f.E(new l("PACKAGE", EnumSet.noneOf(n.class)), new l("TYPE", EnumSet.of(n.g, n.s)), new l("ANNOTATION_TYPE", EnumSet.of(n.h)), new l("TYPE_PARAMETER", EnumSet.of(n.i)), new l("FIELD", EnumSet.of(n.k)), new l("LOCAL_VARIABLE", EnumSet.of(n.l)), new l("PARAMETER", EnumSet.of(n.m)), new l("CONSTRUCTOR", EnumSet.of(n.n)), new l("METHOD", EnumSet.of(n.o, n.p, n.q)), new l("TYPE_USE", EnumSet.of(n.r)));
    public static final Map<String, m> b = f.E(new l("RUNTIME", m.RUNTIME), new l("CLASS", m.BINARY), new l("SOURCE", m.SOURCE));
    public static final d c = new d();

    public static final class a extends j implements p0.z.b.l<w, d0> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public d0 i(w wVar) {
            d0 b;
            w wVar2 = wVar;
            if (wVar2 != null) {
                c cVar = c.k;
                w0 p02 = o0.k.a.a.p0(c.g, wVar2.t().i(g.k.z));
                if (p02 != null && (b = p02.b()) != null) {
                    return b;
                }
                k0 d = p0.a.a.a.u0.m.w.d("Error: AnnotationTarget[]");
                i.b(d, "ErrorUtils.createErrorTy…ror: AnnotationTarget[]\")");
                return d;
            }
            i.f("module");
            throw null;
        }
    }

    public final p0.a.a.a.u0.j.s.g<?> a(List<? extends b> list) {
        if (list != null) {
            ArrayList<p0.a.a.a.u0.d.a.d0.m> arrayList = new ArrayList();
            for (T t : list) {
                if (t instanceof p0.a.a.a.u0.d.a.d0.m) {
                    arrayList.add(t);
                }
            }
            ArrayList<n> arrayList2 = new ArrayList();
            for (p0.a.a.a.u0.d.a.d0.m mVar : arrayList) {
                p0.a.a.a.u0.f.d a2 = mVar.a();
                EnumSet<n> enumSet = a.get(a2 != null ? a2.j() : null);
                if (enumSet == null) {
                    enumSet = p0.v.n.f;
                }
                f.b(arrayList2, enumSet);
            }
            ArrayList arrayList3 = new ArrayList(o0.k.a.a.A(arrayList2, 10));
            for (n nVar : arrayList2) {
                p0.a.a.a.u0.f.a l = p0.a.a.a.u0.f.a.l(g.k.A);
                i.b(l, "ClassId.topLevel(KotlinB…Q_NAMES.annotationTarget)");
                p0.a.a.a.u0.f.d n = p0.a.a.a.u0.f.d.n(nVar.name());
                i.b(n, "Name.identifier(kotlinTarget.name)");
                arrayList3.add(new k(l, n));
            }
            return new p0.a.a.a.u0.j.s.b(arrayList3, a.g);
        }
        i.f("arguments");
        throw null;
    }
}
