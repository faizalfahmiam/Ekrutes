package m0.h.b.m;

import android.os.IBinder;
import android.os.RemoteException;

public final /* synthetic */ class k implements Runnable {
    public final f f;
    public final IBinder g;

    public k(f fVar, IBinder iBinder) {
        this.f = fVar;
        this.g = iBinder;
    }

    public final void run() {
        f fVar = this.f;
        IBinder iBinder = this.g;
        synchronized (fVar) {
            if (iBinder == null) {
                fVar.a(0, "Null service connection");
                return;
            }
            try {
                fVar.c = new o(iBinder);
                fVar.a = 2;
                fVar.f.b.execute(new j(fVar));
            } catch (RemoteException e) {
                fVar.a(0, e.getMessage());
            }
        }
    }
}
