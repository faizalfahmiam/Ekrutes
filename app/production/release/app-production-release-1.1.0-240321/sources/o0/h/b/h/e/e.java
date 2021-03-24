package o0.h.b.h.e;

import android.util.Log;
import java.util.concurrent.Executor;
import o0.h.a.b.h.g;
import o0.h.a.b.h.h;
import o0.h.b.h.e.s.d;
import o0.h.b.h.e.s.i.b;

public class e implements g<b, Void> {
    public final /* synthetic */ String a;
    public final /* synthetic */ d b;
    public final /* synthetic */ Executor c;
    public final /* synthetic */ h d;

    public e(h hVar, String str, d dVar, Executor executor) {
        this.d = hVar;
        this.a = str;
        this.b = dVar;
        this.c = executor;
    }

    /* Return type fixed from 'o0.h.a.b.h.h' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.h.a.b.h.g
    public h<Void> a(b bVar) {
        try {
            h.a(this.d, bVar, this.a, this.b, this.c, true);
            return null;
        } catch (Exception e) {
            if (b.a.a(6)) {
                Log.e("FirebaseCrashlytics", "Error performing auto configuration.", e);
            }
            throw e;
        }
    }
}
