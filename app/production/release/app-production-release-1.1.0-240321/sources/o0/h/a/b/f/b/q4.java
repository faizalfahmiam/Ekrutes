package o0.h.a.b.f.b;

import android.content.SharedPreferences;
import java.util.Objects;
import o0.g.a.a.c;

public final class q4 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final /* synthetic */ j4 e;

    public q4(j4 j4Var, String str, long j, m4 m4Var) {
        this.e = j4Var;
        c.e(str);
        c.a(j > 0);
        this.a = str.concat(":start");
        this.b = str.concat(":count");
        this.c = str.concat(":value");
        this.d = j;
    }

    public final void a() {
        this.e.b();
        Objects.requireNonNull((o0.h.a.b.b.p.c) this.e.a.n);
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = this.e.w().edit();
        edit.remove(this.b);
        edit.remove(this.c);
        edit.putLong(this.a, currentTimeMillis);
        edit.apply();
    }
}
