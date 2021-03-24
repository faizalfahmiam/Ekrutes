package y0.l0.i;

import java.io.IOException;
import java.util.List;
import y0.l0.e.a;

public final class j extends a {
    public final /* synthetic */ f e;
    public final /* synthetic */ int f;
    public final /* synthetic */ List g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(String str, boolean z, String str2, boolean z2, f fVar, int i, List list) {
        super(str2, z2);
        this.e = fVar;
        this.f = i;
        this.g = list;
    }

    @Override // y0.l0.e.a
    public long a() {
        if (!this.e.q.a(this.f, this.g)) {
            return -1;
        }
        try {
            this.e.E.u(this.f, b.l);
            synchronized (this.e) {
                this.e.G.remove(Integer.valueOf(this.f));
            }
            return -1;
        } catch (IOException unused) {
            return -1;
        }
    }
}
