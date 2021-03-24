package m0.h.a.b.e.e;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public final class o implements ThreadFactory {
    public ThreadFactory f = Executors.defaultThreadFactory();

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
