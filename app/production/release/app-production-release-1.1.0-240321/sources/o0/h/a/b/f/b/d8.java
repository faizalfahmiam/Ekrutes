package o0.h.a.b.f.b;

public final class d8 implements Runnable {
    public final /* synthetic */ boolean f;
    public final /* synthetic */ n g;
    public final /* synthetic */ w9 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ s7 j;

    public d8(s7 s7Var, boolean z, boolean z2, n nVar, w9 w9Var, String str) {
        this.j = s7Var;
        this.f = z2;
        this.g = nVar;
        this.h = w9Var;
        this.i = str;
    }

    public final void run() {
        s7 s7Var = this.j;
        o3 o3Var = s7Var.d;
        if (o3Var == null) {
            s7Var.j().f.a("Discarding data. Failed to send event to service");
            return;
        }
        s7Var.y(o3Var, this.f ? null : this.g, this.h);
        this.j.G();
    }
}
