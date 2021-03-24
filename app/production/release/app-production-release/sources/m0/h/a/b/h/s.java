package m0.h.a.b.h;

public final class s implements Runnable {
    public final /* synthetic */ r f;

    public s(r rVar) {
        this.f = rVar;
    }

    public final void run() {
        synchronized (this.f.b) {
            b bVar = this.f.c;
            if (bVar != null) {
                bVar.b();
            }
        }
    }
}
