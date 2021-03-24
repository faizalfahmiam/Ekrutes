package m0.h.a.b.f.b;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import m0.h.a.b.e.e.hc;

public final class i8 implements Runnable {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ w9 h;
    public final /* synthetic */ hc i;
    public final /* synthetic */ s7 j;

    public i8(s7 s7Var, String str, String str2, w9 w9Var, hc hcVar) {
        this.j = s7Var;
        this.f = str;
        this.g = str2;
        this.h = w9Var;
        this.i = hcVar;
    }

    public final void run() {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            s7 s7Var = this.j;
            o3 o3Var = s7Var.d;
            if (o3Var == null) {
                s7Var.j().f.c("Failed to get conditional properties; not connected to service", this.f, this.g);
            } else {
                arrayList = s9.h0(o3Var.D(this.f, this.g, this.h));
                this.j.G();
            }
        } catch (RemoteException e) {
            this.j.j().f.d("Failed to get conditional properties; remote exception", this.f, this.g, e);
        } catch (Throwable th) {
            this.j.e().M(this.i, arrayList);
            throw th;
        }
        this.j.e().M(this.i, arrayList);
    }
}
