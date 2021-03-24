package x0.a.i.a;

import android.os.Handler;
import android.os.Looper;
import x0.a.g;
import x0.a.m.h.b;

public final class a {
    public static final g a;

    /* renamed from: x0.a.i.a.a$a  reason: collision with other inner class name */
    public static final class C0256a {
        public static final g a = new b(new Handler(Looper.getMainLooper()), false);
    }

    static {
        try {
            g gVar = C0256a.a;
            if (gVar != null) {
                a = gVar;
                return;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw b.a(th);
        }
    }
}
