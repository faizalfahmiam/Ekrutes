package m0.h.a.b.b.p.i;

import android.os.Process;

public final class b implements Runnable {
    public final Runnable f;

    public b(Runnable runnable, int i) {
        this.f = runnable;
    }

    public final void run() {
        Process.setThreadPriority(0);
        this.f.run();
    }
}
