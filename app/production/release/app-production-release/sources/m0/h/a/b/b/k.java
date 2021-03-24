package m0.h.a.b.b;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import s0.l.b.a;
import s0.l.b.c;
import s0.l.b.q;

public class k extends c {

    /* renamed from: m0  reason: collision with root package name */
    public Dialog f21m0 = null;

    /* renamed from: n0  reason: collision with root package name */
    public DialogInterface.OnCancelListener f22n0 = null;

    @Override // s0.l.b.c
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f22n0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // s0.l.b.c
    public Dialog u0(Bundle bundle) {
        Dialog dialog = this.f21m0;
        if (dialog == null) {
            this.f0 = false;
        }
        return dialog;
    }

    @Override // s0.l.b.c
    public void w0(q qVar, String str) {
        this.k0 = false;
        this.l0 = true;
        a aVar = new a(qVar);
        aVar.g(0, this, str, 1);
        aVar.c();
    }
}
