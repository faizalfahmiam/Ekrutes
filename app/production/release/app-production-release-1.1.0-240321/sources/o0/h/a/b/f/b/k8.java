package o0.h.a.b.f.b;

import android.os.Bundle;
import android.os.RemoteException;
import o0.h.a.b.e.e.hc;

public final class k8 implements Runnable {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ w9 i;
    public final /* synthetic */ hc j;
    public final /* synthetic */ s7 k;

    public k8(s7 s7Var, String str, String str2, boolean z, w9 w9Var, hc hcVar) {
        this.k = s7Var;
        this.f = str;
        this.g = str2;
        this.h = z;
        this.i = w9Var;
        this.j = hcVar;
    }

    public final void run() {
        Bundle bundle = new Bundle();
        try {
            s7 s7Var = this.k;
            o3 o3Var = s7Var.d;
            if (o3Var == null) {
                s7Var.j().f.c("Failed to get user properties; not connected to service", this.f, this.g);
            } else {
                bundle = s9.z(o3Var.g(this.f, this.g, this.h, this.i));
                this.k.G();
            }
        } catch (RemoteException e) {
            this.k.j().f.c("Failed to get user properties; remote exception", this.f, e);
        } catch (Throwable th) {
            this.k.e().K(this.j, bundle);
            throw th;
        }
        this.k.e().K(this.j, bundle);
    }
}
