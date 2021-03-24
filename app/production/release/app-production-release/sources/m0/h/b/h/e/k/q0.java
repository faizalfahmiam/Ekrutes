package m0.h.b.h.e.k;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import m0.h.b.h.e.b;

public class q0 extends d {
    public final /* synthetic */ String f;
    public final /* synthetic */ ExecutorService g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TimeUnit i;

    public q0(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        this.f = str;
        this.g = executorService;
        this.h = j;
        this.i = timeUnit;
    }

    @Override // m0.h.b.h.e.k.d
    public void a() {
        b bVar = b.a;
        try {
            bVar.b("Executing shutdown hook for " + this.f);
            this.g.shutdown();
            if (!this.g.awaitTermination(this.h, this.i)) {
                bVar.b(this.f + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.g.shutdownNow();
            }
        } catch (InterruptedException unused) {
            bVar.b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f));
            this.g.shutdownNow();
        }
    }
}
