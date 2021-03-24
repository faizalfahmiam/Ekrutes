package o0.h.b.o.o;

import com.karumi.dexter.BuildConfig;
import o0.h.b.o.o.c;

public abstract class d {
    public static final /* synthetic */ int a = 0;

    public static abstract class a {
        public abstract d a();

        public abstract a b(c.a aVar);
    }

    static {
        Long l = 0L;
        String str = l == null ? " expiresInSecs" : BuildConfig.FLAVOR;
        if (l == null) {
            str = o0.b.a.a.a.h(str, " tokenCreationEpochInSecs");
        }
        if (str.isEmpty()) {
            l.longValue();
            l.longValue();
            return;
        }
        throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str));
    }

    public abstract String a();

    public abstract long b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract c.a f();

    public abstract long g();

    public boolean h() {
        return f() == c.a.REGISTER_ERROR;
    }

    public boolean i() {
        return f() == c.a.NOT_GENERATED || f() == c.a.ATTEMPT_MIGRATION;
    }

    public abstract a j();
}
