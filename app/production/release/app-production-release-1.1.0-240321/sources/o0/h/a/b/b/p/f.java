package o0.h.a.b.b.p;

import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;

public class f {
    public static String a;
    public static int b;

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0046 A[SYNTHETIC, Splitter:B:19:0x0046] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004d  */
    @javax.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a() {
        /*
            java.lang.String r0 = o0.h.a.b.b.p.f.a
            if (r0 != 0) goto L_0x0052
            int r0 = o0.h.a.b.b.p.f.b
            if (r0 != 0) goto L_0x000e
            int r0 = android.os.Process.myPid()
            o0.h.a.b.b.p.f.b = r0
        L_0x000e:
            int r0 = o0.h.a.b.b.p.f.b
            r1 = 0
            if (r0 > 0) goto L_0x0014
            goto L_0x0050
        L_0x0014:
            r2 = 25
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x004a, all -> 0x0043 }
            r3.<init>(r2)     // Catch:{ IOException -> 0x004a, all -> 0x0043 }
            java.lang.String r2 = "/proc/"
            r3.append(r2)     // Catch:{ IOException -> 0x004a, all -> 0x0043 }
            r3.append(r0)     // Catch:{ IOException -> 0x004a, all -> 0x0043 }
            java.lang.String r0 = "/cmdline"
            r3.append(r0)     // Catch:{ IOException -> 0x004a, all -> 0x0043 }
            java.lang.String r0 = r3.toString()     // Catch:{ IOException -> 0x004a, all -> 0x0043 }
            java.io.BufferedReader r0 = b(r0)     // Catch:{ IOException -> 0x004a, all -> 0x0043 }
            java.lang.String r2 = r0.readLine()     // Catch:{ IOException -> 0x0041, all -> 0x003c }
            java.lang.String r1 = r2.trim()     // Catch:{ IOException -> 0x0041, all -> 0x003c }
            r0.close()     // Catch:{ IOException -> 0x0050 }
            goto L_0x0050
        L_0x003c:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L_0x0044
        L_0x0041:
            goto L_0x004b
        L_0x0043:
            r0 = move-exception
        L_0x0044:
            if (r1 == 0) goto L_0x0049
            r1.close()     // Catch:{ IOException -> 0x0049 }
        L_0x0049:
            throw r0
        L_0x004a:
            r0 = r1
        L_0x004b:
            if (r0 == 0) goto L_0x0050
            r0.close()
        L_0x0050:
            o0.h.a.b.b.p.f.a = r1
        L_0x0052:
            java.lang.String r0 = o0.h.a.b.b.p.f.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.b.p.f.a():java.lang.String");
    }

    public static BufferedReader b(String str) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return new BufferedReader(new FileReader(str));
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
