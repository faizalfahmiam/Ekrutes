package m0.h.b.q;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m0.h.a.b.b.p.d;
import m0.h.a.b.h.h;
import m0.h.a.b.h.i;
import m0.h.b.m.d1;
import m0.h.b.m.r;
import s0.e.a;

public final class e {
    public static final long i = TimeUnit.HOURS.toSeconds(8);
    public static final /* synthetic */ int j = 0;
    public final FirebaseInstanceId a;
    public final Context b;
    public final r c;
    public final d1 d;
    public final Map<String, ArrayDeque<i<Void>>> e = new a();
    public final ScheduledExecutorService f;
    public boolean g = false;
    public final b0 h;

    public e(FirebaseInstanceId firebaseInstanceId, r rVar, b0 b0Var, d1 d1Var, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.a = firebaseInstanceId;
        this.c = rVar;
        this.h = b0Var;
        this.d = d1Var;
        this.b = context;
        this.f = scheduledExecutorService;
    }

    public static <T> T a(h<T> hVar) {
        try {
            return (T) d.b(hVar, 30, TimeUnit.SECONDS);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            } else if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else {
                throw new IOException(e2);
            }
        } catch (InterruptedException | TimeoutException e3) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e3);
        }
    }

    public static boolean e() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
        }
        return true;
    }

    public final void b(long j2) {
        this.f.schedule(new g(this, this.b, this.c, Math.min(Math.max(30L, j2 << 1), i)), j2, TimeUnit.SECONDS);
        c(true);
    }

    public final synchronized void c(boolean z) {
        this.g = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r4 = r0.b;
        r5 = 65535;
        r6 = r4.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0026, code lost:
        if (r6 == 83) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002a, code lost:
        if (r6 == 85) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0033, code lost:
        if (r4.equals("U") == false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0035, code lost:
        r5 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003d, code lost:
        if (r4.equals("S") == false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003f, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0042, code lost:
        if (r5 == 0) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0044, code lost:
        if (r5 == 1) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004a, code lost:
        if (e() == false) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004c, code lost:
        r4 = java.lang.String.valueOf(r0);
        r6 = new java.lang.StringBuilder(r4.length() + 24);
        r6.append("Unknown topic operation");
        r6.append(r4);
        r6.append(".");
        r4 = r6.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006e, code lost:
        r5 = r0.a;
        r6 = (m0.h.b.m.a) a(r9.a.c());
        a(r9.d.e(r6.d(), r6.a(), r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0091, code lost:
        if (e() == false) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0093, code lost:
        r5 = r0.a;
        r7 = new java.lang.StringBuilder(java.lang.String.valueOf(r5).length() + 35);
        r7.append("Unsubscribe from topic: ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00a9, code lost:
        r7.append(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ad, code lost:
        r5 = r0.a;
        r6 = (m0.h.b.m.a) a(r9.a.c());
        a(r9.d.d(r6.d(), r6.a(), r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00d0, code lost:
        if (e() == false) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00d2, code lost:
        r5 = r0.a;
        r7 = new java.lang.StringBuilder(java.lang.String.valueOf(r5).length() + 31);
        r7.append("Subscribe to topic: ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00e9, code lost:
        r7.append(" succeeded.");
        r4 = r7.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f0, code lost:
        android.util.Log.d("FirebaseMessaging", r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00f4, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ff, code lost:
        if ("SERVICE_NOT_AVAILABLE".equals(r1.getMessage()) != false) goto L_0x0118;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0112, code lost:
        if (r1.getMessage() == null) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0114, code lost:
        r1 = "Topic operation failed without exception message. Will retry Topic operation.";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0117, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0118, code lost:
        r1 = r1.getMessage();
        r5 = new java.lang.StringBuilder(m0.b.a.a.a.b(r1, 53));
        r5.append("Topic operation failed: ");
        r5.append(r1);
        r5.append(". Will retry Topic operation.");
        r1 = r5.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0138, code lost:
        android.util.Log.e("FirebaseMessaging", r1);
        r1 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d() {
        /*
        // Method dump skipped, instructions count: 411
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.b.q.e.d():boolean");
    }
}
