package o0.h.b.m;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import java.util.concurrent.ExecutionException;
import javax.annotation.concurrent.GuardedBy;
import o0.h.a.b.b.p.d;
import o0.h.a.b.h.i;
import u0.e.h;

public final class x {
    public static int g;
    public static PendingIntent h;
    @GuardedBy("responseCallbacks")
    public final h<String, i<Bundle>> a = new h<>();
    public final Context b;
    public final r c;
    public Messenger d;
    public Messenger e;
    public t0 f;

    public x(Context context, r rVar) {
        this.b = context;
        this.c = rVar;
        this.d = new Messenger(new z(this, Looper.getMainLooper()));
    }

    public final Bundle a(Bundle bundle) {
        int i;
        if (this.c.e() < 12000000) {
            return c(bundle);
        }
        e b2 = e.b(this.b);
        synchronized (b2) {
            i = b2.d;
            b2.d = i + 1;
        }
        try {
            return (Bundle) d.a(b2.a(new s(i, bundle)));
        } catch (InterruptedException | ExecutionException e2) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(e2);
                StringBuilder sb = new StringBuilder(valueOf.length() + 22);
                sb.append("Error making request: ");
                sb.append(valueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            if (!(e2.getCause() instanceof p) || ((p) e2.getCause()).f != 4) {
                return null;
            }
            return c(bundle);
        }
    }

    public final void b(String str, Bundle bundle) {
        synchronized (this.a) {
            i<Bundle> remove = this.a.remove(str);
            if (remove == null) {
                String valueOf = String.valueOf(str);
                Log.w("FirebaseInstanceId", valueOf.length() != 0 ? "Missing callback for ".concat(valueOf) : new String("Missing callback for "));
                return;
            }
            remove.a.p(bundle);
        }
    }

    public final Bundle c(Bundle bundle) {
        Bundle d2 = d(bundle);
        if (d2 == null || !d2.containsKey("google.messenger")) {
            return d2;
        }
        Bundle d3 = d(bundle);
        if (d3 == null || !d3.containsKey("google.messenger")) {
            return d3;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x0109 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle d(android.os.Bundle r9) {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.m.x.d(android.os.Bundle):android.os.Bundle");
    }
}
