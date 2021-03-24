package m0.h.a.b.f.b;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

public final class y6 implements Runnable {
    public final /* synthetic */ f6 f;

    public y6(f6 f6Var) {
        this.f = f6Var;
    }

    public final void run() {
        y9 y9Var = this.f.h;
        y9Var.a.h().b();
        if (y9Var.c()) {
            if (y9Var.b()) {
                y9Var.a.q().A.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1);
                y9Var.a.s().B("auto", "_cmpx", bundle);
            } else {
                String a = y9Var.a.q().A.a();
                if (TextUtils.isEmpty(a)) {
                    y9Var.a.j().g.a("Cache still valid but referrer not found");
                } else {
                    long a2 = ((y9Var.a.q().B.a() / 3600000) - 1) * 3600000;
                    Uri parse = Uri.parse(a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(parse.getPath(), bundle2);
                    for (String str : parse.getQueryParameterNames()) {
                        bundle2.putString(str, parse.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", a2);
                    y9Var.a.s().B((String) pair.first, "_cmp", (Bundle) pair.second);
                }
                y9Var.a.q().A.b(null);
            }
            y9Var.a.q().B.b(0);
        }
    }
}
