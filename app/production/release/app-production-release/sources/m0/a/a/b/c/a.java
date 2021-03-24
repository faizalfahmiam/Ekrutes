package m0.a.a.b.c;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class a extends Enum<a> {
    public static final a f;
    public static final a g;
    public static final a h;
    public static final a i;
    public static final /* synthetic */ a[] j;

    static {
        a aVar = new a("LOADING", 0);
        f = aVar;
        a aVar2 = new a("SUCCESS", 1);
        g = aVar2;
        a aVar3 = new a("FAILED", 2);
        h = aVar3;
        a aVar4 = new a("ERROR", 4);
        i = aVar4;
        j = new a[]{aVar, aVar2, aVar3, new a("NULL", 3), aVar4};
    }

    public a(String str, int i2) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) j.clone();
    }
}
