package m0.d.a.l.v;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import m0.d.a.l.t.i;
import m0.d.a.l.t.o;
import m0.d.a.l.v.n;

public class w<Data> implements n<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));
    public final c<Data> a;

    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // m0.d.a.l.v.w.c
        public m0.d.a.l.t.d<AssetFileDescriptor> a(Uri uri) {
            return new m0.d.a.l.t.a(this.a, uri);
        }

        @Override // m0.d.a.l.v.o
        public n<Uri, AssetFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // m0.d.a.l.v.w.c
        public m0.d.a.l.t.d<ParcelFileDescriptor> a(Uri uri) {
            return new i(this.a, uri);
        }

        @Override // m0.d.a.l.v.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public interface c<Data> {
        m0.d.a.l.t.d<Data> a(Uri uri);
    }

    public static class d implements o<Uri, InputStream>, c<InputStream> {
        public final ContentResolver a;

        public d(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // m0.d.a.l.v.w.c
        public m0.d.a.l.t.d<InputStream> a(Uri uri) {
            return new o(this.a, uri);
        }

        @Override // m0.d.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new w(this);
        }
    }

    public w(c<Data> cVar) {
        this.a = cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.v.n
    public n.a a(Uri uri, int i, int i2, m0.d.a.l.o oVar) {
        Uri uri2 = uri;
        return new n.a(new m0.d.a.q.d(uri2), this.a.a(uri2));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.d.a.l.v.n
    public boolean b(Uri uri) {
        return b.contains(uri.getScheme());
    }
}
