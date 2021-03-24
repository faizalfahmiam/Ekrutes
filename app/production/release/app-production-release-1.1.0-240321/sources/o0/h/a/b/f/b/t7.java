package o0.h.a.b.f.b;

public final class t7 implements Runnable {
    public final /* synthetic */ boolean f;
    public final /* synthetic */ r9 g;
    public final /* synthetic */ w9 h;
    public final /* synthetic */ s7 i;

    public t7(s7 s7Var, boolean z, r9 r9Var, w9 w9Var) {
        this.i = s7Var;
        this.f = z;
        this.g = r9Var;
        this.h = w9Var;
    }

    public final void run() {
        s7 s7Var = this.i;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Discarding data. Failed to set user property");
            return;
        }
        s7Var.y(o3Var, this.f ? null : this.g, this.h);
        this.i.G();
    }
}
