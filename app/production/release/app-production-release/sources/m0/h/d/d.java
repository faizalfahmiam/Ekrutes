package m0.h.d;

public final class d extends m {
    public static final d h;

    static {
        d dVar = new d();
        h = dVar;
        dVar.setStackTrace(m.g);
    }

    public static d a() {
        return m.f ? new d() : h;
    }
}
