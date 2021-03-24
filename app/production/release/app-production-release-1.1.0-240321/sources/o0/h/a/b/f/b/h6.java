package o0.h.a.b.f.b;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.karumi.dexter.BuildConfig;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Objects;
import o0.g.a.a.c;

public final /* synthetic */ class h6 implements Runnable {
    public final f6 f;

    public h6(f6 f6Var) {
        this.f = f6Var;
    }

    public final void run() {
        String str;
        y3 y3Var;
        NetworkInfo networkInfo;
        URL url;
        f6 f6Var = this.f;
        f6Var.b();
        if (f6Var.l().x.b()) {
            f6Var.j().m.a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long a = f6Var.l().y.a();
        f6Var.l().y.b(a + 1);
        if (a >= 5) {
            f6Var.j().i.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            f6Var.l().x.a(true);
            return;
        }
        a5 a5Var = f6Var.a;
        a5Var.h().b();
        a5.p(a5Var.m());
        t3 z = a5Var.z();
        z.u();
        String str2 = z.c;
        Pair<String, Boolean> s = a5Var.q().s(str2);
        if (!a5Var.g.z().booleanValue() || ((Boolean) s.second).booleanValue() || TextUtils.isEmpty((CharSequence) s.first)) {
            y3Var = a5Var.j().m;
            str = "ADID unavailable to retrieve Deferred Deep Link. Skipping";
        } else {
            f7 m = a5Var.m();
            m.n();
            try {
                networkInfo = ((ConnectivityManager) m.a.a.getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (SecurityException unused) {
                networkInfo = null;
            }
            if (!(networkInfo != null && networkInfo.isConnected())) {
                y3Var = a5Var.j().i;
                str = "Network is not available for Deferred Deep Link request. Skipping";
            } else {
                s9 t = a5Var.t();
                a5Var.z().a.g.w();
                String str3 = (String) s.first;
                long a2 = a5Var.q().y.a() - 1;
                Objects.requireNonNull(t);
                try {
                    c.e(str3);
                    c.e(str2);
                    String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 29000L, Integer.valueOf(t.z0())), str3, str2, Long.valueOf(a2));
                    if (str2.equals(t.a.g.g("debug.deferred.deeplink", BuildConfig.FLAVOR))) {
                        format = format.concat("&ddl_test=1");
                    }
                    url = new URL(format);
                } catch (IllegalArgumentException | MalformedURLException e) {
                    t.j().f.b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
                    url = null;
                }
                f7 m2 = a5Var.m();
                e5 e5Var = new e5(a5Var);
                m2.b();
                m2.n();
                Objects.requireNonNull(url, "null reference");
                m2.h().w(new h7(m2, str2, url, e5Var));
                return;
            }
        }
        y3Var.a(str);
    }
}
