package m0.h.a.b.f.b;

import java.util.concurrent.atomic.AtomicReference;

public final class t6 implements Runnable {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ f6 j;

    public t6(f6 f6Var, AtomicReference atomicReference, String str, String str2, String str3) {
        this.j = f6Var;
        this.f = atomicReference;
        this.g = str;
        this.h = str2;
        this.i = str3;
    }

    public final void run() {
        s7 x = this.j.a.x();
        AtomicReference atomicReference = this.f;
        String str = this.g;
        String str2 = this.h;
        String str3 = this.i;
        x.b();
        x.u();
        x.B(new f8(x, atomicReference, str, str2, str3, x.x(false)));
    }
}
