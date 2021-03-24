package m0.h.a.b.f.b;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import m0.h.a.b.b.p.c;

@TargetApi(14)
public final class a7 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ f6 f;

    public a7(f6 f6Var, k6 k6Var) {
        this.f = f6Var;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Uri data;
        try {
            this.f.j().n.a("onActivityCreated");
            Intent intent = activity.getIntent();
            if (!(intent == null || (data = intent.getData()) == null || !data.isHierarchical())) {
                this.f.e();
                this.f.h().v(new e7(this, bundle == null, data, s9.S(intent) ? "gs" : "auto", data.getQueryParameter("referrer")));
            }
        } catch (Exception e) {
            this.f.j().f.b("Throwable caught in onActivityCreated", e);
        } catch (Throwable th) {
            this.f.r().z(activity, bundle);
            throw th;
        }
        this.f.r().z(activity, bundle);
    }

    public final void onActivityDestroyed(Activity activity) {
        j7 r = this.f.r();
        synchronized (r.l) {
            if (activity == r.g) {
                r.g = null;
            }
        }
        if (r.a.g.A().booleanValue()) {
            r.f.remove(activity);
        }
    }

    public final void onActivityPaused(Activity activity) {
        j7 r = this.f.r();
        if (r.a.g.o(p.D0)) {
            synchronized (r.l) {
                r.k = false;
                r.h = true;
            }
        }
        Objects.requireNonNull((c) r.a.n);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!r.a.g.o(p.C0) || r.a.g.A().booleanValue()) {
            k7 F = r.F(activity);
            r.d = r.c;
            r.c = null;
            r.h().v(new q7(r, F, elapsedRealtime));
        } else {
            r.c = null;
            r.h().v(new n7(r, elapsedRealtime));
        }
        w8 t = this.f.t();
        Objects.requireNonNull((c) t.a.n);
        t.h().v(new y8(t, SystemClock.elapsedRealtime()));
    }

    public final void onActivityResumed(Activity activity) {
        w8 t = this.f.t();
        Objects.requireNonNull((c) t.a.n);
        t.h().v(new v8(t, SystemClock.elapsedRealtime()));
        j7 r = this.f.r();
        if (r.a.g.o(p.D0)) {
            synchronized (r.l) {
                r.k = true;
                if (activity != r.g) {
                    synchronized (r.l) {
                        r.g = activity;
                        r.h = false;
                    }
                    if (r.a.g.o(p.C0) && r.a.g.A().booleanValue()) {
                        r.i = null;
                        r.h().v(new p7(r));
                    }
                }
            }
        }
        if (!r.a.g.o(p.C0) || r.a.g.A().booleanValue()) {
            r.A(activity, r.F(activity), false);
            a n = r.n();
            Objects.requireNonNull((c) n.a.n);
            n.h().v(new c3(n, SystemClock.elapsedRealtime()));
            return;
        }
        r.c = r.i;
        r.h().v(new o7(r));
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        k7 k7Var;
        j7 r = this.f.r();
        if (r.a.g.A().booleanValue() && bundle != null && (k7Var = r.f.get(activity)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", k7Var.c);
            bundle2.putString("name", k7Var.a);
            bundle2.putString("referrer_name", k7Var.b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }
}
