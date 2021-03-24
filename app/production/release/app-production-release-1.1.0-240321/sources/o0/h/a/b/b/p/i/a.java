package o0.h.a.b.b.p.i;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import o0.g.a.a.c;

public class a implements ThreadFactory {
    public final String f;
    public final ThreadFactory g = Executors.defaultThreadFactory();

    public a(String str) {
        c.i(str, "Name must not be null");
        this.f = str;
    }

    public Thread newThread(Runnable runnable) {
        Thread newThread = this.g.newThread(new b(runnable, 0));
        newThread.setName(this.f);
        return newThread;
    }
}
