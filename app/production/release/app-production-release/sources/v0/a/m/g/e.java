package v0.a.m.g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class e extends AtomicLong implements ThreadFactory {
    public final String f;
    public final int g;
    public final boolean h;

    public static final class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public e(String str) {
        this.f = str;
        this.g = 5;
        this.h = false;
    }

    public e(String str, int i, boolean z) {
        this.f = str;
        this.g = i;
        this.h = z;
    }

    public Thread newThread(Runnable runnable) {
        String str = this.f + '-' + incrementAndGet();
        Thread aVar = this.h ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.g);
        aVar.setDaemon(true);
        return aVar;
    }

    public String toString() {
        return m0.b.a.a.a.l(m0.b.a.a.a.s("RxThreadFactory["), this.f, "]");
    }

    public e(String str, int i) {
        this.f = str;
        this.g = i;
        this.h = false;
    }
}
