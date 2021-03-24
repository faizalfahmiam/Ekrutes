package o0.h.a.b.b.m;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import o0.h.a.b.b.m.f;
import o0.h.a.b.b.o.a;

public final class s implements ServiceConnection {
    public final Set<ServiceConnection> a = new HashSet();
    public int b = 2;
    public boolean c;
    public IBinder d;
    public final f.a e;
    public ComponentName f;
    public final /* synthetic */ r g;

    public s(r rVar, f.a aVar) {
        this.g = rVar;
        this.e = aVar;
    }

    public final void a(String str) {
        this.b = 3;
        r rVar = this.g;
        boolean c2 = rVar.f.c(rVar.d, this.e.a(), this, this.e.c);
        this.c = c2;
        if (c2) {
            Message obtainMessage = this.g.e.obtainMessage(1, this.e);
            r rVar2 = this.g;
            rVar2.e.sendMessageDelayed(obtainMessage, rVar2.h);
            return;
        }
        this.b = 2;
        try {
            r rVar3 = this.g;
            a aVar = rVar3.f;
            Context context = rVar3.d;
            Objects.requireNonNull(aVar);
            context.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.c) {
            this.g.e.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.b = 1;
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.c) {
            this.g.e.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = 2;
        }
    }
}
