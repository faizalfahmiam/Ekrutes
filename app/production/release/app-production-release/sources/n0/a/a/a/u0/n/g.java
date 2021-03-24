package n0.a.a.a.u0.n;

import n0.a.a.a.u0.b.s;
import n0.z.c.f;

public abstract class g implements b {
    public final String a;

    public static final class a extends g {
        public static final a b = new a();

        public a() {
            super("must be a member function", null);
        }

        @Override // n0.a.a.a.u0.n.b
        public boolean b(s sVar) {
            return sVar.I() != null;
        }
    }

    public static final class b extends g {
        public static final b b = new b();

        public b() {
            super("must be a member or an extension function", null);
        }

        @Override // n0.a.a.a.u0.n.b
        public boolean b(s sVar) {
            return (sVar.I() == null && sVar.S() == null) ? false : true;
        }
    }

    public g(String str, f fVar) {
        this.a = str;
    }

    @Override // n0.a.a.a.u0.n.b
    public String a(s sVar) {
        if (!b(sVar)) {
            return this.a;
        }
        return null;
    }
}
