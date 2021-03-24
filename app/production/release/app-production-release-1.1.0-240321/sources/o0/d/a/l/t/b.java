package o0.d.a.l.t;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import o0.d.a.e;
import o0.d.a.l.a;
import o0.d.a.l.t.d;

public abstract class b<T> implements d<T> {
    public final String f;
    public final AssetManager g;
    public T h;

    public b(AssetManager assetManager, String str) {
        this.g = assetManager;
        this.f = str;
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

    public abstract T d(AssetManager assetManager, String str);

    @Override // o0.d.a.l.t.d
    public a e() {
        return a.LOCAL;
    }

    @Override // o0.d.a.l.t.d
    public void f(e eVar, d.a<? super T> aVar) {
        try {
            T d = d(this.g, this.f);
            this.h = d;
            aVar.d(d);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.c(e);
        }
    }
}
