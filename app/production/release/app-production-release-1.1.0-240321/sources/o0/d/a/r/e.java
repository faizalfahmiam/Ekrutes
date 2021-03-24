package o0.d.a.r;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

public final class e {
    public static final Executor a = new a();
    public static final Executor b = new b();

    public class a implements Executor {
        public final Handler a = new Handler(Looper.getMainLooper());

        public void execute(Runnable runnable) {
            this.a.post(runnable);
        }
    }

    public class b implements Executor {
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }
}
