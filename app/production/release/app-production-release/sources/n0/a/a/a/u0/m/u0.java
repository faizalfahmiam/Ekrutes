package n0.a.a.a.u0.m;

import n0.a.a.a.u0.b.a1.c;
import n0.a.a.a.u0.b.q0;
import n0.a.a.a.u0.b.r0;
import n0.z.c.i;

public interface u0 {

    public static final class a implements u0 {
        public static final a a = new a();

        @Override // n0.a.a.a.u0.m.u0
        public void a(c cVar) {
        }

        @Override // n0.a.a.a.u0.m.u0
        public void b(q0 q0Var, r0 r0Var, d0 d0Var) {
            if (q0Var == null) {
                i.f("typeAlias");
                throw null;
            } else if (d0Var == null) {
                i.f("substitutedArgument");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.m.u0
        public void c(q0 q0Var) {
            if (q0Var == null) {
                i.f("typeAlias");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.m.u0
        public void d(d0 d0Var, d0 d0Var2, d0 d0Var3, r0 r0Var) {
        }
    }

    void a(c cVar);

    void b(q0 q0Var, r0 r0Var, d0 d0Var);

    void c(q0 q0Var);

    void d(d0 d0Var, d0 d0Var2, d0 d0Var3, r0 r0Var);
}
