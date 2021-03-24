package d1;

import d1.g;
import java.util.concurrent.CompletableFuture;

public class i implements d<R> {
    public final /* synthetic */ CompletableFuture a;

    public i(g.b bVar, CompletableFuture completableFuture) {
        this.a = completableFuture;
    }

    @Override // d1.d
    public void a(b<R> bVar, a0<R> a0Var) {
        this.a.complete(a0Var);
    }

    @Override // d1.d
    public void b(b<R> bVar, Throwable th) {
        this.a.completeExceptionally(th);
    }
}
