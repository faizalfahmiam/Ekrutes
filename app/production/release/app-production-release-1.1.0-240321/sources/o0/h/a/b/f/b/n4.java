package o0.h.a.b.f.b;

import android.content.SharedPreferences;
import o0.g.a.a.c;

public final class n4 {
    public final String a;
    public final long b;
    public boolean c;
    public long d;
    public final /* synthetic */ j4 e;

    public n4(j4 j4Var, String str, long j) {
        this.e = j4Var;
        c.e(str);
        this.a = str;
        this.b = j;
    }

    public final long a() {
        if (!this.c) {
            this.c = true;
            this.d = this.e.w().getLong(this.a, this.b);
        }
        return this.d;
    }

    public final void b(long j) {
        SharedPreferences.Editor edit = this.e.w().edit();
        edit.putLong(this.a, j);
        edit.apply();
        this.d = j;
    }
}
