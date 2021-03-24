package p0.a.a.a.u0.b.c1;

import java.util.Objects;
import o0.b.a.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.f.b;
import p0.q;
import p0.z.c.i;

public abstract class d0 extends n implements y {
    public final b j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d0(w wVar, b bVar) {
        super(wVar, h.a.a, bVar.g(), m0.a);
        if (wVar == null) {
            i.f("module");
            throw null;
        } else if (bVar != null) {
            Objects.requireNonNull(h.c);
            this.j = bVar;
        } else {
            i.f("fqName");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.y, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.l
    public w c() {
        k c = super.c();
        if (c != null) {
            return (w) c;
        }
        throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
    }

    @Override // p0.a.a.a.u0.b.y
    public final b f() {
        return this.j;
    }

    @Override // p0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        if (mVar != null) {
            return mVar.m(this, d);
        }
        i.f("visitor");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.c1.m
    public String toString() {
        StringBuilder s = a.s("package ");
        s.append(this.j);
        return s.toString();
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.n
    public m0 v() {
        m0 m0Var = m0.a;
        i.b(m0Var, "SourceElement.NO_SOURCE");
        return m0Var;
    }
}
