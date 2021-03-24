package b1;

import b1.g;
import java.util.concurrent.CompletableFuture;

public class h extends CompletableFuture<a0<R>> {
    public final /* synthetic */ b f;

    public h(g.b bVar, b bVar2) {
        this.f = bVar2;
    }

    public boolean cancel(boolean z) {
        if (z) {
            this.f.cancel();
        }
        return super.cancel(z);
    }
}
