package m0.h.a.b.f.b;

import java.lang.Thread;

public final class z4 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ x4 b;

    public z4(x4 x4Var, String str) {
        this.b = x4Var;
        this.a = str;
    }

    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.j().f.b(this.a, th);
    }
}
