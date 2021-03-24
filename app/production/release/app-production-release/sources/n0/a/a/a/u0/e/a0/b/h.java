package n0.a.a.a.u0.e.a0.b;

import com.karumi.dexter.BuildConfig;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.a.a.a.u0.e.a0.a;
import n0.a.a.a.u0.e.a0.b.e;
import n0.a.a.a.u0.e.c;
import n0.a.a.a.u0.e.d;
import n0.a.a.a.u0.e.n;
import n0.a.a.a.u0.e.q;
import n0.a.a.a.u0.e.u;
import n0.a.a.a.u0.e.z.b;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.p;
import n0.l;
import n0.z.c.i;

public final class h {
    public static final f a;
    public static final h b = new h();

    static {
        f fVar = new f();
        fVar.a(a.a);
        fVar.a(a.b);
        fVar.a(a.c);
        fVar.a(a.d);
        fVar.a(a.e);
        fVar.a(a.f);
        fVar.a(a.g);
        fVar.a(a.h);
        fVar.a(a.i);
        fVar.a(a.j);
        fVar.a(a.k);
        fVar.a(a.l);
        fVar.a(a.m);
        i.b(fVar, "ExtensionRegistryLite.ne…f::registerAllExtensions)");
        a = fVar;
    }

    public static final boolean d(n nVar) {
        if (nVar != null) {
            d dVar = d.b;
            b.C0164b bVar = d.a;
            Object l = nVar.l(a.e);
            i.b(l, "proto.getExtension(JvmProtoBuf.flags)");
            Boolean f = bVar.d(((Number) l).intValue());
            i.b(f, "JvmFlags.IS_MOVED_FROM_I…nsion(JvmProtoBuf.flags))");
            return f.booleanValue();
        }
        i.f("proto");
        throw null;
    }

    public static final l<g, c> f(String[] strArr, String[] strArr2) {
        byte[] b2 = a.b(strArr);
        i.b(b2, "BitEncoding.decodeBytes(data)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(b2);
        f fVar = a;
        a.e eVar = (a.e) ((n0.a.a.a.u0.h.b) a.e.m).c(byteArrayInputStream, fVar);
        i.b(eVar, "JvmProtoBuf.StringTableT…this, EXTENSION_REGISTRY)");
        g gVar = new g(eVar, strArr2);
        n0.a.a.a.u0.h.b bVar = (n0.a.a.a.u0.h.b) c.E;
        p d = bVar.d(byteArrayInputStream, fVar);
        bVar.b(d);
        return new l<>(gVar, (c) d);
    }

    public static final l<g, n0.a.a.a.u0.e.l> g(String[] strArr, String[] strArr2) {
        byte[] b2 = a.b(strArr);
        i.b(b2, "BitEncoding.decodeBytes(data)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(b2);
        f fVar = a;
        a.e eVar = (a.e) ((n0.a.a.a.u0.h.b) a.e.m).c(byteArrayInputStream, fVar);
        i.b(eVar, "JvmProtoBuf.StringTableT…this, EXTENSION_REGISTRY)");
        g gVar = new g(eVar, strArr2);
        n0.a.a.a.u0.h.b bVar = (n0.a.a.a.u0.h.b) n0.a.a.a.u0.e.l.q;
        p d = bVar.d(byteArrayInputStream, fVar);
        bVar.b(d);
        return new l<>(gVar, (n0.a.a.a.u0.e.l) d);
    }

    public final e.b a(d dVar, n0.a.a.a.u0.e.z.c cVar, n0.a.a.a.u0.e.z.e eVar) {
        String str;
        if (dVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (eVar != null) {
            h.f<d, a.c> fVar = a.a;
            i.b(fVar, "JvmProtoBuf.constructorSignature");
            a.c cVar2 = (a.c) m0.k.a.a.E0(dVar, fVar);
            String a2 = (cVar2 == null || !cVar2.i()) ? "<init>" : cVar.a(cVar2.h);
            if (cVar2 == null || !cVar2.h()) {
                List<u> list = dVar.j;
                i.b(list, "proto.valueParameterList");
                ArrayList arrayList = new ArrayList(m0.k.a.a.A(list, 10));
                for (T t : list) {
                    i.b(t, "it");
                    q d3 = m0.k.a.a.d3(t, eVar);
                    String a3 = d3.s() ? b.a(cVar.c(d3.n)) : null;
                    if (a3 == null) {
                        return null;
                    }
                    arrayList.add(a3);
                }
                str = n0.v.f.x(arrayList, BuildConfig.FLAVOR, "(", ")V", 0, null, null, 56);
            } else {
                str = cVar.a(cVar2.i);
            }
            return new e.b(a2, str);
        } else {
            i.f("typeTable");
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0057, code lost:
        if (r7 == null) goto L_0x0063;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final n0.a.a.a.u0.e.a0.b.e.a b(n0.a.a.a.u0.e.n r7, n0.a.a.a.u0.e.z.c r8, n0.a.a.a.u0.e.z.e r9, boolean r10) {
        /*
        // Method dump skipped, instructions count: 118
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.e.a0.b.h.b(n0.a.a.a.u0.e.n, n0.a.a.a.u0.e.z.c, n0.a.a.a.u0.e.z.e, boolean):n0.a.a.a.u0.e.a0.b.e$a");
    }

    public final e.b c(n0.a.a.a.u0.e.i iVar, n0.a.a.a.u0.e.z.c cVar, n0.a.a.a.u0.e.z.e eVar) {
        int i;
        String str;
        if (iVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (eVar != null) {
            h.f<n0.a.a.a.u0.e.i, a.c> fVar = a.b;
            i.b(fVar, "JvmProtoBuf.methodSignature");
            a.c cVar2 = (a.c) m0.k.a.a.E0(iVar, fVar);
            if (cVar2 == null || !cVar2.i()) {
                i = iVar.k;
            } else {
                i = cVar2.h;
            }
            if (cVar2 == null || !cVar2.h()) {
                List C = n0.v.f.C(m0.k.a.a.q2(iVar, eVar));
                List<u> list = iVar.q;
                i.b(list, "proto.valueParameterList");
                ArrayList arrayList = new ArrayList(m0.k.a.a.A(list, 10));
                for (T t : list) {
                    i.b(t, "it");
                    arrayList.add(m0.k.a.a.d3(t, eVar));
                }
                List I = n0.v.f.I(C, arrayList);
                ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(I, 10));
                Iterator it = ((ArrayList) I).iterator();
                while (it.hasNext()) {
                    q qVar = (q) it.next();
                    String a2 = qVar.s() ? b.a(cVar.c(qVar.n)) : null;
                    if (a2 == null) {
                        return null;
                    }
                    arrayList2.add(a2);
                }
                String e = e(m0.k.a.a.E2(iVar, eVar), cVar);
                if (e == null) {
                    return null;
                }
                str = m0.b.a.a.a.l(new StringBuilder(), n0.v.f.x(arrayList2, BuildConfig.FLAVOR, "(", ")", 0, null, null, 56), e);
            } else {
                str = cVar.a(cVar2.i);
            }
            return new e.b(cVar.a(i), str);
        } else {
            i.f("typeTable");
            throw null;
        }
    }

    public final String e(q qVar, n0.a.a.a.u0.e.z.c cVar) {
        if (qVar.s()) {
            return b.a(cVar.c(qVar.n));
        }
        return null;
    }
}
