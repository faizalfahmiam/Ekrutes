package n0.a.a.a.u0.i;

import n0.d0.g;
import n0.z.c.f;
import n0.z.c.i;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public abstract class r extends Enum<r> {
    public static final r f;
    public static final r g;
    public static final /* synthetic */ r[] h;

    public static final class a extends r {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(String str, int i) {
            super(str, i, null);
        }

        @Override // n0.a.a.a.u0.i.r
        public String f(String str) {
            if (str != null) {
                return g.w(g.w(str, "<", "&lt;", false, 4), ">", "&gt;", false, 4);
            }
            i.f("string");
            throw null;
        }
    }

    public static final class b extends r {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(String str, int i) {
            super(str, i, null);
        }

        @Override // n0.a.a.a.u0.i.r
        public String f(String str) {
            if (str != null) {
                return str;
            }
            i.f("string");
            throw null;
        }
    }

    static {
        b bVar = new b("PLAIN", 0);
        f = bVar;
        a aVar = new a("HTML", 1);
        g = aVar;
        h = new r[]{bVar, aVar};
    }

    public r(String str, int i, f fVar) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) h.clone();
    }

    public abstract String f(String str);
}
