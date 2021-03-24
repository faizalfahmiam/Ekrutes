package o0.h.a.b.f.b;

public abstract class y5 extends v5 {
    public boolean b;

    public y5(a5 a5Var) {
        super(a5Var);
        this.a.D++;
    }

    public void m() {
    }

    public final void n() {
        if (!r()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void o() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!q()) {
            this.a.E.incrementAndGet();
            this.b = true;
        }
    }

    public final void p() {
        if (!this.b) {
            m();
            this.a.E.incrementAndGet();
            this.b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract boolean q();

    public final boolean r() {
        return this.b;
    }
}
