package n0.a.a.a.u0.i;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class o extends Enum<o> {
    public static final o f;
    public static final o g;
    public static final /* synthetic */ o[] h;

    static {
        o oVar = new o("RENDER_OVERRIDE", 0);
        f = oVar;
        o oVar2 = new o("RENDER_OPEN", 1);
        g = oVar2;
        h = new o[]{oVar, oVar2, new o("RENDER_OPEN_OVERRIDE", 2)};
    }

    public o(String str, int i) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) h.clone();
    }
}
