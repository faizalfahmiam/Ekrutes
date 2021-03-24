package o0.d.a.l.t;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import o0.d.a.e;
import o0.d.a.l.a;
import o0.d.a.l.t.d;

public abstract class l<T> implements d<T> {
    public final Uri f;
    public final ContentResolver g;
    public T h;

    public l(ContentResolver contentResolver, Uri uri) {
        this.g = contentResolver;
        this.f = uri;
    }

    @Override // o0.d.a.l.t.d
    public void b() {
        T t = this.h;
        if (t != null) {
            try {
                c(t);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(T t);

    @Override // o0.d.a.l.t.d
    public void cancel() {
    }

    public abstract T d(Uri uri, ContentResolver contentResolver);

    @Override // o0.d.a.l.t.d
    public a e() {
        return a.LOCAL;
    }

    @Override // o0.d.a.l.t.d
    public final void f(e eVar, d.a<? super T> aVar) {
        try {
            T d = d(this.f, this.g);
            this.h = d;
            aVar.d(d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            aVar.c(e);
        }
    }
}
