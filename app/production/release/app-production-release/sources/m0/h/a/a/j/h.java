package m0.h.a.a.j;

import java.util.concurrent.Executor;
import m0.g.a.a.c;

public class h implements Executor {
    public final Executor a;

    public static class a implements Runnable {
        public final Runnable f;

        public a(Runnable runnable) {
            this.f = runnable;
        }

        public void run() {
            try {
                this.f.run();
            } catch (Exception e) {
                c.s("Executor", "Background execution failure.", e);
            }
        }
    }

    public h(Executor executor) {
        this.a = executor;
    }

    public void execute(Runnable runnable) {
        this.a.execute(new a(runnable));
    }
}
