package o0.h.a.b.f.b;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import o0.h.a.b.b.p.c;

public final class y9 {
    public final a5 a;

    public y9(a5 a5Var) {
        this.a = a5Var;
    }

    public final void a(String str, Bundle bundle) {
        String str2;
        this.a.h().b();
        if (!this.a.d()) {
            if (bundle == null || bundle.isEmpty()) {
                str2 = null;
            } else {
                if (str == null || str.isEmpty()) {
                    str = "auto";
                }
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String str3 : bundle.keySet()) {
                    builder.appendQueryParameter(str3, bundle.getString(str3));
                }
                str2 = builder.build().toString();
            }
            if (!TextUtils.isEmpty(str2)) {
                this.a.q().A.b(str2);
                n4 n4Var = this.a.q().B;
                Objects.requireNonNull((c) this.a.n);
                n4Var.b(System.currentTimeMillis());
            }
        }
    }

    public final boolean b() {
        if (!c()) {
            return false;
        }
        Objects.requireNonNull((c) this.a.n);
        if (System.currentTimeMillis() - this.a.q().B.a() > this.a.g.n(null, p.S0)) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        return this.a.q().B.a() > 0;
    }
}
