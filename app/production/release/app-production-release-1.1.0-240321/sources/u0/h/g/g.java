package u0.h.g;

import android.os.Handler;
import java.util.concurrent.Callable;
import u0.h.g.f;

public class g implements Runnable {
    public final /* synthetic */ Callable f;
    public final /* synthetic */ Handler g;
    public final /* synthetic */ f.c h;

    public class a implements Runnable {
        public final /* synthetic */ Object f;

        public a(Object obj) {
            this.f = obj;
        }

        public void run() {
            g.this.h.a(this.f);
        }
    }

    public g(f fVar, Callable callable, Handler handler, f.c cVar) {
        this.f = callable;
        this.g = handler;
        this.h = cVar;
    }

    public void run() {
        Object obj;
        try {
            obj = this.f.call();
        } catch (Exception unused) {
            obj = null;
        }
        this.g.post(new a(obj));
    }
}
