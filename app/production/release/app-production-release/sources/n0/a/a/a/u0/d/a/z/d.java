package n0.a.a.a.u0.d.a.z;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.a1.m;
import n0.a.a.a.u0.b.a1.n;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.d.a.d0.b;
import n0.a.a.a.u0.j.s.k;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.l;
import n0.v.f;
import n0.z.c.i;
import n0.z.c.j;

public final class d {
    public static final Map<String, EnumSet<n>> a = f.E(new l("PACKAGE", EnumSet.noneOf(n.class)), new l("TYPE", EnumSet.of(n.g, n.s)), new l("ANNOTATION_TYPE", EnumSet.of(n.h)), new l("TYPE_PARAMETER", EnumSet.of(n.i)), new l("FIELD", EnumSet.of(n.k)), new l("LOCAL_VARIABLE", EnumSet.of(n.l)), new l("PARAMETER", EnumSet.of(n.m)), new l("CONSTRUCTOR", EnumSet.of(n.n)), new l("METHOD", EnumSet.of(n.o, n.p, n.q)), new l("TYPE_USE", EnumSet.of(n.r)));
    public static final Map<String, m> b = f.E(new l("RUNTIME", m.RUNTIME), new l("CLASS", m.BINARY), new l("SOURCE", m.SOURCE));
    public static final d c = new d();

    public static final class a extends j implements n0.z.b.l<w, d0> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public d0 i(w wVar) {
            d0 b;
            w wVar2 = wVar;
            if (wVar2 != null) {
                c cVar = c.k;
                w0 p0 = m0.k.a.a.p0(c.g, wVar2.t().i(g.k.z));
                if (p0 != null && (b = p0.b()) != null) {
                    return b;
                }
                k0 d = n0.a.a.a.u0.m.w.d("Error: AnnotationTarget[]");
                i.b(d, "ErrorUtils.createErrorTy…ror: AnnotationTarget[]\")");
                return d;
            }
            i.f("module");
            throw null;
        }
    }

    public final n0.a.a.a.u0.j.s.g<?> a(List<? extends b> list) {
        if (list != null) {
            ArrayList<n0.a.a.a.u0.d.a.d0.m> arrayList = new ArrayList();
            for (T t : list) {
                if (t instanceof n0.a.a.a.u0.d.a.d0.m) {
                    arrayList.add(t);
                }
            }
            ArrayList<n> arrayList2 = new ArrayList();
            for (n0.a.a.a.u0.d.a.d0.m mVar : arrayList) {
                n0.a.a.a.u0.f.d a2 = mVar.a();
                EnumSet<n> enumSet = a.get(a2 != null ? a2.j() : null);
                if (enumSet == null) {
                    enumSet = n0.v.n.f;
                }
                f.b(arrayList2, enumSet);
            }
            ArrayList arrayList3 = new ArrayList(m0.k.a.a.A(arrayList2, 10));
            for (n nVar : arrayList2) {
                n0.a.a.a.u0.f.a l = n0.a.a.a.u0.f.a.l(g.k.A);
                i.b(l, "ClassId.topLevel(KotlinB…Q_NAMES.annotationTarget)");
                n0.a.a.a.u0.f.d n = n0.a.a.a.u0.f.d.n(nVar.name());
                i.b(n, "Name.identifier(kotlinTarget.name)");
                arrayList3.add(new k(l, n));
            }
            return new n0.a.a.a.u0.j.s.b(arrayList3, a.g);
        }
        i.f("arguments");
        throw null;
    }
}
