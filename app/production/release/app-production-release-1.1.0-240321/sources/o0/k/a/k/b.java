package o0.k.a.k;

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.yalantis.ucrop.UCropActivity;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import o0.k.a.j.c;
import o0.k.a.m.c;

public class b extends AsyncTask<Void, Void, a> {
    public final Context a;
    public Uri b;
    public Uri c;
    public final int d;
    public final int e;
    public final o0.k.a.i.b f;

    public static class a {
        public Bitmap a;
        public c b;
        public Exception c;

        public a(Bitmap bitmap, c cVar) {
            this.a = bitmap;
            this.b = cVar;
        }

        public a(Exception exc) {
            this.c = exc;
        }
    }

    public b(Context context, Uri uri, Uri uri2, int i, int i2, o0.k.a.i.b bVar) {
        this.a = context;
        this.b = uri;
        this.c = uri2;
        this.d = i;
        this.e = i2;
        this.f = bVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:12|13|14|15|16|18) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0039 */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0052 A[SYNTHETIC, Splitter:B:27:0x0052] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0057 A[SYNTHETIC, Splitter:B:31:0x0057] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.net.Uri r4, android.net.Uri r5) {
        /*
            r3 = this;
            java.lang.String r0 = "BitmapWorkerTask"
            java.lang.String r1 = "copyFile"
            android.util.Log.d(r0, r1)
            java.lang.String r0 = "Output Uri is null - cannot copy image"
            java.util.Objects.requireNonNull(r5, r0)
            r0 = 0
            android.content.Context r1 = r3.a     // Catch:{ all -> 0x004e }
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch:{ all -> 0x004e }
            java.io.InputStream r4 = r1.openInputStream(r4)     // Catch:{ all -> 0x004e }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ all -> 0x004c }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x004c }
            java.lang.String r5 = r5.getPath()     // Catch:{ all -> 0x004c }
            r2.<init>(r5)     // Catch:{ all -> 0x004c }
            r1.<init>(r2)     // Catch:{ all -> 0x004c }
            if (r4 == 0) goto L_0x0044
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch:{ all -> 0x0041 }
        L_0x002b:
            int r0 = r4.read(r5)     // Catch:{ all -> 0x0041 }
            if (r0 <= 0) goto L_0x0036
            r2 = 0
            r1.write(r5, r2, r0)     // Catch:{ all -> 0x0041 }
            goto L_0x002b
        L_0x0036:
            r1.close()     // Catch:{ IOException -> 0x0039 }
        L_0x0039:
            r4.close()     // Catch:{ IOException -> 0x003c }
        L_0x003c:
            android.net.Uri r4 = r3.c
            r3.b = r4
            return
        L_0x0041:
            r5 = move-exception
            r0 = r1
            goto L_0x0050
        L_0x0044:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "InputStream for given input Uri is null"
            r5.<init>(r0)
            throw r5
        L_0x004c:
            r5 = move-exception
            goto L_0x0050
        L_0x004e:
            r5 = move-exception
            r4 = r0
        L_0x0050:
            if (r0 == 0) goto L_0x0055
            r0.close()     // Catch:{ IOException -> 0x0055 }
        L_0x0055:
            if (r4 == 0) goto L_0x005a
            r4.close()     // Catch:{ IOException -> 0x005a }
        L_0x005a:
            android.net.Uri r4 = r3.c
            r3.b = r4
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.k.a.k.b.a(android.net.Uri, android.net.Uri):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0075 A[SYNTHETIC, Splitter:B:33:0x0075] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.net.Uri r6, android.net.Uri r7) {
        /*
        // Method dump skipped, instructions count: 146
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.k.a.k.b.b(android.net.Uri, android.net.Uri):void");
    }

    public final void c() {
        String scheme = this.b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if ("http".equals(scheme) || "https".equals(scheme)) {
            try {
                b(this.b, this.c);
            } catch (IOException | NullPointerException e2) {
                Log.e("BitmapWorkerTask", "Downloading failed", e2);
                throw e2;
            }
        } else if ("content".equals(scheme)) {
            String str = null;
            str = null;
            str = null;
            str = null;
            Uri uri = null;
            str = null;
            str = null;
            if (u0.h.c.a.a(this.a, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                Context context = this.a;
                Uri uri2 = this.b;
                if (DocumentsContract.isDocumentUri(context, uri2)) {
                    if ("com.android.externalstorage.documents".equals(uri2.getAuthority())) {
                        String[] split = DocumentsContract.getDocumentId(uri2).split(":");
                        if ("primary".equalsIgnoreCase(split[0])) {
                            str = Environment.getExternalStorageDirectory() + "/" + split[1];
                        }
                    } else if ("com.android.providers.downloads.documents".equals(uri2.getAuthority())) {
                        String documentId = DocumentsContract.getDocumentId(uri2);
                        if (!TextUtils.isEmpty(documentId)) {
                            try {
                                str = o0.k.a.a.B0(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
                            } catch (NumberFormatException e3) {
                                Log.i("FileUtils", e3.getMessage());
                            }
                        }
                    } else if ("com.android.providers.media.documents".equals(uri2.getAuthority())) {
                        String[] split2 = DocumentsContract.getDocumentId(uri2).split(":");
                        String str2 = split2[0];
                        if ("image".equals(str2)) {
                            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        } else if ("video".equals(str2)) {
                            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else if ("audio".equals(str2)) {
                            uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        }
                        str = o0.k.a.a.B0(context, uri, "_id=?", new String[]{split2[1]});
                    }
                } else if ("content".equalsIgnoreCase(uri2.getScheme())) {
                    str = "com.google.android.apps.photos.content".equals(uri2.getAuthority()) ? uri2.getLastPathSegment() : o0.k.a.a.B0(context, uri2, null, null);
                } else if ("file".equalsIgnoreCase(uri2.getScheme())) {
                    str = uri2.getPath();
                }
            }
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                try {
                    a(this.b, this.c);
                } catch (IOException | NullPointerException e4) {
                    Log.e("BitmapWorkerTask", "Copying failed", e4);
                    throw e4;
                }
            } else {
                this.b = Uri.fromFile(new File(str));
            }
        } else if (!"file".equals(scheme)) {
            Log.e("BitmapWorkerTask", "Invalid Uri scheme " + scheme);
            throw new IllegalArgumentException(o0.b.a.a.a.h("Invalid Uri scheme", scheme));
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x012a, code lost:
        if (r8.sameAs(r15) == false) goto L_0x0137;
     */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x013c  */
    @Override // android.os.AsyncTask
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o0.k.a.k.b.a doInBackground(java.lang.Void[] r20) {
        /*
        // Method dump skipped, instructions count: 418
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.k.a.k.b.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // android.os.AsyncTask
    public void onPostExecute(a aVar) {
        a aVar2 = aVar;
        Exception exc = aVar2.c;
        if (exc == null) {
            o0.k.a.i.b bVar = this.f;
            Bitmap bitmap = aVar2.a;
            c cVar = aVar2.b;
            String path = this.b.getPath();
            Uri uri = this.c;
            String path2 = uri == null ? null : uri.getPath();
            o0.k.a.m.c cVar2 = ((o0.k.a.m.b) bVar).a;
            cVar2.r = path;
            cVar2.s = path2;
            cVar2.t = cVar;
            cVar2.o = true;
            cVar2.setImageBitmap(bitmap);
            return;
        }
        o0.k.a.m.b bVar2 = (o0.k.a.m.b) this.f;
        Objects.requireNonNull(bVar2);
        Log.e("TransformImageView", "onFailure: setImageUri", exc);
        c.a aVar3 = bVar2.a.l;
        if (aVar3 != null) {
            UCropActivity.a aVar4 = (UCropActivity.a) aVar3;
            UCropActivity.this.y(exc);
            UCropActivity.this.finish();
        }
    }
}
