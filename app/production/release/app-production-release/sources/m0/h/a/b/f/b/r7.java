package m0.h.a.b.f.b;

public final class r7 extends g {
    public final /* synthetic */ s7 e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r7(s7 s7Var, x5 x5Var) {
        super(x5Var);
        this.e = s7Var;
    }

    @Override // m0.h.a.b.f.b.g
    public final void a() {
        s7 s7Var = this.e;
        s7Var.b();
        if (s7Var.C()) {
            s7Var.j().n.a("Inactivity, disconnecting from the service");
            s7Var.E();
        }
    }
}
