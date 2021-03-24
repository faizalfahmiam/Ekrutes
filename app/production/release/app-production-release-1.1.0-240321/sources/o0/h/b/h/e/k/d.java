package o0.h.b.h.e.k;

import android.os.Process;

public abstract class d implements Runnable {
    public abstract void a();

    public final void run() {
        Process.setThreadPriority(10);
        a();
    }
}
