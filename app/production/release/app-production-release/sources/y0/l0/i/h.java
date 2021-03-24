package y0.l0.i;

import java.io.IOException;
import y0.l0.e.a;
import z0.f;

public final class h extends a {
    public final /* synthetic */ f e;
    public final /* synthetic */ int f;
    public final /* synthetic */ f g;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(String str, boolean z, String str2, boolean z2, f fVar, int i2, f fVar2, int i3, boolean z3) {
        super(str2, z2);
        this.e = fVar;
        this.f = i2;
        this.g = fVar2;
        this.h = i3;
        this.i = z3;
    }

    @Override // y0.l0.e.a
    public long a() {
        try {
            boolean d = this.e.q.d(this.f, this.g, this.h, this.i);
            if (d) {
                this.e.E.u(this.f, b.l);
            }
            if (!d && !this.i) {
                return -1;
            }
            synchronized (this.e) {
                this.e.G.remove(Integer.valueOf(this.f));
            }
            return -1;
        } catch (IOException unused) {
            return -1;
        }
    }
}
