package o0.h.b.q;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.TimeUnit;

public final class f extends BroadcastReceiver {
    public g a;
    public final /* synthetic */ g b;

    public f(g gVar, g gVar2) {
        this.b = gVar;
        this.a = gVar2;
    }

    public final synchronized void onReceive(Context context, Intent intent) {
        g gVar = this.a;
        if (gVar != null) {
            if (gVar.c()) {
                if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                g gVar2 = this.a;
                gVar2.i.f.schedule(gVar2, 0, TimeUnit.SECONDS);
                context.unregisterReceiver(this);
                this.a = null;
            }
        }
    }
}
