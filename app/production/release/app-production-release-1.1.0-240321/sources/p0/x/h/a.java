package p0.x.h;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class a extends Enum<a> {
    public static final a f;
    public static final /* synthetic */ a[] g;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f = aVar;
        g = new a[]{aVar, new a("UNDECIDED", 1), new a("RESUMED", 2)};
    }

    public a(String str, int i) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) g.clone();
    }
}
