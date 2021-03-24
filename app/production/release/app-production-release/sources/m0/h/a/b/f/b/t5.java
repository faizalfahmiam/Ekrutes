package m0.h.a.b.f.b;

public final class t5 implements Runnable {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ long i;
    public final /* synthetic */ g5 j;

    public t5(g5 g5Var, String str, String str2, String str3, long j2) {
        this.j = g5Var;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = j2;
    }

    public final void run() {
        if (this.f == null) {
            this.j.a.i.w().E(this.g, null);
            return;
        }
        j7 w = this.j.a.i.w();
        String str = this.g;
        w.b();
        synchronized (w) {
            String str2 = w.m;
            if (str2 != null) {
                str2.equals(str);
            }
            w.m = str;
        }
    }
}
