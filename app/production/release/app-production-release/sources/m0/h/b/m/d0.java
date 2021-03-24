package m0.h.b.m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import javax.annotation.Nullable;

public final class d0 extends BroadcastReceiver {
    @Nullable
    public e0 a;

    public d0(e0 e0Var) {
        this.a = e0Var;
    }

    public final void a() {
        if (FirebaseInstanceId.m()) {
            Log.d("FirebaseInstanceId", "Connectivity change received registered");
        }
        this.a.a().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public final void onReceive(Context context, Intent intent) {
        e0 e0Var = this.a;
        if (e0Var != null && e0Var.b()) {
            if (FirebaseInstanceId.m()) {
                Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
            }
            FirebaseInstanceId.g(this.a, 0);
            this.a.a().unregisterReceiver(this);
            this.a = null;
        }
    }
}
