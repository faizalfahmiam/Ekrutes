package n0.a.a.a.u0.b.d1.a;

import n0.a.a.a.u0.b.d1.b.u;
import n0.a.a.a.u0.b.n0;
import n0.a.a.a.u0.d.a.c0.b;
import n0.a.a.a.u0.d.a.d0.l;
import n0.z.c.i;

public final class j implements b {
    public static final j a = new j();

    public static final class a implements n0.a.a.a.u0.d.a.c0.a {
        public final u b;

        public a(u uVar) {
            this.b = uVar;
        }

        @Override // n0.a.a.a.u0.b.m0
        public n0 a() {
            n0 n0Var = n0.a;
            i.b(n0Var, "SourceFile.NO_SOURCE_FILE");
            return n0Var;
        }

        @Override // n0.a.a.a.u0.d.a.c0.a
        public l b() {
            return this.b;
        }

        public String toString() {
            return a.class.getName() + ": " + this.b.toString();
        }
    }

    @Override // n0.a.a.a.u0.d.a.c0.b
    public n0.a.a.a.u0.d.a.c0.a a(l lVar) {
        if (lVar != null) {
            return new a((u) lVar);
        }
        i.f("javaElement");
        throw null;
    }
}
