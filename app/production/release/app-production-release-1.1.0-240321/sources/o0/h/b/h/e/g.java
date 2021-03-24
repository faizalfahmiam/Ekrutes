package o0.h.b.h.e;

import android.util.Log;
import o0.h.a.b.h.a;
import o0.h.a.b.h.h;

public class g implements a<Void, Object> {
    public g(h hVar) {
    }

    @Override // o0.h.a.b.h.a
    public Object a(h<Void> hVar) {
        if (hVar.m()) {
            return null;
        }
        b bVar = b.a;
        Exception h = hVar.h();
        if (!bVar.a(6)) {
            return null;
        }
        Log.e("FirebaseCrashlytics", "Error fetching settings.", h);
        return null;
    }
}
