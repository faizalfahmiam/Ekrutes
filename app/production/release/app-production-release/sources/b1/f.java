package b1;

import b1.g;
import java.util.concurrent.CompletableFuture;

public class f implements d<R> {
    public final /* synthetic */ CompletableFuture a;

    public f(g.a aVar, CompletableFuture completableFuture) {
        this.a = completableFuture;
    }

    @Override // b1.d
    public void a(b<R> bVar, a0<R> a0Var) {
        if (a0Var.a()) {
            this.a.complete(a0Var.b);
        } else {
            this.a.completeExceptionally(new l(a0Var));
        }
    }

    @Override // b1.d
    public void b(b<R> bVar, Throwable th) {
        this.a.completeExceptionally(th);
    }
}
