package n0.a.a.a.u0.o;

import n0.z.b.l;

public final class a extends b<N, Boolean> {
    public final /* synthetic */ l a;
    public final /* synthetic */ boolean[] b;

    public a(l lVar, boolean[] zArr) {
        this.a = lVar;
        this.b = zArr;
    }

    @Override // n0.a.a.a.u0.o.d
    public Object a() {
        return Boolean.valueOf(this.b[0]);
    }

    @Override // n0.a.a.a.u0.o.d
    public boolean c(N n) {
        if (((Boolean) this.a.i(n)).booleanValue()) {
            this.b[0] = true;
        }
        return !this.b[0];
    }
}
