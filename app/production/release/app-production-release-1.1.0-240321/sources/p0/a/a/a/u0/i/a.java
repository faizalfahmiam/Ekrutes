package p0.a.a.a.u0.i;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class a extends Enum<a> {
    public static final a h;
    public static final a i;
    public static final /* synthetic */ a[] j;
    public final boolean f;
    public final boolean g;

    static {
        a aVar = new a("NO_ARGUMENTS", 0, false, false, 3);
        h = aVar;
        a aVar2 = new a("ALWAYS_PARENTHESIZED", 2, true, true);
        i = aVar2;
        j = new a[]{aVar, new a("UNLESS_EMPTY", 1, true, false, 2), aVar2};
    }

    public a(String str, int i2, boolean z, boolean z2) {
        this.f = z;
        this.g = z2;
    }

    public a(String str, int i2, boolean z, boolean z2, int i3) {
        z = (i3 & 1) != 0 ? false : z;
        z2 = (i3 & 2) != 0 ? false : z2;
        this.f = z;
        this.g = z2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) j.clone();
    }
}
