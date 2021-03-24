package m0.h.a.b.f.b;

public final class i implements Runnable {
    public final /* synthetic */ x5 f;
    public final /* synthetic */ g g;

    public i(g gVar, x5 x5Var) {
        this.g = gVar;
        this.f = x5Var;
    }

    public final void run() {
        this.f.f();
        if (ga.a()) {
            this.f.h().v(this);
            return;
        }
        boolean z = this.g.c != 0;
        this.g.c = 0;
        if (z) {
            this.g.a();
        }
    }
}
