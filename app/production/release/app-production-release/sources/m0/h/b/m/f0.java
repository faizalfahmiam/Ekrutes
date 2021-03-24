package m0.h.b.m;

import android.os.Binder;
import android.os.Process;
import android.util.Log;
import m0.h.a.b.h.e0;
import m0.h.a.b.h.h;
import m0.h.a.b.h.t;
import m0.h.b.q.k;

public final class f0 extends Binder {
    public final k a;

    public f0(k kVar) {
        this.a = kVar;
    }

    public final void a(i0 i0Var) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "service received new intent via bind strategy");
            }
            k kVar = this.a;
            h<Void> c = kVar.a.c(i0Var.a);
            int i = r0.a;
            e0 e0Var = (e0) c;
            e0Var.b.b(new t(q0.a, new h0(i0Var)));
            e0Var.r();
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
