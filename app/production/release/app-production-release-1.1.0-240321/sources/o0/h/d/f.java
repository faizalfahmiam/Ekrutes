package o0.h.d;

public final class f extends m {
    public static final f h;

    static {
        f fVar = new f();
        h = fVar;
        fVar.setStackTrace(m.g);
    }

    public f() {
    }

    public f(Throwable th) {
        super(th);
    }

    public static f a() {
        return m.f ? new f() : h;
    }
}
