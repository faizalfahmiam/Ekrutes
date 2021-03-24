package n0.a.a.a.u0.k.b;

import java.util.Set;
import n0.a.a.a.u0.b.a1.c;
import n0.a.a.a.u0.b.b1.a;
import n0.a.a.a.u0.b.b1.b;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.x;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.b.z;
import n0.a.a.a.u0.e.z.e;
import n0.a.a.a.u0.h.f;
import n0.a.a.a.u0.j.s.g;
import n0.a.a.a.u0.m.l1.l;
import n0.z.c.i;

public final class j {
    public final h a;
    public final n0.a.a.a.u0.l.j b;
    public final w c;
    public final k d;
    public final g e;
    public final c<c, g<?>> f;
    public final z g;
    public final p h;
    public final n0.a.a.a.u0.c.a.c i;
    public final q j;
    public final Iterable<b> k;
    public final x l;
    public final i m;
    public final a n;
    public final n0.a.a.a.u0.b.b1.c o;
    public final f p;
    public final l q;

    /* JADX DEBUG: Multi-variable search result rejected for r22v0, resolved type: n0.a.a.a.u0.k.b.c<? extends n0.a.a.a.u0.b.a1.c, ? extends n0.a.a.a.u0.j.s.g<?>> */
    /* JADX DEBUG: Multi-variable search result rejected for r28v0, resolved type: java.lang.Iterable<? extends n0.a.a.a.u0.b.b1.b> */
    /* JADX WARN: Multi-variable type inference failed */
    public j(n0.a.a.a.u0.l.j jVar, w wVar, k kVar, g gVar, c<? extends c, ? extends g<?>> cVar, z zVar, t tVar, p pVar, n0.a.a.a.u0.c.a.c cVar2, q qVar, Iterable<? extends b> iterable, x xVar, i iVar, a aVar, n0.a.a.a.u0.b.b1.c cVar3, f fVar, l lVar) {
        if (jVar == null) {
            i.f("storageManager");
            throw null;
        } else if (wVar == null) {
            i.f("moduleDescriptor");
            throw null;
        } else if (kVar == null) {
            i.f("configuration");
            throw null;
        } else if (gVar == null) {
            i.f("classDataFinder");
            throw null;
        } else if (cVar == 0) {
            i.f("annotationAndConstantLoader");
            throw null;
        } else if (zVar == null) {
            i.f("packageFragmentProvider");
            throw null;
        } else if (tVar == null) {
            i.f("localClassifierTypeSettings");
            throw null;
        } else if (pVar == null) {
            i.f("errorReporter");
            throw null;
        } else if (cVar2 == null) {
            i.f("lookupTracker");
            throw null;
        } else if (qVar == null) {
            i.f("flexibleTypeDeserializer");
            throw null;
        } else if (iterable == 0) {
            i.f("fictitiousClassDescriptorFactories");
            throw null;
        } else if (xVar == null) {
            i.f("notFoundClasses");
            throw null;
        } else if (iVar == null) {
            i.f("contractDeserializer");
            throw null;
        } else if (aVar == null) {
            i.f("additionalClassPartsProvider");
            throw null;
        } else if (cVar3 == null) {
            i.f("platformDependentDeclarationFilter");
            throw null;
        } else if (fVar == null) {
            i.f("extensionRegistryLite");
            throw null;
        } else if (lVar != null) {
            this.b = jVar;
            this.c = wVar;
            this.d = kVar;
            this.e = gVar;
            this.f = cVar;
            this.g = zVar;
            this.h = pVar;
            this.i = cVar2;
            this.j = qVar;
            this.k = iterable;
            this.l = xVar;
            this.m = iVar;
            this.n = aVar;
            this.o = cVar3;
            this.p = fVar;
            this.q = lVar;
            this.a = new h(this);
        } else {
            i.f("kotlinTypeChecker");
            throw null;
        }
    }

    public final l a(y yVar, n0.a.a.a.u0.e.z.c cVar, e eVar, n0.a.a.a.u0.e.z.g gVar, n0.a.a.a.u0.e.z.a aVar, n0.a.a.a.u0.k.b.g0.f fVar) {
        if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (aVar != null) {
            return new l(this, cVar, yVar, eVar, gVar, aVar, fVar, null, n0.v.l.f);
        } else {
            i.f("metadataVersion");
            throw null;
        }
    }

    public final n0.a.a.a.u0.b.e b(n0.a.a.a.u0.f.a aVar) {
        if (aVar != null) {
            h hVar = this.a;
            Set<n0.a.a.a.u0.f.a> set = h.c;
            return hVar.a(aVar, null);
        }
        i.f("classId");
        throw null;
    }
}
