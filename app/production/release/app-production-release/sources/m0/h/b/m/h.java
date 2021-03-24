package m0.h.b.m;

public final /* synthetic */ class h implements Runnable {
    public final f f;

    public h(f fVar) {
        this.f = fVar;
    }

    public final void run() {
        f fVar = this.f;
        synchronized (fVar) {
            if (fVar.a == 1) {
                fVar.a(1, "Timed out while binding");
            }
        }
    }
}
