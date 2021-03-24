package o0.h.a.b.f.b;

import android.content.SharedPreferences;
import o0.g.a.a.c;

public final class p4 {
    public final String a;
    public boolean b;
    public String c;
    public final /* synthetic */ j4 d;

    public p4(j4 j4Var, String str) {
        this.d = j4Var;
        c.e(str);
        this.a = str;
    }

    public final String a() {
        if (!this.b) {
            this.b = true;
            this.c = this.d.w().getString(this.a, null);
        }
        return this.c;
    }

    public final void b(String str) {
        if (this.d.a.g.o(p.f24x0) || !s9.q0(str, this.c)) {
            SharedPreferences.Editor edit = this.d.w().edit();
            edit.putString(this.a, str);
            edit.apply();
            this.c = str;
        }
    }
}
