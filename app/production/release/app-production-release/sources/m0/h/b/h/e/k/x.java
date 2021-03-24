package m0.h.b.h.e.k;

import java.util.Date;
import m0.h.b.h.e.b;
import m0.h.b.h.e.k.l0;
import m0.h.b.h.e.s.e;

public class x implements l0.a {
    public final /* synthetic */ t a;

    public x(t tVar) {
        this.a = tVar;
    }

    public void a(e eVar, Thread thread, Throwable th) {
        t tVar = this.a;
        synchronized (tVar) {
            b bVar = b.a;
            bVar.b("Crashlytics is handling uncaught exception \"" + th + "\" from thread " + thread.getName());
            try {
                a1.a(tVar.e.c(new z(tVar, new Date(), th, thread, eVar)));
            } catch (Exception unused) {
            }
        }
    }
}
