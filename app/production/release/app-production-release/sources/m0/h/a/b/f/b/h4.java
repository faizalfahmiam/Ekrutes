package m0.h.a.b.f.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class h4 extends BroadcastReceiver {
    public final k9 a;
    public boolean b;
    public boolean c;

    public h4(k9 k9Var) {
        this.a = k9Var;
    }

    public final void a() {
        this.a.J();
        this.a.h().b();
        this.a.h().b();
        if (this.b) {
            this.a.j().n.a("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                this.a.i.a.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.a.j().f.b("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    public void onReceive(Context context, Intent intent) {
        this.a.J();
        String action = intent.getAction();
        this.a.j().n.b("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean u = this.a.D().u();
            if (this.c != u) {
                this.c = u;
                this.a.h().v(new k4(this, u));
                return;
            }
            return;
        }
        this.a.j().i.b("NetworkBroadcastReceiver received unknown action", action);
    }
}
