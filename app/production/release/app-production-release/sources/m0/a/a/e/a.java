package m0.a.a.e;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class a {
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
        if (r8 != null) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0037, code lost:
        if (r8 != null) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003c, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) {
        /*
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch:{ Exception -> 0x0030, all -> 0x002e }
            r6 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x0030, all -> 0x002e }
            if (r8 == 0) goto L_0x002b
            boolean r9 = r8.moveToFirst()     // Catch:{ Exception -> 0x0029 }
            if (r9 == 0) goto L_0x002b
            int r9 = r8.getColumnIndexOrThrow(r0)     // Catch:{ Exception -> 0x0029 }
            java.lang.String r9 = r8.getString(r9)     // Catch:{ Exception -> 0x0029 }
            r8.close()
            return r9
        L_0x0027:
            r9 = move-exception
            goto L_0x003d
        L_0x0029:
            r9 = move-exception
            goto L_0x0032
        L_0x002b:
            if (r8 == 0) goto L_0x003c
            goto L_0x0039
        L_0x002e:
            r9 = move-exception
            goto L_0x003e
        L_0x0030:
            r9 = move-exception
            r8 = r7
        L_0x0032:
            c1.a.a$c r10 = c1.a.a.d     // Catch:{ all -> 0x0027 }
            r10.c(r9)     // Catch:{ all -> 0x0027 }
            if (r8 == 0) goto L_0x003c
        L_0x0039:
            r8.close()
        L_0x003c:
            return r7
        L_0x003d:
            r7 = r8
        L_0x003e:
            if (r7 == 0) goto L_0x0043
            r7.close()
        L_0x0043:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.a.a.e.a.a(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    public static String b(Uri uri, Context context) {
        Cursor query = context.getContentResolver().query(uri, null, null, null, null);
        int columnIndex = query.getColumnIndex("_display_name");
        int columnIndex2 = query.getColumnIndex("_size");
        query.moveToFirst();
        String string = query.getString(columnIndex);
        Long.toString(query.getLong(columnIndex2));
        File file = new File(context.getCacheDir(), string);
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[Math.min(openInputStream.available(), 1048576)];
            while (true) {
                int read = openInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            openInputStream.close();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file.getPath();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0236, code lost:
        if (d(r13) != false) goto L_0x025c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0178, code lost:
        if (r5.createNewFile() == false) goto L_0x0181;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01ce, code lost:
        if (r2 != null) goto L_0x01d0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01df A[SYNTHETIC, Splitter:B:100:0x01df] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01e7 A[Catch:{ IOException -> 0x01e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01c8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(android.content.Context r12, android.net.Uri r13) {
        /*
        // Method dump skipped, instructions count: 638
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.a.a.e.a.c(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static boolean d(Uri uri) {
        return "com.google.android.apps.docs.storage.legacy".equals(uri.getAuthority()) || "com.google.android.apps.docs.storage".equals(uri.getAuthority());
    }
}
