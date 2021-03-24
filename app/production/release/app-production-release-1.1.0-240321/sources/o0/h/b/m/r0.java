package o0.h.b.m;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o0.h.a.b.b.p.i.a;

public final class r0 {
    public static final /* synthetic */ int a = 0;

    public static ExecutorService a() {
        return new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a("firebase-iid-executor"));
    }
}
