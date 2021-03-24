package o0.h.a.b.f.b;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import com.karumi.dexter.BuildConfig;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Objects;
import o0.h.a.b.a.a.a;
import o0.h.a.b.b.p.c;

public final class j4 extends y5 {
    public static final Pair<String, Long> D = new Pair<>(BuildConfig.FLAVOR, 0L);
    public final p4 A = new p4(this, "deferred_attribution_cache");
    public final n4 B = new n4(this, "deferred_attribution_cache_timestamp", 0);
    public final o4 C = new o4(this, "default_event_parameters");
    public SharedPreferences c;
    public q4 d;
    public final n4 e = new n4(this, "last_upload", 0);
    public final n4 f = new n4(this, "last_upload_attempt", 0);
    public final n4 g = new n4(this, "backoff", 0);
    public final n4 h = new n4(this, "last_delete_stale", 0);
    public final n4 i = new n4(this, "midnight_offset", 0);
    public final n4 j = new n4(this, "first_open_time", 0);
    public final n4 k = new n4(this, "app_install_time", 0);
    public final p4 l = new p4(this, "app_instance_id");
    public String m;
    public boolean n;
    public long o;
    public final n4 p = new n4(this, "time_before_start", 10000);
    public final n4 q = new n4(this, "session_timeout", 1800000);
    public final l4 r = new l4(this, "start_new_session", true);
    public final p4 s = new p4(this, "non_personalized_ads");
    public final l4 t = new l4(this, "allow_remote_dynamite", false);
    public final n4 u = new n4(this, "last_pause_time", 0);
    public boolean v;
    public l4 w = new l4(this, "app_backgrounded", false);
    public l4 x = new l4(this, "deep_link_retrieval_complete", false);
    public n4 y = new n4(this, "deep_link_retrieval_attempts", 0);
    public final p4 z = new p4(this, "firebase_feature_rollouts");

    public j4(a5 a5Var) {
        super(a5Var);
    }

    @Override // o0.h.a.b.f.b.y5
    public final void m() {
        SharedPreferences sharedPreferences = this.a.a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z2 = sharedPreferences.getBoolean("has_been_opened", false);
        this.v = z2;
        if (!z2) {
            SharedPreferences.Editor edit = this.c.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.d = new q4(this, "health_monitor", Math.max(0L, p.c.a(null).longValue()), null);
    }

    @Override // o0.h.a.b.f.b.y5
    public final boolean q() {
        return true;
    }

    public final Pair<String, Boolean> s(String str) {
        b();
        Objects.requireNonNull((c) this.a.n);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.m != null && elapsedRealtime < this.o) {
            return new Pair<>(this.m, Boolean.valueOf(this.n));
        }
        this.o = this.a.g.n(str, p.b) + elapsedRealtime;
        try {
            a.C0072a b = a.b(this.a.a);
            String str2 = b.a;
            this.m = str2;
            this.n = b.b;
            if (str2 == null) {
                this.m = BuildConfig.FLAVOR;
            }
        } catch (Exception e2) {
            j().m.b("Unable to get advertising id", e2);
            this.m = BuildConfig.FLAVOR;
        }
        return new Pair<>(this.m, Boolean.valueOf(this.n));
    }

    public final boolean t(long j2) {
        return j2 - this.q.a() > this.u.a();
    }

    public final String u(String str) {
        b();
        String str2 = (String) s(str).first;
        MessageDigest y02 = s9.y0();
        if (y02 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, y02.digest(str2.getBytes())));
    }

    public final void v(boolean z2) {
        b();
        j().n.b("App measurement setting deferred collection", Boolean.valueOf(z2));
        SharedPreferences.Editor edit = w().edit();
        edit.putBoolean("deferred_analytics_collection", z2);
        edit.apply();
    }

    public final SharedPreferences w() {
        b();
        n();
        return this.c;
    }

    public final Boolean x() {
        b();
        if (w().contains("measurement_enabled")) {
            return Boolean.valueOf(w().getBoolean("measurement_enabled", true));
        }
        return null;
    }
}
