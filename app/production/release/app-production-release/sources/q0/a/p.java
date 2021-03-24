package q0.a;

import java.lang.Thread;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;
import m0.k.a.a;
import n0.a.a.a.u0.m.o1.c;
import n0.c0.j;
import n0.c0.q;
import n0.x.e;
import n0.z.c.i;

public final class p {
    public static final List<CoroutineExceptionHandler> a;

    static {
        Iterator a2 = a.a();
        if (a2 != null) {
            a = q.j(c.s(new j(a2)));
        } else {
            i.f("$this$asSequence");
            throw null;
        }
    }

    public static final void a(e eVar, Throwable th) {
        Throwable th2;
        for (CoroutineExceptionHandler coroutineExceptionHandler : a) {
            try {
                coroutineExceptionHandler.handleException(eVar, th);
            } catch (Throwable th3) {
                Thread currentThread = Thread.currentThread();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = currentThread.getUncaughtExceptionHandler();
                if (th == th3) {
                    th2 = th;
                } else {
                    th2 = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    a.k(th2, th);
                }
                uncaughtExceptionHandler.uncaughtException(currentThread, th2);
            }
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
