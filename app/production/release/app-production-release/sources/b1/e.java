package b1;

import b1.g;
import java.util.concurrent.CompletableFuture;

public class e extends CompletableFuture<R> {
    public final /* synthetic */ b f;

    public e(g.a aVar, b bVar) {
        this.f = bVar;
    }

    public boolean cancel(boolean z) {
        if (z) {
            this.f.cancel();
        }
        return super.cancel(z);
    }
}
