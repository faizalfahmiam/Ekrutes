package p0.a.a.a.u0.m;

import java.util.List;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.m.l1.f;

public final class h1 extends v {
    public final String l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h1(String str, v0 v0Var, i iVar, List<? extends y0> list, boolean z) {
        super(v0Var, iVar, list, z, null, 16);
        if (str == null) {
            p0.z.c.i.f("presentableName");
            throw null;
        } else if (v0Var == null) {
            p0.z.c.i.f("constructor");
            throw null;
        } else if (iVar == null) {
            p0.z.c.i.f("memberScope");
            throw null;
        } else if (list != null) {
            this.l = str;
        } else {
            p0.z.c.i.f("arguments");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.m.d0, p0.a.a.a.u0.m.v
    public /* bridge */ /* synthetic */ d0 Y0(f fVar) {
        h1(fVar);
        return this;
    }

    @Override // p0.a.a.a.u0.m.i1, p0.a.a.a.u0.m.v
    public /* bridge */ /* synthetic */ i1 b1(f fVar) {
        h1(fVar);
        return this;
    }

    @Override // p0.a.a.a.u0.m.v, p0.a.a.a.u0.m.k0
    /* renamed from: d1 */
    public k0 a1(boolean z) {
        return new h1(this.l, this.g, this.h, this.i, z);
    }

    @Override // p0.a.a.a.u0.m.v
    public String f1() {
        return this.l;
    }

    @Override // p0.a.a.a.u0.m.v
    public /* bridge */ /* synthetic */ v g1(f fVar) {
        h1(fVar);
        return this;
    }

    public h1 h1(f fVar) {
        if (fVar != null) {
            return this;
        }
        p0.z.c.i.f("kotlinTypeRefiner");
        throw null;
    }
}
