package o0.h.a.b.f.b;

import android.content.SharedPreferences;
import o0.g.a.a.c;

public final class l4 {
    public final String a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ j4 e;

    public l4(j4 j4Var, String str, boolean z) {
        this.e = j4Var;
        c.e(str);
        this.a = str;
        this.b = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor edit = this.e.w().edit();
        edit.putBoolean(this.a, z);
        edit.apply();
        this.d = z;
    }

    public final boolean b() {
        if (!this.c) {
            this.c = true;
            this.d = this.e.w().getBoolean(this.a, this.b);
        }
        return this.d;
    }
}
