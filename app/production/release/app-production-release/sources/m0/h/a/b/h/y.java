package m0.h.a.b.h;

public final class y implements Runnable {
    public final /* synthetic */ h f;
    public final /* synthetic */ x g;

    public y(x xVar, h hVar) {
        this.g = xVar;
        this.f = hVar;
    }

    public final void run() {
        synchronized (this.g.b) {
            e<? super TResult> eVar = this.g.c;
            if (eVar != null) {
                eVar.c((Object) this.f.i());
            }
        }
    }
}
