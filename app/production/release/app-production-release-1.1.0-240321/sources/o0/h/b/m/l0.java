package o0.h.b.m;

import android.util.Log;

public final /* synthetic */ class l0 implements Runnable {
    public final i0 f;

    public l0(i0 i0Var) {
        this.f = i0Var;
    }

    public final void run() {
        i0 i0Var = this.f;
        String action = i0Var.a.getAction();
        StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
        sb.append("Service took too long to process intent: ");
        sb.append(action);
        sb.append(" App may get closed.");
        Log.w("FirebaseInstanceId", sb.toString());
        i0Var.a();
    }
}
