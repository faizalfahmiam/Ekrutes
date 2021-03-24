package o0.h.a.b.b;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import u0.l.b.a;
import u0.l.b.c;
import u0.l.b.q;

public class k extends c {
    public Dialog m0 = null;
    public DialogInterface.OnCancelListener n0 = null;

    @Override // u0.l.b.c
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.n0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // u0.l.b.c
    public Dialog u0(Bundle bundle) {
        Dialog dialog = this.m0;
        if (dialog == null) {
            this.f0 = false;
        }
        return dialog;
    }

    @Override // u0.l.b.c
    public void w0(q qVar, String str) {
        this.k0 = false;
        this.l0 = true;
        a aVar = new a(qVar);
        aVar.g(0, this, str, 1);
        aVar.c();
    }
}
