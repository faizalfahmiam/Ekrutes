package o0.h.b.m;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;
import o0.h.a.b.b.p.i.a;
import o0.h.a.b.h.h;

public final class e {
    @GuardedBy("MessengerIpcClient.class")
    public static e e;
    public final Context a;
    public final ScheduledExecutorService b;
    @GuardedBy("this")
    public f c = new f(this, null);
    @GuardedBy("this")
    public int d = 1;

    public e(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized e b(Context context) {
        e eVar;
        synchronized (e.class) {
            if (e == null) {
                e = new e(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new a("MessengerIpcClient"))));
            }
            eVar = e;
        }
        return eVar;
    }

    public final synchronized <T> h<T> a(q<T> qVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(qVar);
            StringBuilder sb = new StringBuilder(valueOf.length() + 9);
            sb.append("Queueing ");
            sb.append(valueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.c.b(qVar)) {
            f fVar = new f(this, null);
            this.c = fVar;
            fVar.b(qVar);
        }
        return qVar.b.a;
    }
}
