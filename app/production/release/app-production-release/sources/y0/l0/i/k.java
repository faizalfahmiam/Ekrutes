package y0.l0.i;

import y0.l0.e.a;

public final class k extends a {
    public final /* synthetic */ f e;
    public final /* synthetic */ int f;
    public final /* synthetic */ b g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(String str, boolean z, String str2, boolean z2, f fVar, int i, b bVar) {
        super(str2, z2);
        this.e = fVar;
        this.f = i;
        this.g = bVar;
    }

    @Override // y0.l0.e.a
    public long a() {
        this.e.q.c(this.f, this.g);
        synchronized (this.e) {
            this.e.G.remove(Integer.valueOf(this.f));
        }
        return -1;
    }
}
