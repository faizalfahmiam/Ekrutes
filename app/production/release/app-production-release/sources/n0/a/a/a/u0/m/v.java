package n0.a.a.a.u0.m;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.m.l1.f;
import n0.v.l;

public class v extends k0 {
    public final v0 g;
    public final i h;
    public final List<y0> i;
    public final boolean j;
    public final String k;

    public v(v0 v0Var, i iVar, List list, boolean z, String str, int i2) {
        list = (i2 & 4) != 0 ? l.f : list;
        z = (i2 & 8) != 0 ? false : z;
        String str2 = (i2 & 16) != 0 ? "???" : null;
        if (v0Var == null) {
            n0.z.c.i.f("constructor");
            throw null;
        } else if (iVar == null) {
            n0.z.c.i.f("memberScope");
            throw null;
        } else if (list == null) {
            n0.z.c.i.f("arguments");
            throw null;
        } else if (str2 != null) {
            this.g = v0Var;
            this.h = iVar;
            this.i = list;
            this.j = z;
            this.k = str2;
        } else {
            n0.z.c.i.f("presentableName");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.m.d0
    public List<y0> V0() {
        return this.i;
    }

    @Override // n0.a.a.a.u0.m.d0
    public v0 W0() {
        return this.g;
    }

    @Override // n0.a.a.a.u0.m.d0
    public boolean X0() {
        return this.j;
    }

    @Override // n0.a.a.a.u0.m.i1
    public /* bridge */ /* synthetic */ i1 c1(h hVar) {
        e1(hVar);
        return this;
    }

    @Override // n0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        return new v(this.g, this.h, this.i, z, null, 16);
    }

    @Override // n0.a.a.a.u0.m.k0
    public k0 e1(h hVar) {
        if (hVar != null) {
            return this;
        }
        n0.z.c.i.f("newAnnotations");
        throw null;
    }

    public String f1() {
        return this.k;
    }

    /* renamed from: g1 */
    public v b1(f fVar) {
        if (fVar != null) {
            return this;
        }
        n0.z.c.i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.a
    public h r() {
        Objects.requireNonNull(h.c);
        return h.a.a;
    }

    @Override // n0.a.a.a.u0.m.k0
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.g.toString());
        if (this.i.isEmpty()) {
            str = BuildConfig.FLAVOR;
        } else {
            str = n0.v.f.w(this.i, ", ", "<", ">", -1, "...", null);
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // n0.a.a.a.u0.m.d0
    public i y() {
        return this.h;
    }
}
