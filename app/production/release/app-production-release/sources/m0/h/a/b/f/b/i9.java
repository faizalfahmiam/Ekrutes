package m0.h.a.b.f.b;

public abstract class i9 extends v5 implements x5 {
    public final k9 b;
    public boolean c;

    public i9(k9 k9Var) {
        super(k9Var.i);
        this.b = k9Var;
        k9Var.n++;
    }

    public final void m() {
        if (!this.c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void n() {
        if (!this.c) {
            o();
            this.b.o++;
            this.c = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract boolean o();

    public o9 p() {
        return this.b.H();
    }

    public e q() {
        return this.b.E();
    }

    public v4 r() {
        return this.b.B();
    }
}
