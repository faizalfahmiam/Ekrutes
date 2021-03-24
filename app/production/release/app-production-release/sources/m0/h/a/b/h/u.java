package m0.h.a.b.h;

public final class u implements Runnable {
    public final /* synthetic */ h f;
    public final /* synthetic */ t g;

    public u(t tVar, h hVar) {
        this.g = tVar;
        this.f = hVar;
    }

    public final void run() {
        synchronized (this.g.b) {
            c<TResult> cVar = this.g.c;
            if (cVar != null) {
                cVar.a(this.f);
            }
        }
    }
}
