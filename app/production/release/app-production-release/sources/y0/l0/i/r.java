package y0.l0.i;

import java.util.List;
import n0.z.c.i;
import z0.f;

public final class r implements s {
    @Override // y0.l0.i.s
    public boolean a(int i, List<c> list) {
        if (list != null) {
            return true;
        }
        i.f("requestHeaders");
        throw null;
    }

    @Override // y0.l0.i.s
    public boolean b(int i, List<c> list, boolean z) {
        if (list != null) {
            return true;
        }
        i.f("responseHeaders");
        throw null;
    }

    @Override // y0.l0.i.s
    public void c(int i, b bVar) {
        if (bVar == null) {
            i.f("errorCode");
            throw null;
        }
    }

    @Override // y0.l0.i.s
    public boolean d(int i, z0.i iVar, int i2, boolean z) {
        if (iVar != null) {
            ((f) iVar).b((long) i2);
            return true;
        }
        i.f("source");
        throw null;
    }
}
