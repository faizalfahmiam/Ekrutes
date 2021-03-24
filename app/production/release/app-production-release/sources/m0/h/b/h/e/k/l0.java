package m0.h.b.h.e.k;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import m0.h.b.h.e.b;
import m0.h.b.h.e.s.e;

public class l0 implements Thread.UncaughtExceptionHandler {
    public final a a;
    public final e b;
    public final Thread.UncaughtExceptionHandler c;
    public final AtomicBoolean d = new AtomicBoolean(false);

    public interface a {
    }

    public l0(a aVar, e eVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = aVar;
        this.b = eVar;
        this.c = uncaughtExceptionHandler;
    }

    public void uncaughtException(Thread thread, Throwable th) {
        String str;
        b bVar = b.a;
        this.d.set(true);
        if (thread == null) {
            str = "Could not handle uncaught exception; null thread";
        } else if (th == null) {
            str = "Could not handle uncaught exception; null throwable";
        } else {
            ((x) this.a).a(this.b, thread, th);
            bVar.b("Crashlytics completed exception processing. Invoking default exception handler.");
            this.c.uncaughtException(thread, th);
            this.d.set(false);
        }
        try {
            bVar.d(str);
        } catch (Exception e) {
            if (bVar.a(6)) {
                Log.e("FirebaseCrashlytics", "An error occurred in the uncaught exception handler", e);
            }
        } catch (Throwable th2) {
            bVar.b("Crashlytics completed exception processing. Invoking default exception handler.");
            this.c.uncaughtException(thread, th);
            this.d.set(false);
            throw th2;
        }
        bVar.b("Crashlytics completed exception processing. Invoking default exception handler.");
        this.c.uncaughtException(thread, th);
        this.d.set(false);
    }
}
