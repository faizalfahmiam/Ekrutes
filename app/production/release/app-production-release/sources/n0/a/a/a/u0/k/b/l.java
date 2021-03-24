package n0.a.a.a.u0.k.b;

import java.util.List;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.e.s;
import n0.a.a.a.u0.e.z.a;
import n0.a.a.a.u0.e.z.c;
import n0.a.a.a.u0.e.z.e;
import n0.a.a.a.u0.e.z.g;
import n0.a.a.a.u0.k.b.g0.f;
import n0.z.c.i;

public final class l {
    public final c0 a;
    public final v b;
    public final j c;
    public final c d;
    public final k e;
    public final e f;
    public final g g;
    public final a h;
    public final f i;

    public l(j jVar, c cVar, k kVar, e eVar, g gVar, a aVar, f fVar, c0 c0Var, List<s> list) {
        String str;
        if (jVar == null) {
            i.f("components");
            throw null;
        } else if (kVar == null) {
            i.f("containingDeclaration");
            throw null;
        } else if (gVar == null) {
            i.f("versionRequirementTable");
            throw null;
        } else if (list != null) {
            this.c = jVar;
            this.d = cVar;
            this.e = kVar;
            this.f = eVar;
            this.g = gVar;
            this.h = aVar;
            this.i = fVar;
            StringBuilder s = m0.b.a.a.a.s("Deserializer for \"");
            s.append(kVar.d());
            s.append('\"');
            this.a = new c0(this, c0Var, list, s.toString(), (fVar == null || (str = fVar.c()) == null) ? "[container not found]" : str, false, 32);
            this.b = new v(this);
        } else {
            i.f("typeParameters");
            throw null;
        }
    }

    public static /* synthetic */ l b(l lVar, k kVar, List list, c cVar, e eVar, g gVar, a aVar, int i2) {
        a aVar2 = null;
        c cVar2 = (i2 & 4) != 0 ? lVar.d : null;
        e eVar2 = (i2 & 8) != 0 ? lVar.f : null;
        g gVar2 = (i2 & 16) != 0 ? lVar.g : null;
        if ((i2 & 32) != 0) {
            aVar2 = lVar.h;
        }
        return lVar.a(kVar, list, cVar2, eVar2, gVar2, aVar2);
    }

    public final l a(k kVar, List<s> list, c cVar, e eVar, g gVar, a aVar) {
        g gVar2;
        if (kVar == null) {
            i.f("descriptor");
            throw null;
        } else if (list == null) {
            i.f("typeParameterProtos");
            throw null;
        } else if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (gVar == null) {
            i.f("versionRequirementTable");
            throw null;
        } else if (aVar != null) {
            j jVar = this.c;
            boolean z = true;
            if (aVar.a != 1 || aVar.b < 4) {
                z = false;
            }
            if (z) {
                gVar2 = gVar;
            } else {
                gVar2 = this.g;
            }
            return new l(jVar, cVar, kVar, eVar, gVar2, aVar, this.i, this.a, list);
        } else {
            i.f("metadataVersion");
            throw null;
        }
    }
}
