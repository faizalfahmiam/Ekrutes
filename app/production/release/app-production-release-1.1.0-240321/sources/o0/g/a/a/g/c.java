package o0.g.a.a.g;

public final class c {
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r8 != null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003e, code lost:
        if (r8 != null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0040, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0043, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) {
        /*
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch:{ Exception -> 0x003d, all -> 0x0035 }
            if (r9 == 0) goto L_0x0031
            r6 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x003d, all -> 0x0035 }
            if (r8 == 0) goto L_0x002e
            boolean r9 = r8.moveToFirst()     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            if (r9 == 0) goto L_0x002e
            int r9 = r8.getColumnIndexOrThrow(r0)     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            java.lang.String r9 = r8.getString(r9)     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            r8.close()
            return r9
        L_0x0029:
            r9 = move-exception
            r7 = r8
            goto L_0x0037
        L_0x002c:
            goto L_0x003e
        L_0x002e:
            if (r8 == 0) goto L_0x0043
            goto L_0x0040
        L_0x0031:
            p0.z.c.i.e()
            throw r7
        L_0x0035:
            r8 = move-exception
            r9 = r8
        L_0x0037:
            if (r7 == 0) goto L_0x003c
            r7.close()
        L_0x003c:
            throw r9
        L_0x003d:
            r8 = r7
        L_0x003e:
            if (r8 == 0) goto L_0x0043
        L_0x0040:
            r8.close()
        L_0x0043:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.a.a.g.c.a(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002e, code lost:
        if (r1 != false) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String b(android.net.Uri r7) {
        /*
            java.lang.String r0 = "."
            r1 = 1
            r2 = 0
            r3 = 0
            java.lang.String r7 = r7.getPath()     // Catch:{ Exception -> 0x0023 }
            if (r7 == 0) goto L_0x0024
            r4 = 6
            int r5 = p0.d0.g.p(r7, r0, r3, r3, r4)     // Catch:{ Exception -> 0x0023 }
            r6 = -1
            if (r5 == r6) goto L_0x0024
            int r0 = p0.d0.g.p(r7, r0, r3, r3, r4)     // Catch:{ Exception -> 0x0023 }
            int r0 = r0 + r1
            java.lang.String r7 = r7.substring(r0)     // Catch:{ Exception -> 0x0023 }
            java.lang.String r0 = "(this as java.lang.String).substring(startIndex)"
            p0.z.c.i.b(r7, r0)     // Catch:{ Exception -> 0x0023 }
            r2 = r7
            goto L_0x0024
        L_0x0023:
        L_0x0024:
            if (r2 == 0) goto L_0x0030
            int r7 = r2.length()
            if (r7 != 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r1 = 0
        L_0x002e:
            if (r1 == 0) goto L_0x0032
        L_0x0030:
            java.lang.String r2 = "jpg"
        L_0x0032:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r0 = 46
            r7.append(r0)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.a.a.g.c.b(android.net.Uri):java.lang.String");
    }
}
