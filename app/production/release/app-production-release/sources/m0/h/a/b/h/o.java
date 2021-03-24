package m0.h.a.b.h;

public final class o implements Runnable {
    public final /* synthetic */ h f;
    public final /* synthetic */ n g;

    public o(n nVar, h hVar) {
        this.g = nVar;
        this.f = hVar;
    }

    public final void run() {
        if (this.f.k()) {
            this.g.c.q();
            return;
        }
        try {
            this.g.c.p(this.g.b.a(this.f));
        } catch (f e) {
            if (e.getCause() instanceof Exception) {
                this.g.c.o((Exception) e.getCause());
            } else {
                this.g.c.o(e);
            }
        } catch (Exception e2) {
            this.g.c.o(e2);
        }
    }
}
