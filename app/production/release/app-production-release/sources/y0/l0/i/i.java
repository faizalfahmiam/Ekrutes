package y0.l0.i;

import java.io.IOException;
import java.util.List;
import y0.l0.e.a;

public final class i extends a {
    public final /* synthetic */ f e;
    public final /* synthetic */ int f;
    public final /* synthetic */ List g;
    public final /* synthetic */ boolean h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(String str, boolean z, String str2, boolean z2, f fVar, int i, List list, boolean z3) {
        super(str2, z2);
        this.e = fVar;
        this.f = i;
        this.g = list;
        this.h = z3;
    }

    @Override // y0.l0.e.a
    public long a() {
        boolean b = this.e.q.b(this.f, this.g, this.h);
        if (b) {
            try {
                this.e.E.u(this.f, b.l);
            } catch (IOException unused) {
                return -1;
            }
        }
        if (!b && !this.h) {
            return -1;
        }
        synchronized (this.e) {
            this.e.G.remove(Integer.valueOf(this.f));
        }
        return -1;
    }
}
