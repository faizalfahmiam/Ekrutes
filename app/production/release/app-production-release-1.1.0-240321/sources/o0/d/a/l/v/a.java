package o0.d.a.l.v;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import o0.d.a.l.o;
import o0.d.a.l.t.d;
import o0.d.a.l.t.h;
import o0.d.a.l.t.n;
import o0.d.a.l.v.n;

public class a<Data> implements n<Uri, Data> {
    public final AssetManager a;
    public final AbstractC0049a<Data> b;

    /* renamed from: o0.d.a.l.v.a$a  reason: collision with other inner class name */
    public interface AbstractC0049a<Data> {
        d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, AbstractC0049a<ParcelFileDescriptor> {
        public final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // o0.d.a.l.v.a.AbstractC0049a
        public d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new h(assetManager, str);
        }

        @Override // o0.d.a.l.v.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.a, this);
        }
    }

    public static class c implements o<Uri, InputStream>, AbstractC0049a<InputStream> {
        public final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // o0.d.a.l.v.a.AbstractC0049a
        public d<InputStream> a(AssetManager assetManager, String str) {
            return new n(assetManager, str);
        }

        @Override // o0.d.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new a(this.a, this);
        }
    }

    public a(AssetManager assetManager, AbstractC0049a<Data> aVar) {
        this.a = assetManager;
        this.b = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.v.n
    public n.a a(Uri uri, int i, int i2, o oVar) {
        Uri uri2 = uri;
        return new n.a(new o0.d.a.q.d(uri2), this.b.a(this.a, uri2.toString().substring(22)));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }
}
