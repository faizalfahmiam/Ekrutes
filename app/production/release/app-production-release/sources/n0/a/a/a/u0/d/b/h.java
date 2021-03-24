package n0.a.a.a.u0.d.b;

import n0.z.c.f;
import n0.z.c.i;

public abstract class h {

    public static final class a extends h {
        public final h a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(h hVar) {
            super(null);
            if (hVar != null) {
                this.a = hVar;
                return;
            }
            i.f("elementType");
            throw null;
        }
    }

    public static final class b extends h {
        public final String a;

        public b(String str) {
            super(null);
            this.a = str;
        }
    }

    public static final class c extends h {
        public final n0.a.a.a.u0.j.v.c a;

        public c(n0.a.a.a.u0.j.v.c cVar) {
            super(null);
            this.a = cVar;
        }
    }

    public h() {
    }

    public h(f fVar) {
    }

    public String toString() {
        return j.a.c(this);
    }
}
