package n0.a.a.a.u0.j.s;

import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.t;
import n0.z.c.i;

public abstract class l extends g<t> {

    public static final class a extends l {
        public final String b;

        public a(String str) {
            this.b = str;
        }

        @Override // n0.a.a.a.u0.j.s.g
        public d0 a(w wVar) {
            if (wVar != null) {
                k0 d = n0.a.a.a.u0.m.w.d(this.b);
                i.b(d, "ErrorUtils.createErrorType(message)");
                return d;
            }
            i.f("module");
            throw null;
        }

        @Override // n0.a.a.a.u0.j.s.g
        public String toString() {
            return this.b;
        }
    }

    public l() {
        super(t.a);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.a.a.a.u0.j.s.g
    public t b() {
        throw new UnsupportedOperationException();
    }
}
