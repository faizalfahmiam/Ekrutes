package o0.h.a.b.h;

public final class w implements Runnable {
    public final /* synthetic */ h f;
    public final /* synthetic */ v g;

    public w(v vVar, h hVar) {
        this.g = vVar;
        this.f = hVar;
    }

    public final void run() {
        synchronized (this.g.b) {
            d dVar = this.g.c;
            if (dVar != null) {
                dVar.d(this.f.h());
            }
        }
    }
}
