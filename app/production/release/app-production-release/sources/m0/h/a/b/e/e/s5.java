package m0.h.a.b.e.e;

import android.annotation.TargetApi;
import java.lang.reflect.Method;

@TargetApi(24)
public final class s5 {
    public static final Method a;
    public static final Method b;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    static {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "JobSchedulerCompat"
            r3 = 6
            r4 = 0
            r5 = 24
            if (r0 < r5) goto L_0x0034
            java.lang.Class<android.app.job.JobScheduler> r6 = android.app.job.JobScheduler.class
            java.lang.String r7 = "scheduleAsPackage"
            r8 = 4
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ NoSuchMethodException -> 0x0028 }
            r9 = 0
            java.lang.Class<android.app.job.JobInfo> r10 = android.app.job.JobInfo.class
            r8[r9] = r10     // Catch:{ NoSuchMethodException -> 0x0028 }
            r9 = 1
            r8[r9] = r1     // Catch:{ NoSuchMethodException -> 0x0028 }
            r9 = 2
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ NoSuchMethodException -> 0x0028 }
            r8[r9] = r10     // Catch:{ NoSuchMethodException -> 0x0028 }
            r9 = 3
            r8[r9] = r1     // Catch:{ NoSuchMethodException -> 0x0028 }
            java.lang.reflect.Method r1 = r6.getDeclaredMethod(r7, r8)     // Catch:{ NoSuchMethodException -> 0x0028 }
            goto L_0x0035
        L_0x0028:
            boolean r1 = android.util.Log.isLoggable(r2, r3)
            if (r1 == 0) goto L_0x0034
            java.lang.String r1 = "No scheduleAsPackage method available, falling back to schedule"
            android.util.Log.e(r2, r1)
        L_0x0034:
            r1 = r4
        L_0x0035:
            m0.h.a.b.e.e.s5.a = r1
            if (r0 < r5) goto L_0x004e
            java.lang.Class<android.os.UserHandle> r0 = android.os.UserHandle.class
            java.lang.String r1 = "myUserId"
            java.lang.reflect.Method r4 = r0.getDeclaredMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x0042 }
            goto L_0x004e
        L_0x0042:
            boolean r0 = android.util.Log.isLoggable(r2, r3)
            if (r0 == 0) goto L_0x004e
            java.lang.String r0 = "No myUserId method available"
            android.util.Log.e(r2, r0)
        L_0x004e:
            m0.h.a.b.e.e.s5.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.e.e.s5.<clinit>():void");
    }
}
