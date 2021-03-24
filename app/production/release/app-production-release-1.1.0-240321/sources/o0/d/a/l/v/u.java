package o0.d.a.l.v;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import o0.d.a.l.o;
import o0.d.a.l.v.n;

public class u<Data> implements n<String, Data> {
    public final n<Uri, Data> a;

    public static final class a implements o<String, AssetFileDescriptor> {
        @Override // o0.d.a.l.v.o
        public n<String, AssetFileDescriptor> b(r rVar) {
            return new u(rVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<String, ParcelFileDescriptor> {
        @Override // o0.d.a.l.v.o
        public n<String, ParcelFileDescriptor> b(r rVar) {
            return new u(rVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<String, InputStream> {
        @Override // o0.d.a.l.v.o
        public n<String, InputStream> b(r rVar) {
            return new u(rVar.b(Uri.class, InputStream.class));
        }
    }

    public u(n<Uri, Data> nVar) {
        this.a = nVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.v.n
    public n.a a(String str, int i, int i2, o oVar) {
        Uri uri;
        File file;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uri = null;
        } else {
            if (str2.charAt(0) == '/') {
                file = new File(str2);
            } else {
                uri = Uri.parse(str2);
                if (uri.getScheme() == null) {
                    file = new File(str2);
                }
            }
            uri = Uri.fromFile(file);
        }
        if (uri == null || !this.a.b(uri)) {
            return null;
        }
        return this.a.a(uri, i, i2, oVar);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(String str) {
        return true;
    }
}
