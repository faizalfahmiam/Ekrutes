package y0.l0;

import java.util.concurrent.ThreadFactory;

public final class b implements ThreadFactory {
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;

    public b(String str, boolean z) {
        this.f = str;
        this.g = z;
    }

    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f);
        thread.setDaemon(this.g);
        return thread;
    }
}
