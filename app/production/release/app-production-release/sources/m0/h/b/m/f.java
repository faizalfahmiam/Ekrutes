package m0.h.b.m;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
import m0.g.a.a.c;
import m0.h.a.b.e.d.a;

public final class f implements ServiceConnection {
    @GuardedBy("this")
    public int a = 0;
    public final Messenger b = new Messenger(new a(Looper.getMainLooper(), new i(this)));
    public o c;
    @GuardedBy("this")
    public final Queue<q<?>> d = new ArrayDeque();
    @GuardedBy("this")
    public final SparseArray<q<?>> e = new SparseArray<>();
    public final /* synthetic */ e f;

    public f(e eVar, g gVar) {
        this.f = eVar;
    }

    public final synchronized void a(int i, String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", valueOf.length() != 0 ? "Disconnected: ".concat(valueOf) : new String("Disconnected: "));
        }
        int i2 = this.a;
        if (i2 == 0) {
            throw new IllegalStateException();
        } else if (i2 == 1 || i2 == 2) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.a = 4;
            m0.h.a.b.b.o.a b2 = m0.h.a.b.b.o.a.b();
            Context context = this.f.a;
            Objects.requireNonNull(b2);
            context.unbindService(this);
            p pVar = new p(i, str);
            for (q<?> qVar : this.d) {
                qVar.b(pVar);
            }
            this.d.clear();
            for (int i3 = 0; i3 < this.e.size(); i3++) {
                this.e.valueAt(i3).b(pVar);
            }
            this.e.clear();
        } else if (i2 == 3) {
            this.a = 4;
        } else if (i2 != 4) {
            int i4 = this.a;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown state: ");
            sb.append(i4);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final synchronized boolean b(q<?> qVar) {
        int i = this.a;
        if (i == 0) {
            this.d.add(qVar);
            c.j(this.a == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            m0.h.a.b.b.o.a b2 = m0.h.a.b.b.o.a.b();
            Context context = this.f.a;
            Objects.requireNonNull(b2);
            context.getClass().getName();
            if (!b2.c(context, intent, this, 1)) {
                a(0, "Unable to bind to service");
            } else {
                this.f.b.schedule(new h(this), 30, TimeUnit.SECONDS);
            }
            return true;
        } else if (i == 1) {
            this.d.add(qVar);
            return true;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    int i2 = this.a;
                    StringBuilder sb = new StringBuilder(26);
                    sb.append("Unknown state: ");
                    sb.append(i2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            return false;
        } else {
            this.d.add(qVar);
            this.f.b.execute(new j(this));
            return true;
        }
    }

    public final synchronized void c() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.a = 3;
            m0.h.a.b.b.o.a b2 = m0.h.a.b.b.o.a.b();
            Context context = this.f.a;
            Objects.requireNonNull(b2);
            context.unbindService(this);
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f.b.execute(new k(this, iBinder));
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f.b.execute(new m(this));
    }
}
