package m0.i.a;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import m0.i.a.t;
import m0.i.a.y;
import n0.a.a.a.u0.m.o1.c;

public class b extends y {
    public final Context a;
    public final Object b = new Object();
    public AssetManager c;

    public b(Context context) {
        this.a = context;
    }

    @Override // m0.i.a.y
    public boolean c(w wVar) {
        Uri uri = wVar.c;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // m0.i.a.y
    public y.a f(w wVar, int i) {
        if (this.c == null) {
            synchronized (this.b) {
                if (this.c == null) {
                    this.c = this.a.getAssets();
                }
            }
        }
        return new y.a(c.l0(this.c.open(wVar.c.toString().substring(22))), t.d.DISK);
    }
}
