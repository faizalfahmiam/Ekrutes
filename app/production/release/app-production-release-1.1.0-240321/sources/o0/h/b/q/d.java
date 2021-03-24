package o0.h.b.q;

import android.content.Context;
import com.google.firebase.iid.FirebaseInstanceId;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import o0.h.b.m.d1;
import o0.h.b.m.r;

public final /* synthetic */ class d implements Callable {
    public final Context f;
    public final ScheduledExecutorService g;
    public final FirebaseInstanceId h;
    public final r i;
    public final d1 j;

    public d(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseInstanceId firebaseInstanceId, r rVar, d1 d1Var) {
        this.f = context;
        this.g = scheduledExecutorService;
        this.h = firebaseInstanceId;
        this.i = rVar;
        this.j = d1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        b0 b0Var;
        Context context = this.f;
        ScheduledExecutorService scheduledExecutorService = this.g;
        FirebaseInstanceId firebaseInstanceId = this.h;
        r rVar = this.i;
        d1 d1Var = this.j;
        synchronized (b0.class) {
            b0Var = null;
            WeakReference<b0> weakReference = b0.d;
            if (weakReference != null) {
                b0Var = weakReference.get();
            }
            if (b0Var == null) {
                b0 b0Var2 = new b0(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledExecutorService);
                synchronized (b0Var2) {
                    b0Var2.b = a0.a(b0Var2.a, "topic_operation_queue", ",", b0Var2.c);
                }
                b0.d = new WeakReference<>(b0Var2);
                b0Var = b0Var2;
            }
        }
        return new e(firebaseInstanceId, rVar, b0Var, d1Var, context, scheduledExecutorService);
    }
}
