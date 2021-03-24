package p0.a.a.a.u0.b;

import java.util.Collection;

public interface b extends a, u {

    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean f() {
            return this != FAKE_OVERRIDE;
        }
    }

    b O0(k kVar, v vVar, z0 z0Var, a aVar, boolean z);

    @Override // p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.a
    b a();

    @Override // p0.a.a.a.u0.b.a
    Collection<? extends b> g();

    a o();

    void r0(Collection<? extends b> collection);
}
