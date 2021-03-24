package o0.h.a.b.f.b;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class h8 implements Runnable {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ w9 k;
    public final /* synthetic */ s7 l;

    public h8(s7 s7Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z, w9 w9Var) {
        this.l = s7Var;
        this.f = atomicReference;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = z;
        this.k = w9Var;
    }

    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        List<r9> q;
        synchronized (this.f) {
            try {
                s7 s7Var = this.l;
                o3 o3Var = s7Var.d;
                if (o3Var == null) {
                    s7Var.j().f.d("(legacy) Failed to get user properties; not connected to service", w3.s(this.g), this.h, this.i);
                    this.f.set(Collections.emptyList());
                    this.f.notify();
                    return;
                }
                if (TextUtils.isEmpty(this.g)) {
                    atomicReference2 = this.f;
                    q = o3Var.g(this.h, this.i, this.j, this.k);
                } else {
                    atomicReference2 = this.f;
                    q = o3Var.q(this.g, this.h, this.i, this.j);
                }
                atomicReference2.set(q);
                this.l.G();
                atomicReference = this.f;
                atomicReference.notify();
            } catch (RemoteException e) {
                this.l.j().f.d("(legacy) Failed to get user properties; remote exception", w3.s(this.g), this.h, e);
                this.f.set(Collections.emptyList());
                atomicReference = this.f;
            } catch (Throwable th) {
                this.f.notify();
                throw th;
            }
        }
    }
}
