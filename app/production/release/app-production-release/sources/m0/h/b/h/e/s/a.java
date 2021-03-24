package m0.h.b.h.e.s;

import android.content.Context;

public class a {
    public final Context a;

    public a(Context context) {
        this.a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004c A[Catch:{ all -> 0x0055 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject a() {
        /*
            r7 = this;
            m0.h.b.h.e.b r0 = m0.h.b.h.e.b.a
            java.lang.String r1 = "Error while closing settings cache file."
            java.lang.String r2 = "Reading cached settings..."
            r0.b(r2)
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            m0.h.b.h.e.o.h r4 = new m0.h.b.h.e.o.h     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            android.content.Context r5 = r7.a     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            r4.<init>(r5)     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            java.io.File r4 = r4.a()     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            java.lang.String r5 = "com.crashlytics.settings.json"
            r3.<init>(r4, r5)     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            boolean r4 = r3.exists()     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            if (r4 == 0) goto L_0x0034
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            r4.<init>(r3)     // Catch:{ Exception -> 0x0041, all -> 0x003f }
            java.lang.String r3 = m0.h.b.h.e.k.g.u(r4)     // Catch:{ Exception -> 0x0032 }
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x0032 }
            r5.<init>(r3)     // Catch:{ Exception -> 0x0032 }
            r2 = r4
            goto L_0x003a
        L_0x0032:
            r3 = move-exception
            goto L_0x0043
        L_0x0034:
            java.lang.String r3 = "No cached settings found."
            r0.b(r3)
            r5 = r2
        L_0x003a:
            m0.h.b.h.e.k.g.c(r2, r1)
            r2 = r5
            goto L_0x0054
        L_0x003f:
            r0 = move-exception
            goto L_0x0057
        L_0x0041:
            r3 = move-exception
            r4 = r2
        L_0x0043:
            java.lang.String r5 = "Failed to fetch cached settings"
            r6 = 6
            boolean r0 = r0.a(r6)     // Catch:{ all -> 0x0055 }
            if (r0 == 0) goto L_0x0051
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.e(r0, r5, r3)     // Catch:{ all -> 0x0055 }
        L_0x0051:
            m0.h.b.h.e.k.g.c(r4, r1)
        L_0x0054:
            return r2
        L_0x0055:
            r0 = move-exception
            r2 = r4
        L_0x0057:
            m0.h.b.h.e.k.g.c(r2, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.b.h.e.s.a.a():org.json.JSONObject");
    }
}
