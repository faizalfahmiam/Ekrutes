package o0.d.a.l.v.y;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import o0.d.a.l.t.d;
import o0.d.a.l.v.n;
import o0.d.a.l.v.o;
import o0.d.a.l.v.r;
import u0.x.f;

public final class e<DataT> implements n<Uri, DataT> {
    public final Context a;
    public final n<File, DataT> b;
    public final n<Uri, DataT> c;
    public final Class<DataT> d;

    public static abstract class a<DataT> implements o<Uri, DataT> {
        public final Context a;
        public final Class<DataT> b;

        public a(Context context, Class<DataT> cls) {
            this.a = context;
            this.b = cls;
        }

        @Override // o0.d.a.l.v.o
        public final n<Uri, DataT> b(r rVar) {
            return new e(this.a, rVar.b(File.class, this.b), rVar.b(Uri.class, this.b), this.b);
        }
    }

    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    public static final class d<DataT> implements o0.d.a.l.t.d<DataT> {
        public static final String[] p = {"_data"};
        public final Context f;
        public final n<File, DataT> g;
        public final n<Uri, DataT> h;
        public final Uri i;
        public final int j;
        public final int k;
        public final o0.d.a.l.o l;
        public final Class<DataT> m;
        public volatile boolean n;
        public volatile o0.d.a.l.t.d<DataT> o;

        public d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i2, int i3, o0.d.a.l.o oVar, Class<DataT> cls) {
            this.f = context.getApplicationContext();
            this.g = nVar;
            this.h = nVar2;
            this.i = uri;
            this.j = i2;
            this.k = i3;
            this.l = oVar;
            this.m = cls;
        }

        @Override // o0.d.a.l.t.d
        public Class<DataT> a() {
            return this.m;
        }

        @Override // o0.d.a.l.t.d
        public void b() {
            o0.d.a.l.t.d<DataT> dVar = this.o;
            if (dVar != null) {
                dVar.b();
            }
        }

        /* JADX DEBUG: Type inference failed for r1v1. Raw type applied. Possible types: o0.d.a.l.t.d<Data>, o0.d.a.l.t.d<DataT> */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x007a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final o0.d.a.l.t.d<DataT> c() {
            /*
            // Method dump skipped, instructions count: 167
            */
            throw new UnsupportedOperationException("Method not decompiled: o0.d.a.l.v.y.e.d.c():o0.d.a.l.t.d");
        }

        @Override // o0.d.a.l.t.d
        public void cancel() {
            this.n = true;
            o0.d.a.l.t.d<DataT> dVar = this.o;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // o0.d.a.l.t.d
        public o0.d.a.l.a e() {
            return o0.d.a.l.a.LOCAL;
        }

        @Override // o0.d.a.l.t.d
        public void f(o0.d.a.e eVar, d.a<? super DataT> aVar) {
            try {
                o0.d.a.l.t.d<DataT> c = c();
                if (c == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.i));
                    return;
                }
                this.o = c;
                if (this.n) {
                    cancel();
                } else {
                    c.f(eVar, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.c(e);
            }
        }
    }

    public e(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.a = context.getApplicationContext();
        this.b = nVar;
        this.c = nVar2;
        this.d = cls;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.v.n
    public n.a a(Uri uri, int i, int i2, o0.d.a.l.o oVar) {
        Uri uri2 = uri;
        return new n.a(new o0.d.a.q.d(uri2), new d(this.a, this.b, this.c, uri2, i, i2, oVar, this.d));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public boolean b(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && f.f(uri);
    }
}
