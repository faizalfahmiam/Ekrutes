package n0.a.a.a.u0.k.b.f0;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.a0;
import n0.a.a.a.u0.b.b1.c;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.x;
import n0.a.a.a.u0.b.z;
import n0.a.a.a.u0.c.a.c;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.k.b.d;
import n0.a.a.a.u0.k.b.i;
import n0.a.a.a.u0.k.b.k;
import n0.a.a.a.u0.k.b.m;
import n0.a.a.a.u0.k.b.p;
import n0.a.a.a.u0.k.b.q;
import n0.a.a.a.u0.k.b.t;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.m.l1.l;
import n0.a.e;
import n0.z.b.l;
import n0.z.c.h;
import n0.z.c.i;
import n0.z.c.u;

public final class b implements n0.a.a.a.u0.a.a {
    public final d b = new d();

    public static final /* synthetic */ class a extends h implements l<String, InputStream> {
        public a(d dVar) {
            super(1, dVar);
        }

        @Override // n0.a.b, n0.z.c.b
        public final String d() {
            return "loadResource";
        }

        @Override // n0.z.c.b
        public final e f() {
            return u.a(d.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public InputStream i(String str) {
            InputStream resourceAsStream;
            String str2 = str;
            if (str2 != null) {
                Objects.requireNonNull((d) this.g);
                ClassLoader classLoader = d.class.getClassLoader();
                return (classLoader == null || (resourceAsStream = classLoader.getResourceAsStream(str2)) == null) ? ClassLoader.getSystemResourceAsStream(str2) : resourceAsStream;
            }
            i.f("p1");
            throw null;
        }

        @Override // n0.z.c.b
        public final String j() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
        }
    }

    @Override // n0.a.a.a.u0.a.a
    public z a(j jVar, w wVar, Iterable<? extends n0.a.a.a.u0.b.b1.b> iterable, c cVar, n0.a.a.a.u0.b.b1.a aVar, boolean z) {
        if (jVar == null) {
            i.f("storageManager");
            throw null;
        } else if (wVar == null) {
            i.f("builtInsModule");
            throw null;
        } else if (iterable == null) {
            i.f("classDescriptorFactories");
            throw null;
        } else if (cVar == null) {
            i.f("platformDependentDeclarationFilter");
            throw null;
        } else if (aVar != null) {
            Set<n0.a.a.a.u0.f.b> set = g.j;
            i.b(set, "KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAMES");
            a aVar2 = new a(this.b);
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(set, 10));
            for (T t : set) {
                String a2 = a.m.a(t);
                InputStream inputStream = (InputStream) aVar2.i(a2);
                if (inputStream != null) {
                    arrayList.add(c.P0(t, jVar, wVar, inputStream, z));
                } else {
                    throw new IllegalStateException(m0.b.a.a.a.h("Resource not found in classpath: ", a2));
                }
            }
            a0 a0Var = new a0(arrayList);
            x xVar = new x(jVar, wVar);
            k.a aVar3 = k.a.a;
            m mVar = new m(a0Var);
            a aVar4 = a.m;
            d dVar = new d(wVar, xVar, aVar4);
            t.a aVar5 = t.a.a;
            p pVar = p.a;
            i.b(pVar, "ErrorReporter.DO_NOTHING");
            c.a aVar6 = c.a.a;
            q.a aVar7 = q.a.a;
            Objects.requireNonNull(n0.a.a.a.u0.k.b.i.a);
            n0.a.a.a.u0.k.b.i iVar = i.a.a;
            f fVar = aVar4.a;
            Objects.requireNonNull(n0.a.a.a.u0.m.l1.l.b);
            n0.a.a.a.u0.k.b.j jVar2 = new n0.a.a.a.u0.k.b.j(jVar, wVar, aVar3, mVar, dVar, a0Var, aVar5, pVar, aVar6, aVar7, iterable, xVar, iVar, aVar, cVar, fVar, l.a.a);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((c) it.next()).J0(jVar2);
            }
            return a0Var;
        } else {
            n0.z.c.i.f("additionalClassPartsProvider");
            throw null;
        }
    }
}
