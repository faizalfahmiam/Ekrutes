package o0.h.b.m;

import android.content.BroadcastReceiver;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import o0.h.a.b.h.c;
import o0.h.a.b.h.h;

public final /* synthetic */ class b1 implements c {
    public final boolean a;
    public final BroadcastReceiver.PendingResult b;

    public b1(boolean z, BroadcastReceiver.PendingResult pendingResult) {
        this.a = z;
        this.b = pendingResult;
    }

    @Override // o0.h.a.b.h.c
    public final void a(h hVar) {
        boolean z = this.a;
        BroadcastReceiver.PendingResult pendingResult = this.b;
        int i = FirebaseInstanceIdReceiver.d;
        if (z) {
            pendingResult.setResultCode(hVar.m() ? ((Integer) hVar.i()).intValue() : 500);
        }
        pendingResult.finish();
    }
}
