package o0.h.a.b.f.b;

import android.os.Process;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

public final class b5 extends Thread {
    public final Object f;
    public final BlockingQueue<y4<?>> g;
    public boolean h = false;
    public final /* synthetic */ x4 i;

    public b5(x4 x4Var, String str, BlockingQueue<y4<?>> blockingQueue) {
        this.i = x4Var;
        Objects.requireNonNull(blockingQueue, "null reference");
        this.f = new Object();
        this.g = blockingQueue;
        setName(str);
    }

    public final void a(InterruptedException interruptedException) {
        this.i.j().i.b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void b() {
        synchronized (this.i.i) {
            if (!this.h) {
                this.i.j.release();
                this.i.i.notifyAll();
                x4 x4Var = this.i;
                if (this == x4Var.c) {
                    x4Var.c = null;
                } else if (this == x4Var.d) {
                    x4Var.d = null;
                } else {
                    x4Var.j().f.a("Current scheduler thread is neither worker nor network");
                }
                this.h = true;
            }
        }
    }

    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.i.j.acquire();
                z = true;
            } catch (InterruptedException e) {
                a(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                y4<?> poll = this.g.poll();
                if (poll != null) {
                    Process.setThreadPriority(poll.g ? threadPriority : 10);
                    poll.run();
                } else {
                    synchronized (this.f) {
                        if (this.g.peek() == null) {
                            Objects.requireNonNull(this.i);
                            try {
                                this.f.wait(30000);
                            } catch (InterruptedException e2) {
                                a(e2);
                            }
                        }
                    }
                    synchronized (this.i.i) {
                        if (this.g.peek() == null) {
                            if (this.i.a.g.o(p.f25y0)) {
                            }
                            b();
                            return;
                        }
                    }
                }
            }
        } finally {
            b();
        }
    }
}
