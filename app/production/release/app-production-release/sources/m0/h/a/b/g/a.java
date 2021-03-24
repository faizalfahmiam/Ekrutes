package m0.h.a.b.g;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.WorkSource;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.ThreadSafe;
import m0.g.a.a.c;
import m0.h.a.b.b.p.g;
import m0.h.a.b.b.p.h;
import m0.h.a.b.b.q.b;

@ThreadSafe
public class a {
    public static ScheduledExecutorService k;
    public final Object a;
    public final PowerManager.WakeLock b;
    public WorkSource c;
    public final int d;
    public final String e;
    public final Context f;
    public boolean g;
    public final Map<String, Integer[]> h;
    public int i;
    public AtomicInteger j;

    public a(Context context, int i2, String str) {
        m0.h.a.b.b.n.a aVar;
        String str2;
        String str3;
        String str4;
        WorkSource workSource = null;
        String packageName = context == null ? null : context.getPackageName();
        this.a = this;
        this.g = true;
        this.h = new HashMap();
        Collections.synchronizedSet(new HashSet());
        this.j = new AtomicInteger(0);
        c.i(context, "WakeLock: context must not be null");
        c.f(str, "WakeLock: wakeLockName must not be empty");
        this.d = i2;
        this.f = context.getApplicationContext();
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            this.e = str.length() != 0 ? "*gcore*:".concat(str) : new String("*gcore*:");
        } else {
            this.e = str;
        }
        this.b = ((PowerManager) context.getSystemService("power")).newWakeLock(i2, str);
        if (h.a(context)) {
            packageName = g.a(packageName) ? context.getPackageName() : packageName;
            if (!(context.getPackageManager() == null || packageName == null)) {
                try {
                    ApplicationInfo applicationInfo = b.a(context).a.getPackageManager().getApplicationInfo(packageName, 0);
                    if (applicationInfo == null) {
                        str4 = "Could not get applicationInfo from package: ";
                        if (packageName.length() == 0) {
                            new String(str4);
                            str2 = str3;
                            Log.e("WorkSourceUtil", str2);
                        }
                        str2 = str4.concat(packageName);
                        Log.e("WorkSourceUtil", str2);
                    } else {
                        int i3 = applicationInfo.uid;
                        workSource = new WorkSource();
                        Method method = h.b;
                        if (method != null) {
                            try {
                                method.invoke(workSource, Integer.valueOf(i3), packageName);
                            } catch (Exception e2) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                            }
                        } else {
                            Method method2 = h.a;
                            if (method2 != null) {
                                method2.invoke(workSource, Integer.valueOf(i3));
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    str4 = "Could not find package: ";
                    str3 = packageName.length() == 0 ? new String(str4) : str3;
                }
            }
            this.c = workSource;
            if (workSource != null && h.a(this.f)) {
                WorkSource workSource2 = this.c;
                if (workSource2 != null) {
                    workSource2.add(workSource);
                } else {
                    this.c = workSource;
                }
                try {
                    this.b.setWorkSource(this.c);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e3) {
                    Log.wtf("WakeLock", e3.toString());
                }
            }
        }
        if (k == null) {
            synchronized (c.class) {
                if (c.a == null) {
                    c.a = new m0.h.a.b.b.n.b();
                }
                aVar = c.a;
            }
            Objects.requireNonNull((m0.h.a.b.b.n.b) aVar);
            k = Executors.newSingleThreadScheduledExecutor();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (r3 == false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005f, code lost:
        if (r13.i == 0) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0061, code lost:
        m0.h.a.b.b.o.c.a(r13.f, m0.g.a.a.c.v(r13.b, null), 7, r13.e, null, null, r13.d, c(), r14);
        r13.i++;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(long r14) {
        /*
        // Method dump skipped, instructions count: 154
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.g.a.a(long):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0051, code lost:
        if (r4 == false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0059, code lost:
        if (r14.i == 1) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        m0.h.a.b.b.o.c.a(r14.f, m0.g.a.a.c.v(r14.b, null), 8, r14.e, null, null, r14.d, c(), 0);
        r14.i--;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b() {
        /*
        // Method dump skipped, instructions count: 129
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.g.a.b():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0053 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.lang.String> c() {
        /*
            r10 = this;
            android.os.WorkSource r0 = r10.c
            java.lang.reflect.Method r1 = m0.h.a.b.b.p.h.a
            java.lang.String r1 = "Unable to assign blame through WorkSource"
            java.lang.String r2 = "WorkSourceUtil"
            r3 = 0
            if (r0 != 0) goto L_0x000c
            goto L_0x0021
        L_0x000c:
            java.lang.reflect.Method r4 = m0.h.a.b.b.p.h.c
            if (r4 == 0) goto L_0x0021
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x001d }
            java.lang.Object r4 = r4.invoke(r0, r5)     // Catch:{ Exception -> 0x001d }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ Exception -> 0x001d }
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x001d }
            goto L_0x0022
        L_0x001d:
            r4 = move-exception
            android.util.Log.wtf(r2, r1, r4)
        L_0x0021:
            r4 = 0
        L_0x0022:
            if (r4 != 0) goto L_0x0029
            java.util.List r0 = java.util.Collections.emptyList()
            goto L_0x0057
        L_0x0029:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
        L_0x002f:
            if (r6 >= r4) goto L_0x0056
            java.lang.reflect.Method r7 = m0.h.a.b.b.p.h.d
            if (r7 == 0) goto L_0x0049
            r8 = 1
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x0045 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x0045 }
            r8[r3] = r9     // Catch:{ Exception -> 0x0045 }
            java.lang.Object r7 = r7.invoke(r0, r8)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0045 }
            goto L_0x004a
        L_0x0045:
            r7 = move-exception
            android.util.Log.wtf(r2, r1, r7)
        L_0x0049:
            r7 = 0
        L_0x004a:
            boolean r8 = m0.h.a.b.b.p.g.a(r7)
            if (r8 != 0) goto L_0x0053
            r5.add(r7)
        L_0x0053:
            int r6 = r6 + 1
            goto L_0x002f
        L_0x0056:
            r0 = r5
        L_0x0057:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.g.a.c():java.util.List");
    }

    public final void d() {
        if (this.b.isHeld()) {
            try {
                this.b.release();
            } catch (RuntimeException e2) {
                if (e2.getClass().equals(RuntimeException.class)) {
                    Log.e("WakeLock", String.valueOf(this.e).concat(" was already released!"), e2);
                } else {
                    throw e2;
                }
            }
            this.b.isHeld();
        }
    }
}
