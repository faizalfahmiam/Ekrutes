package o0.d.a.l.u;

import java.util.Objects;
import o0.d.a.l.u.a;

public class b implements Runnable {
    public final /* synthetic */ a f;

    public b(a aVar) {
        this.f = aVar;
    }

    public void run() {
        a aVar = this.f;
        Objects.requireNonNull(aVar);
        while (true) {
            try {
                aVar.b((a.b) aVar.c.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
