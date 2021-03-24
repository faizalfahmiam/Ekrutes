package m0.h.a.b.e.e;

public class x4 {
    public volatile o5 a;
    public volatile g3 b;

    static {
        t3.a();
    }

    public final int a() {
        if (this.b != null) {
            return this.b.g();
        }
        if (this.a != null) {
            return this.a.e();
        }
        return 0;
    }

    public final o5 b(o5 o5Var) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    try {
                        this.a = o5Var;
                        this.b = g3.g;
                    } catch (n4 unused) {
                        this.a = o5Var;
                        this.b = g3.g;
                    }
                }
            }
        }
        return this.a;
    }

    public final g3 c() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b != null) {
                return this.b;
            }
            this.b = this.a == null ? g3.g : this.a.k();
            return this.b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        o5 o5Var = this.a;
        o5 o5Var2 = x4Var.a;
        return (o5Var == null && o5Var2 == null) ? c().equals(x4Var.c()) : (o5Var == null || o5Var2 == null) ? o5Var != null ? o5Var.equals(x4Var.b(o5Var.c())) : b(o5Var2.c()).equals(o5Var2) : o5Var.equals(o5Var2);
    }

    public int hashCode() {
        return 1;
    }
}
