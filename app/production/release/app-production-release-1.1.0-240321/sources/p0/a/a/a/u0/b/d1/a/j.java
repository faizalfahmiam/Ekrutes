package p0.a.a.a.u0.b.d1.a;

import p0.a.a.a.u0.b.d1.b.u;
import p0.a.a.a.u0.b.n0;
import p0.a.a.a.u0.d.a.c0.b;
import p0.a.a.a.u0.d.a.d0.l;
import p0.z.c.i;

public final class j implements b {
    public static final j a = new j();

    public static final class a implements p0.a.a.a.u0.d.a.c0.a {
        public final u b;

        public a(u uVar) {
            this.b = uVar;
        }

        @Override // p0.a.a.a.u0.b.m0
        public n0 a() {
            n0 n0Var = n0.a;
            i.b(n0Var, "SourceFile.NO_SOURCE_FILE");
            return n0Var;
        }

        @Override // p0.a.a.a.u0.d.a.c0.a
        public l b() {
            return this.b;
        }

        public String toString() {
            return a.class.getName() + ": " + this.b.toString();
        }
    }

    @Override // p0.a.a.a.u0.d.a.c0.b
    public p0.a.a.a.u0.d.a.c0.a a(l lVar) {
        if (lVar != null) {
            return new a((u) lVar);
        }
        i.f("javaElement");
        throw null;
    }
}
