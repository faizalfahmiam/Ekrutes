package o0.h.a.b.e.e;

import android.database.ContentObserver;

public final class p1 extends ContentObserver {
    public final /* synthetic */ n1 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p1(n1 n1Var) {
        super(null);
        this.a = n1Var;
    }

    public final void onChange(boolean z) {
        n1 n1Var = this.a;
        synchronized (n1Var.d) {
            n1Var.e = null;
            z1.i.incrementAndGet();
        }
        synchronized (n1Var) {
            for (s1 s1Var : n1Var.f) {
                s1Var.a();
            }
        }
    }
}
