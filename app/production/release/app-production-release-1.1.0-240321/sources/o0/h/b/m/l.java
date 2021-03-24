package o0.h.b.m;

import android.util.Log;

public final /* synthetic */ class l implements Runnable {
    public final f f;
    public final q g;

    public l(f fVar, q qVar) {
        this.f = fVar;
        this.g = qVar;
    }

    public final void run() {
        f fVar = this.f;
        int i = this.g.a;
        synchronized (fVar) {
            q<?> qVar = fVar.e.get(i);
            if (qVar != null) {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                fVar.e.remove(i);
                qVar.b(new p(3, "Timed out waiting for response"));
                fVar.c();
            }
        }
    }
}
