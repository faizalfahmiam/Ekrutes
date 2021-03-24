package o0.h.a.b.f.b;

public final class z6 implements Runnable {
    public final /* synthetic */ boolean f;
    public final /* synthetic */ f6 g;

    public z6(f6 f6Var, boolean z) {
        this.g = f6Var;
        this.f = z;
    }

    public final void run() {
        boolean d = this.g.a.d();
        boolean c = this.g.a.c();
        this.g.a.A = Boolean.valueOf(this.f);
        if (c == this.f) {
            this.g.a.j().n.b("Default data collection state already set to", Boolean.valueOf(this.f));
        }
        if (this.g.a.d() == d || this.g.a.d() != this.g.a.c()) {
            this.g.a.j().k.c("Default data collection is different than actual status", Boolean.valueOf(this.f), Boolean.valueOf(d));
        }
        this.g.L();
    }
}
