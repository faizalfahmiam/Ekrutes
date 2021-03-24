package o0.h.a.b.f.b;

public abstract class c5 extends b2 {
    public boolean b;

    public c5(a5 a5Var) {
        super(a5Var);
        this.a.D++;
    }

    public final void u() {
        if (!this.b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void v() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!w()) {
            this.a.E.incrementAndGet();
            this.b = true;
        }
    }

    public abstract boolean w();
}
