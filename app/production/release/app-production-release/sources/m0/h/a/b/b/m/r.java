package m0.h.a.b.b.m;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;
import java.util.Objects;
import javax.annotation.concurrent.GuardedBy;
import m0.g.a.a.c;
import m0.h.a.b.b.m.b;
import m0.h.a.b.b.m.f;
import m0.h.a.b.b.o.a;
import m0.h.a.b.e.c.d;

public final class r extends f implements Handler.Callback {
    @GuardedBy("mConnectionStatus")
    public final HashMap<f.a, s> c = new HashMap<>();
    public final Context d;
    public final Handler e;
    public final a f;
    public final long g;
    public final long h;

    public r(Context context) {
        this.d = context.getApplicationContext();
        this.e = new d(context.getMainLooper(), this);
        this.f = a.b();
        this.g = 5000;
        this.h = 300000;
    }

    @Override // m0.h.a.b.b.m.f
    public final boolean b(f.a aVar, ServiceConnection serviceConnection, String str) {
        boolean z;
        c.i(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.c) {
            s sVar = this.c.get(aVar);
            if (sVar == null) {
                sVar = new s(this, aVar);
                aVar.a();
                sVar.a.add(serviceConnection);
                sVar.a(str);
                this.c.put(aVar, sVar);
            } else {
                this.e.removeMessages(0, aVar);
                if (!sVar.a.contains(serviceConnection)) {
                    a aVar2 = sVar.g.f;
                    sVar.e.a();
                    sVar.a.add(serviceConnection);
                    int i = sVar.b;
                    if (i == 1) {
                        ((b.i) serviceConnection).onServiceConnected(sVar.f, sVar.d);
                    } else if (i == 2) {
                        sVar.a(str);
                    }
                } else {
                    String valueOf = String.valueOf(aVar);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
            }
            z = sVar.c;
        }
        return z;
    }

    @Override // m0.h.a.b.b.m.f
    public final void c(f.a aVar, ServiceConnection serviceConnection, String str) {
        c.i(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.c) {
            s sVar = this.c.get(aVar);
            if (sVar == null) {
                String valueOf = String.valueOf(aVar);
                StringBuilder sb = new StringBuilder(valueOf.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (sVar.a.contains(serviceConnection)) {
                a aVar2 = sVar.g.f;
                sVar.a.remove(serviceConnection);
                if (sVar.a.isEmpty()) {
                    this.e.sendMessageDelayed(this.e.obtainMessage(0, aVar), this.g);
                }
            } else {
                String valueOf2 = String.valueOf(aVar);
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(valueOf2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.c) {
                f.a aVar = (f.a) message.obj;
                s sVar = this.c.get(aVar);
                if (sVar != null && sVar.a.isEmpty()) {
                    if (sVar.c) {
                        sVar.g.e.removeMessages(1, sVar.e);
                        r rVar = sVar.g;
                        a aVar2 = rVar.f;
                        Context context = rVar.d;
                        Objects.requireNonNull(aVar2);
                        context.unbindService(sVar);
                        sVar.c = false;
                        sVar.b = 2;
                    }
                    this.c.remove(aVar);
                }
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            synchronized (this.c) {
                f.a aVar3 = (f.a) message.obj;
                s sVar2 = this.c.get(aVar3);
                if (sVar2 != null && sVar2.b == 3) {
                    String valueOf = String.valueOf(aVar3);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = sVar2.f;
                    if (componentName == null) {
                        Objects.requireNonNull(aVar3);
                        componentName = null;
                    }
                    if (componentName == null) {
                        componentName = new ComponentName(aVar3.b, "unknown");
                    }
                    sVar2.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
    }
}
