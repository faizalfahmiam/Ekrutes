package m0.h.a.b.f.b;

import android.os.RemoteException;
import m0.h.a.b.e.e.hc;

public final class c8 implements Runnable {
    public final /* synthetic */ n f;
    public final /* synthetic */ String g;
    public final /* synthetic */ hc h;
    public final /* synthetic */ s7 i;

    public c8(s7 s7Var, n nVar, String str, hc hcVar) {
        this.i = s7Var;
        this.f = nVar;
        this.g = str;
        this.h = hcVar;
    }

    public final void run() {
        byte[] bArr = null;
        try {
            s7 s7Var = this.i;
            o3 o3Var = s7Var.d;
            if (o3Var == null) {
                s7Var.j().f.a("Discarding data. Failed to send event to service to bundle");
            } else {
                bArr = o3Var.y(this.f, this.g);
                this.i.G();
            }
        } catch (RemoteException e) {
            this.i.j().f.b("Failed to send event to the service to bundle", e);
        } catch (Throwable th) {
            this.i.e().O(this.h, null);
            throw th;
        }
        this.i.e().O(this.h, bArr);
    }
}
