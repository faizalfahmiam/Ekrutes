package o0.h.a.b.f.b;

public final class g8 implements Runnable {
    public final /* synthetic */ boolean f;
    public final /* synthetic */ fa g;
    public final /* synthetic */ w9 h;
    public final /* synthetic */ fa i;
    public final /* synthetic */ s7 j;

    public g8(s7 s7Var, boolean z, boolean z2, fa faVar, w9 w9Var, fa faVar2) {
        this.j = s7Var;
        this.f = z2;
        this.g = faVar;
        this.h = w9Var;
        this.i = faVar2;
    }

    public final void run() {
        s7 s7Var = this.j;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        s7Var.y(o3Var, this.f ? null : this.g, this.h);
        this.j.G();
    }
}
