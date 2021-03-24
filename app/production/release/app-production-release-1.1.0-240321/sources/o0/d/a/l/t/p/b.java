package o0.d.a.l.t.p;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import o0.d.a.e;
import o0.d.a.l.t.d;

public class b implements d<InputStream> {
    public final Uri f;
    public final d g;
    public InputStream h;

    public static class a implements c {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // o0.d.a.l.t.p.c
        public Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
        }
    }

    /* renamed from: o0.d.a.l.t.p.b$b  reason: collision with other inner class name */
    public static class C0041b implements c {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public C0041b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // o0.d.a.l.t.p.c
        public Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
        }
    }

    public b(Uri uri, d dVar) {
        this.f = uri;
        this.g = dVar;
    }

    public static b c(Context context, Uri uri, c cVar) {
        return new b(uri, new d(o0.d.a.b.b(context).i.e(), cVar, o0.d.a.b.b(context).j, context.getContentResolver()));
    }

    @Override // o0.d.a.l.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // o0.d.a.l.t.d
    public void b() {
        InputStream inputStream = this.h;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // o0.d.a.l.t.d
    public void cancel() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        if (r6 != null) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        if (r6 == null) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004d, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0050, code lost:
        r7 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0037 A[Catch:{ all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.InputStream d() {
        /*
        // Method dump skipped, instructions count: 253
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.d.a.l.t.p.b.d():java.io.InputStream");
    }

    @Override // o0.d.a.l.t.d
    public o0.d.a.l.a e() {
        return o0.d.a.l.a.LOCAL;
    }

    @Override // o0.d.a.l.t.d
    public void f(e eVar, d.a<? super InputStream> aVar) {
        try {
            InputStream d = d();
            this.h = d;
            aVar.d(d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.c(e);
        }
    }
}
