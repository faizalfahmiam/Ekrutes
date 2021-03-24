package o0.h.a.b.f.b;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import o0.h.a.b.e.e.e2;
import o0.h.a.b.e.e.r3;

public final class r4 implements ServiceConnection {
    public final String a;
    public final /* synthetic */ s4 b;

    public r4(s4 s4Var, String str) {
        this.b = s4Var;
        this.a = str;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.b.a.j().i.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i = o0.h.a.b.e.e.r4.a;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            e2 r3Var = queryLocalInterface instanceof e2 ? (e2) queryLocalInterface : new r3(iBinder);
            if (r3Var == null) {
                this.b.a.j().i.a("Install Referrer Service implementation was not found");
                return;
            }
            this.b.a.j().n.a("Install Referrer Service connected");
            this.b.a.h().v(new u4(this, r3Var, this));
        } catch (Exception e) {
            this.b.a.j().i.b("Exception occurred while calling Install Referrer API", e);
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        this.b.a.j().n.a("Install Referrer Service disconnected");
    }
}
