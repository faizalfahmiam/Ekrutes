package o0.h.b.m;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
import o0.h.a.b.b.p.d;
import o0.h.a.b.h.e0;
import o0.h.a.b.h.h;
import o0.h.a.b.h.t;

public final class c implements c0 {
    public static final Object c = new Object();
    @GuardedBy("lock")
    public static j0 d;
    public final Context a;
    public final ExecutorService b;

    public c(Context context, ExecutorService executorService) {
        this.a = context;
        this.b = executorService;
    }

    public static h<Integer> b(Context context, Intent intent) {
        j0 j0Var;
        e0<TResult> e0Var;
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Binding to service");
        }
        synchronized (c) {
            if (d == null) {
                d = new j0(context, "com.google.firebase.MESSAGING_EVENT");
            }
            j0Var = d;
        }
        synchronized (j0Var) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "new intent queued in the bind-strategy delivery");
            }
            i0 i0Var = new i0(intent);
            ScheduledExecutorService scheduledExecutorService = j0Var.c;
            ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new l0(i0Var), 9000, TimeUnit.MILLISECONDS);
            e0<TResult> e0Var2 = i0Var.b.a;
            e0Var2.b.b(new t(scheduledExecutorService, new k0(schedule)));
            e0Var2.r();
            j0Var.d.add(i0Var);
            j0Var.a();
            e0Var = i0Var.b.a;
        }
        int i = r0.a;
        return e0Var.f(q0.a, p0.a);
    }

    @Override // o0.h.b.m.c0
    public final h<Integer> a(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = this.a;
        boolean z2 = d.e() && context.getApplicationInfo().targetSdkVersion >= 26;
        if ((intent.getFlags() & 268435456) != 0) {
            z = true;
        }
        return (!z2 || z) ? d.c(this.b, new n0(context, intent)).g(this.b, new m0(context, intent)) : b(context, intent);
    }
}
