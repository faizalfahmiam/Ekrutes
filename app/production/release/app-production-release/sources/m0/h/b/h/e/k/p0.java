package m0.h.b.h.e.k;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public class p0 implements ThreadFactory {
    public final /* synthetic */ String f;
    public final /* synthetic */ AtomicLong g;

    public class a extends d {
        public final /* synthetic */ Runnable f;

        public a(p0 p0Var, Runnable runnable) {
            this.f = runnable;
        }

        @Override // m0.h.b.h.e.k.d
        public void a() {
            this.f.run();
        }
    }

    public p0(String str, AtomicLong atomicLong) {
        this.f = str;
        this.g = atomicLong;
    }

    public Thread newThread(Runnable runnable) {
        Thread newThread = Executors.defaultThreadFactory().newThread(new a(this, runnable));
        newThread.setName(this.f + this.g.getAndIncrement());
        return newThread;
    }
}
