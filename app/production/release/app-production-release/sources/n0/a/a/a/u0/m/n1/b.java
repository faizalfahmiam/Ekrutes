package n0.a.a.a.u0.m.n1;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class b extends Enum<b> {
    public static final b f;
    public static final /* synthetic */ b[] g;

    static {
        b bVar = new b("FOR_SUBTYPING", 0);
        f = bVar;
        g = new b[]{bVar, new b("FOR_INCORPORATION", 1), new b("FROM_EXPRESSION", 2)};
    }

    public b(String str, int i) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) g.clone();
    }
}
