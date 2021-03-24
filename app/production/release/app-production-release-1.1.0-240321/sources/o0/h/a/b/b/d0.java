package o0.h.a.b.b;

import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

@CheckReturnValue
public class d0 {
    public static final d0 d = new d0(true, null, null);
    public final boolean a;
    public final String b;
    public final Throwable c;

    public d0(boolean z, @Nullable String str, @Nullable Throwable th) {
        this.a = z;
        this.b = str;
        this.c = th;
    }

    public static d0 b(String str) {
        return new d0(false, str, null);
    }

    @Nullable
    public String a() {
        return this.b;
    }
}
