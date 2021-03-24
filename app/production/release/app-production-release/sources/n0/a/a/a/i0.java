package n0.a.a.a;

import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import n0.a.a.a.u0.a.h;
import n0.a.a.a.u0.a.p.g;
import n0.a.a.a.u0.b.b1.a;
import n0.a.a.a.u0.b.b1.c;
import n0.a.a.a.u0.b.c1.b0;
import n0.a.a.a.u0.b.d1.a.f;
import n0.a.a.a.u0.b.d1.a.i;
import n0.a.a.a.u0.b.d1.b.b;
import n0.a.a.a.u0.b.p0;
import n0.a.a.a.u0.b.x;
import n0.a.a.a.u0.c.a.c;
import n0.a.a.a.u0.d.a.b0.d;
import n0.a.a.a.u0.d.a.b0.l;
import n0.a.a.a.u0.d.a.o;
import n0.a.a.a.u0.d.a.z.f;
import n0.a.a.a.u0.d.a.z.j;
import n0.a.a.a.u0.d.a.z.k;
import n0.a.a.a.u0.d.b.e;
import n0.a.a.a.u0.d.b.p;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.k.b.i;
import n0.a.a.a.u0.k.b.k;
import n0.a.a.a.u0.k.b.t;
import n0.a.a.a.u0.m.l1.l;
import n0.a.a.a.u0.m.l1.m;

public final class i0 {
    public static final ConcurrentMap<s0, WeakReference<i>> a = new ConcurrentHashMap();

