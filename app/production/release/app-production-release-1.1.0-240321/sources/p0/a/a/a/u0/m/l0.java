package p0.a.a.a.u0.m;

import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.m.l1.f;
import p0.a.a.a.u0.m.w;
import p0.z.b.l;

public final class l0 extends k0 {
    public final v0 g;
    public final List<y0> h;
    public final boolean i;
    public final i j;
    public final l<f, k0> k;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends p0.a.a.a.u0.m.y0> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: p0.z.b.l<? super p0.a.a.a.u0.m.l1.f, ? extends p0.a.a.a.u0.m.k0> */
    /* JADX WARN: Multi-variable type inference failed */
    public l0(v0 v0Var, List<? extends y0> list, boolean z, i iVar, l<? super f, ? extends k0> lVar) {
        this.g = v0Var;
        this.h = list;
        this.i = z;
        this.j = iVar;
        this.k = lVar;
        if (iVar instanceof w.d) {
            throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + iVar + '\n' + v0Var);
        }
    }

    @Override // p0.a.a.a.u0.m.d0
    public List<y0> V0() {
        return this.h;
    }

    @Override // p0.a.a.a.u0.m.d0
    public v0 W0() {
        return this.g;
    }

    @Override // p0.a.a.a.u0.m.d0
    public boolean X0() {
        return this.i;
    }

    @Override // p0.a.a.a.u0.m.k0
    public k0 d1(boolean z) {
        if (z == this.i) {
            return this;
        }
        return z ? new i0(this) : new h0(this);
    }

    @Override // p0.a.a.a.u0.m.k0
    /* renamed from: e1 */
    public k0 c1(h hVar) {
        if (hVar != null) {
            return hVar.isEmpty() ? this : new m(this, hVar);
        }
        p0.z.c.i.f("newAnnotations");
        throw null;
    }

    /* renamed from: f1 */
    public k0 b1(f fVar) {
        if (fVar != null) {
            k0 i2 = this.k.i(fVar);
            return i2 != null ? i2 : this;
        }
        p0.z.c.i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.a1.a
    public h r() {
        Objects.requireNonNull(h.c);
        return h.a.a;
    }

    @Override // p0.a.a.a.u0.m.d0
    public i y() {
        return this.j;
    }
}
