package m0.h.a.b.f.b;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class f8 implements Runnable {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ w9 j;
    public final /* synthetic */ s7 k;

    public f8(s7 s7Var, AtomicReference atomicReference, String str, String str2, String str3, w9 w9Var) {
        this.k = s7Var;
        this.f = atomicReference;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = w9Var;
    }

    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        List<fa> C;
        synchronized (this.f) {
            try {
                s7 s7Var = this.k;
                o3 o3Var = s7Var.d;
                if (o3Var == null) {
                    s7Var.j().f.d("(legacy) Failed to get conditional properties; not connected to service", w3.s(this.g), this.h, this.i);
                    this.f.set(Collections.emptyList());
                    this.f.notify();
                    return;
                }
                if (TextUtils.isEmpty(this.g)) {
                    atomicReference2 = this.f;
                    C = o3Var.D(this.h, this.i, this.j);
                } else {
                    atomicReference2 = this.f;
                    C = o3Var.C(this.g, this.h, this.i);
                }
                atomicReference2.set(C);
                this.k.G();
                atomicReference = this.f;
                atomicReference.notify();
            } catch (RemoteException e) {
                this.k.j().f.d("(legacy) Failed to get conditional properties; remote exception", w3.s(this.g), this.h, e);
                this.f.set(Collections.emptyList());
                atomicReference = this.f;
            } catch (Throwable th) {
                this.f.notify();
                throw th;
            }
        }
    }
}
