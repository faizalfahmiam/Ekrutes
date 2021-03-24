package o0.h.a.b.f.b;

import android.os.Bundle;

public final class m6 implements Runnable {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ long h;
    public final /* synthetic */ Bundle i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ String m;
    public final /* synthetic */ f6 n;

    public m6(f6 f6Var, String str, String str2, long j2, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.n = f6Var;
        this.f = str;
        this.g = str2;
        this.h = j2;
        this.i = bundle;
        this.j = z;
        this.k = z2;
        this.l = z3;
        this.m = str3;
    }

    public final void run() {
        this.n.z(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }
}
