package o0.h.a.b.f.b;

import android.os.Handler;
import android.os.Looper;
import o0.h.a.b.e.e.dc;

public final class w8 extends c5 {
    public Handler c;
    public final f9 d = new f9(this);
    public final d9 e = new d9(this);
    public final x8 f = new x8(this);

    public w8(a5 a5Var) {
        super(a5Var);
    }

    @Override // o0.h.a.b.f.b.c5
    public final boolean w() {
        return false;
    }

    public final boolean x(boolean z, boolean z2, long j) {
        return this.e.a(z, z2, j);
    }

    public final void y() {
        b();
        if (this.c == null) {
            this.c = new dc(Looper.getMainLooper());
        }
    }
}
