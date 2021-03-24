package s0.h.c.c;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

public abstract class g {

    public class a implements Runnable {
        public final /* synthetic */ Typeface f;

        public a(Typeface typeface) {
            this.f = typeface;
        }

        public void run() {
            g.this.d(this.f);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int f;

        public b(int i) {
            this.f = i;
        }

        public void run() {
            g.this.c(this.f);
        }
    }

    public final void a(int i, Handler handler) {
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new b(i));
    }

    public final void b(Typeface typeface, Handler handler) {
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new a(typeface));
    }

    public abstract void c(int i);

    public abstract void d(Typeface typeface);
}
