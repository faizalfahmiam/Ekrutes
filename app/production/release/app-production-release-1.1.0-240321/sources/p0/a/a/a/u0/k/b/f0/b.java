package p0.a.a.a.u0.k.b.f0;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.a0;
import p0.a.a.a.u0.b.b1.c;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.x;
import p0.a.a.a.u0.b.z;
import p0.a.a.a.u0.c.a.c;
import p0.a.a.a.u0.h.f;
import p0.a.a.a.u0.k.b.d;
import p0.a.a.a.u0.k.b.i;
import p0.a.a.a.u0.k.b.k;
import p0.a.a.a.u0.k.b.m;
import p0.a.a.a.u0.k.b.p;
import p0.a.a.a.u0.k.b.q;
import p0.a.a.a.u0.k.b.t;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.l1.l;
import p0.a.e;
import p0.z.b.l;
import p0.z.c.h;
import p0.z.c.i;
import p0.z.c.u;

public final class b implements p0.a.a.a.u0.a.a {
    public final d b = new d();

    public static final /* synthetic */ class a extends h implements l<String, InputStream> {
        public a(d dVar) {
            super(1, dVar);
        }

        @Override // p0.z.c.b, p0.a.b
        public final String d() {
            return "loadResource";
        }

        @Override // p0.z.c.b
        public final e f() {
            return u.a(d.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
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

        @Override // p0.z.c.b
        public final String j() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
        }
    }

    @Override // p0.a.a.a.u0.a.a
    public z a(j jVar, w wVar, Iterable<? extends p0.a.a.a.u0.b.b1.b> iterable, c cVar, p0.a.a.a.u0.b.b1.a aVar, boolean z) {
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
            Set<p0.a.a.a.u0.f.b> set = g.j;
            i.b(set, "KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAMES");
            a aVar2 = new a(this.b);
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(set, 10));
            for (T t : set) {
                String a2 = a.m.a(t);
                InputStream inputStream = (InputStream) aVar2.i(a2);
                if (inputStream != null) {
                    arrayList.add(c.P0(t, jVar, wVar, inputStream, z));
                } else {
                    throw new IllegalStateException(o0.b.a.a.a.h("Resource not found in classpath: ", a2));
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
            Objects.requireNonNull(p0.a.a.a.u0.k.b.i.a);
            p0.a.a.a.u0.k.b.i iVar = i.a.a;
            f fVar = aVar4.a;
            Objects.requireNonNull(p0.a.a.a.u0.m.l1.l.b);
            p0.a.a.a.u0.k.b.j jVar2 = new p0.a.a.a.u0.k.b.j(jVar, wVar, aVar3, mVar, dVar, a0Var, aVar5, pVar, aVar6, aVar7, iterable, xVar, iVar, aVar, cVar, fVar, l.a.a);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((c) it.next()).J0(jVar2);
            }
            return a0Var;
        } else {
            p0.z.c.i.f("additionalClassPartsProvider");
            throw null;
        }
    }
}
