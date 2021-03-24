package p0.a.a.a.u0.e.a0.b;

import com.karumi.dexter.BuildConfig;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.e.a0.a;
import p0.a.a.a.u0.e.a0.b.e;
import p0.a.a.a.u0.e.c;
import p0.a.a.a.u0.e.d;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.e.u;
import p0.a.a.a.u0.e.z.b;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.p;
import p0.l;
import p0.z.c.i;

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
            b.C0178b bVar = d.a;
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
        a.e eVar = (a.e) ((p0.a.a.a.u0.h.b) a.e.m).c(byteArrayInputStream, fVar);
        i.b(eVar, "JvmProtoBuf.StringTableT…this, EXTENSION_REGISTRY)");
        g gVar = new g(eVar, strArr2);
        p0.a.a.a.u0.h.b bVar = (p0.a.a.a.u0.h.b) c.E;
        p d = bVar.d(byteArrayInputStream, fVar);
        bVar.b(d);
        return new l<>(gVar, (c) d);
    }

    public static final l<g, p0.a.a.a.u0.e.l> g(String[] strArr, String[] strArr2) {
        byte[] b2 = a.b(strArr);
        i.b(b2, "BitEncoding.decodeBytes(data)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(b2);
        f fVar = a;
        a.e eVar = (a.e) ((p0.a.a.a.u0.h.b) a.e.m).c(byteArrayInputStream, fVar);
        i.b(eVar, "JvmProtoBuf.StringTableT…this, EXTENSION_REGISTRY)");
        g gVar = new g(eVar, strArr2);
        p0.a.a.a.u0.h.b bVar = (p0.a.a.a.u0.h.b) p0.a.a.a.u0.e.l.q;
        p d = bVar.d(byteArrayInputStream, fVar);
        bVar.b(d);
        return new l<>(gVar, (p0.a.a.a.u0.e.l) d);
    }

    public final e.b a(d dVar, p0.a.a.a.u0.e.z.c cVar, p0.a.a.a.u0.e.z.e eVar) {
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
            a.c cVar2 = (a.c) o0.k.a.a.E0(dVar, fVar);
            String a2 = (cVar2 == null || !cVar2.i()) ? "<init>" : cVar.a(cVar2.h);
            if (cVar2 == null || !cVar2.h()) {
                List<u> list = dVar.j;
                i.b(list, "proto.valueParameterList");
                ArrayList arrayList = new ArrayList(o0.k.a.a.A(list, 10));
                for (T t : list) {
                    i.b(t, "it");
                    q d3 = o0.k.a.a.d3(t, eVar);
                    String a3 = d3.s() ? b.a(cVar.c(d3.n)) : null;
                    if (a3 == null) {
                        return null;
                    }
                    arrayList.add(a3);
                }
                str = p0.v.f.x(arrayList, BuildConfig.FLAVOR, "(", ")V", 0, null, null, 56);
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
    public final p0.a.a.a.u0.e.a0.b.e.a b(p0.a.a.a.u0.e.n r7, p0.a.a.a.u0.e.z.c r8, p0.a.a.a.u0.e.z.e r9, boolean r10) {
        /*
        // Method dump skipped, instructions count: 118
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.e.a0.b.h.b(p0.a.a.a.u0.e.n, p0.a.a.a.u0.e.z.c, p0.a.a.a.u0.e.z.e, boolean):p0.a.a.a.u0.e.a0.b.e$a");
    }

    public final e.b c(p0.a.a.a.u0.e.i iVar, p0.a.a.a.u0.e.z.c cVar, p0.a.a.a.u0.e.z.e eVar) {
        int i;
        String str;
        if (iVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (eVar != null) {
            h.f<p0.a.a.a.u0.e.i, a.c> fVar = a.b;
            i.b(fVar, "JvmProtoBuf.methodSignature");
            a.c cVar2 = (a.c) o0.k.a.a.E0(iVar, fVar);
            if (cVar2 == null || !cVar2.i()) {
                i = iVar.k;
            } else {
                i = cVar2.h;
            }
            if (cVar2 == null || !cVar2.h()) {
                List C = p0.v.f.C(o0.k.a.a.q2(iVar, eVar));
                List<u> list = iVar.q;
                i.b(list, "proto.valueParameterList");
                ArrayList arrayList = new ArrayList(o0.k.a.a.A(list, 10));
                for (T t : list) {
                    i.b(t, "it");
                    arrayList.add(o0.k.a.a.d3(t, eVar));
                }
                List I = p0.v.f.I(C, arrayList);
                ArrayList arrayList2 = new ArrayList(o0.k.a.a.A(I, 10));
                Iterator it = ((ArrayList) I).iterator();
                while (it.hasNext()) {
                    q qVar = (q) it.next();
                    String a2 = qVar.s() ? b.a(cVar.c(qVar.n)) : null;
                    if (a2 == null) {
                        return null;
                    }
                    arrayList2.add(a2);
                }
                String e = e(o0.k.a.a.E2(iVar, eVar), cVar);
                if (e == null) {
                    return null;
                }
                str = o0.b.a.a.a.l(new StringBuilder(), p0.v.f.x(arrayList2, BuildConfig.FLAVOR, "(", ")", 0, null, null, 56), e);
            } else {
                str = cVar.a(cVar2.i);
            }
            return new e.b(cVar.a(i), str);
        } else {
            i.f("typeTable");
            throw null;
        }
    }

    public final String e(q qVar, p0.a.a.a.u0.e.z.c cVar) {
        if (qVar.s()) {
            return b.a(cVar.c(qVar.n));
        }
        return null;
    }
}
