package m0.d.a.l.v;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import m0.d.a.e;
import m0.d.a.l.o;
import m0.d.a.l.t.d;
import m0.d.a.l.v.n;
import s0.x.f;

public final class k implements n<Uri, File> {
    public final Context a;

    public static final class a implements o<Uri, File> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // m0.d.a.l.v.o
        public n<Uri, File> b(r rVar) {
            return new k(this.a);
        }
    }

    public static class b implements d<File> {
        public static final String[] h = {"_data"};
        public final Context f;
        public final Uri g;

        public b(Context context, Uri uri) {
            this.f = context;
            this.g = uri;
        }

        @Override // m0.d.a.l.t.d
        public Class<File> a() {
            return File.class;
        }

        @Override // m0.d.a.l.t.d
        public void b() {
        }

        @Override // m0.d.a.l.t.d
        public void cancel() {
        }

        @Override // m0.d.a.l.t.d
        public m0.d.a.l.a e() {
            return m0.d.a.l.a.LOCAL;
        }

        @Override // m0.d.a.l.t.d
        public void f(e eVar, d.a<? super File> aVar) {
            Cursor query = this.f.getContentResolver().query(this.g, h, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                StringBuilder s = m0.b.a.a.a.s("Failed to find file path for: ");
                s.append(this.g);
                aVar.c(new FileNotFoundException(s.toString()));
                return;
            }
            aVar.d(new File(str));
        }
    }

    public k(Context context) {
        this.a = context;
    }

    /* Return type fixed from 'm0.d.a.l.v.n$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.v.n
    public n.a<File> a(Uri uri, int i, int i2, o oVar) {
        Uri uri2 = uri;
        return new n.a(new m0.d.a.q.d(uri2), new b(this.a, uri2));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.d.a.l.v.n
    public boolean b(Uri uri) {
        return f.f(uri);
    }
}
