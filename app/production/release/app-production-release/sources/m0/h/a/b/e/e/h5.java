package m0.h.a.b.e.e;

public final class h5 implements p5 {
    public p5[] a;

    public h5(p5... p5VarArr) {
        this.a = p5VarArr;
    }

    @Override // m0.h.a.b.e.e.p5
    public final boolean a(Class<?> cls) {
        for (p5 p5Var : this.a) {
            if (p5Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // m0.h.a.b.e.e.p5
    public final m5 b(Class<?> cls) {
        p5[] p5VarArr = this.a;
        for (p5 p5Var : p5VarArr) {
            if (p5Var.a(cls)) {
                return p5Var.b(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