    public static final i a(Class<?> cls) {
        a aVar;
        c cVar;
        if (cls != null) {
            ClassLoader e = b.e(cls);
            s0 s0Var = new s0(e);
            ConcurrentMap<s0, WeakReference<i>> concurrentMap = a;
            WeakReference<i> weakReference = concurrentMap.get(s0Var);
            if (weakReference != null) {
                i iVar = weakReference.get();
                if (iVar != null) {
                    n0.z.c.i.b(iVar, "it");
                    return iVar;
                }
                concurrentMap.remove(s0Var, weakReference);
            }
            n0.a.a.a.u0.l.b bVar = new n0.a.a.a.u0.l.b("RuntimeModuleData");
            g gVar = new g(bVar, g.a.FROM_DEPENDENCIES);
            d t = d.t("<runtime module for " + e + '>');
            n0.z.c.i.b(t, "Name.special(\"<runtime module for $classLoader>\")");
            b0 b0Var = new b0(t, bVar, gVar, null, null, null, 56);
            gVar.d.b(new h(gVar, b0Var));
            gVar.m = b0Var;
            gVar.n = true;
            f fVar = new f(e);
            n0.a.a.a.u0.d.b.d dVar = new n0.a.a.a.u0.d.b.d();
            l lVar = new l();
            x xVar = new x(bVar, b0Var);
            p.a aVar2 = p.a.a;
            n0.a.a.a.u0.o.i iVar2 = n0.a.a.a.u0.o.i.f;
            n0.a.a.a.u0.d.a.a aVar3 = new n0.a.a.a.u0.d.a.a(bVar, iVar2);
            n0.a.a.a.u0.b.d1.a.d dVar2 = new n0.a.a.a.u0.b.d1.a.d(e);
            k kVar = k.a;
            n0.z.c.i.b(kVar, "SignaturePropagator.DO_NOTHING");
            n0.a.a.a.u0.b.d1.a.h hVar = n0.a.a.a.u0.b.d1.a.h.b;
            n0.a.a.a.u0.d.a.z.g gVar2 = n0.a.a.a.u0.d.a.z.g.a;
            n0.z.c.i.b(gVar2, "JavaResolverCache.EMPTY");
            f.a aVar4 = f.a.a;
            j.a aVar5 = j.a.a;
            n0.a.a.a.u0.b.d1.a.j jVar = n0.a.a.a.u0.b.d1.a.j.a;
            p0.a aVar6 = p0.a.a;
            c.a aVar7 = c.a.a;
            n0.a.a.a.u0.a.j jVar2 = new n0.a.a.a.u0.a.j(b0Var, xVar);
            n0.a.a.a.u0.d.a.e0.l lVar2 = new n0.a.a.a.u0.d.a.e0.l(aVar3, iVar2);
            o.a aVar8 = o.a.a;
            d.a aVar9 = d.a.a;
            Objects.requireNonNull(n0.a.a.a.u0.m.l1.l.b);
            m mVar = l.a.a;
            n0.a.a.a.u0.d.a.b0.g gVar3 = new n0.a.a.a.u0.d.a.b0.g(new n0.a.a.a.u0.d.a.b0.c(bVar, dVar2, fVar, dVar, kVar, hVar, gVar2, aVar4, aVar5, jVar, lVar, aVar2, aVar6, aVar7, b0Var, jVar2, aVar3, lVar2, aVar8, aVar9, mVar));
            e eVar = new e(fVar, dVar);
            n0.a.a.a.u0.d.b.c cVar2 = new n0.a.a.a.u0.d.b.c(b0Var, xVar, bVar, fVar);
            k.a aVar10 = k.a.a;
            Objects.requireNonNull(n0.a.a.a.u0.k.b.i.a);
            n0.a.a.a.u0.k.b.i iVar3 = i.a.a;
            if (iVar3 != null) {
                n0.a.a.a.u0.a.g t2 = b0Var.t();
                if (!(t2 instanceof g)) {
                    t2 = null;
                }
                g gVar4 = (g) t2;
                t.a aVar11 = t.a.a;
                n0.a.a.a.u0.d.b.f fVar2 = n0.a.a.a.u0.d.b.f.a;
                n0.v.l lVar3 = n0.v.l.f;
                if (gVar4 == null || (aVar = gVar4.P()) == null) {
                    aVar = a.C0125a.a;
                }
                if (gVar4 == null || (cVar = gVar4.P()) == null) {
                    cVar = c.b.a;
                }
                n0.a.a.a.u0.e.a0.b.h hVar2 = n0.a.a.a.u0.e.a0.b.h.b;
                s0 s0Var2 = s0Var;
                n0.a.a.a.u0.k.b.j jVar3 = new n0.a.a.a.u0.k.b.j(bVar, b0Var, aVar10, eVar, cVar2, gVar3, aVar11, hVar, aVar7, fVar2, lVar3, xVar, iVar3, aVar, cVar, n0.a.a.a.u0.e.a0.b.h.a, mVar);
                dVar.a = jVar3;
                n0.z.c.i.b(gVar2, "JavaResolverCache.EMPTY");
                n0.a.a.a.u0.j.v.a aVar12 = new n0.a.a.a.u0.j.v.a(gVar3, gVar2);
                lVar.a = aVar12;
                ClassLoader classLoader = n0.t.class.getClassLoader();
                n0.z.c.i.b(classLoader, "stdlibClassLoader");
                n0.a.a.a.u0.a.p.j jVar4 = new n0.a.a.a.u0.a.p.j(bVar, new n0.a.a.a.u0.b.d1.a.f(classLoader), b0Var, xVar, gVar.P(), gVar.P(), aVar10, mVar);
                b0Var.J0(b0Var);
                b0Var.j = new n0.a.a.a.u0.b.c1.l(n0.v.f.B(aVar12.a, jVar4));
                n0.a.a.a.u0.b.d1.a.i iVar4 = new n0.a.a.a.u0.b.d1.a.i(jVar3, new n0.a.a.a.u0.b.d1.a.a(dVar, fVar), null);
                while (true) {
                    ConcurrentMap<s0, WeakReference<n0.a.a.a.u0.b.d1.a.i>> concurrentMap2 = a;
                    WeakReference<n0.a.a.a.u0.b.d1.a.i> putIfAbsent = concurrentMap2.putIfAbsent(s0Var2, new WeakReference<>(iVar4));
                    if (putIfAbsent == null) {
                        return iVar4;
                    }
                    n0.a.a.a.u0.b.d1.a.i iVar5 = putIfAbsent.get();
                    if (iVar5 != null) {
                        return iVar5;
                    }
                    concurrentMap2.remove(s0Var2, putIfAbsent);
                    s0Var2 = s0Var2;
                }
            } else {
                n0.z.c.i.f("contractDeserializer");
                throw null;
            }
        } else {
            n0.z.c.i.f("$this$getOrCreateModule");
            throw null;
        }
    }
}
