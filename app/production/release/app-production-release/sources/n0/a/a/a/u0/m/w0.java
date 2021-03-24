package n0.a.a.a.u0.m;

import java.util.Map;
import n0.z.c.i;

public final class w0 extends x0 {
    public final /* synthetic */ Map c;
    public final /* synthetic */ boolean d;

    public w0(Map map, boolean z) {
        this.c = map;
        this.d = z;
    }

    @Override // n0.a.a.a.u0.m.b1
    public boolean a() {
        return this.d;
    }

    @Override // n0.a.a.a.u0.m.b1
    public boolean f() {
        return this.c.isEmpty();
    }

    @Override // n0.a.a.a.u0.m.x0
    public y0 h(v0 v0Var) {
        if (v0Var != null) {
            return (y0) this.c.get(v0Var);
        }
        i.f("key");
        throw null;
    }
}
