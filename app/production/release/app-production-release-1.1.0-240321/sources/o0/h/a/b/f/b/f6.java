package o0.h.a.b.f.b;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import o0.h.a.b.b.p.c;
import o0.h.a.b.b.p.d;
import o0.h.a.b.e.e.c9;
import o0.h.a.b.e.e.l9;
import o0.h.a.b.e.e.z8;
import u0.e.a;

public final class f6 extends c5 {
    public a7 c;
    public e6 d;
    public final Set<d6> e = new CopyOnWriteArraySet();
    public boolean f;
    public final AtomicReference<String> g = new AtomicReference<>();
    public final y9 h;
    public boolean i = true;

    public f6(a5 a5Var) {
        super(a5Var);
        this.h = new y9(a5Var);
    }

    public final void A(String str, String str2, long j, Object obj) {
        h().v(new l6(this, str, str2, obj, j));
    }

    public final void B(String str, String str2, Bundle bundle) {
        Objects.requireNonNull((c) this.a.n);
        C(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:111:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00f5, code lost:
        r2 = r1.j().n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00fd, code lost:
        if (r3 != null) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ff, code lost:
        r6 = "null";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0102, code lost:
        r6 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0103, code lost:
        if (r4 != null) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0105, code lost:
        r7 = "null";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0108, code lost:
        r7 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0109, code lost:
        r2.c("Logging screen view with name, class", r6, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x010e, code lost:
        if (r1.c != null) goto L_0x0113;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0110, code lost:
        r2 = r1.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0113, code lost:
        r2 = r1.c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0115, code lost:
        r5 = new o0.h.a.b.f.b.k7(r3, r4, r1.e().u0(), true);
        r1.c = r5;
        r1.d = r2;
        r1.i = r5;
        java.util.Objects.requireNonNull((o0.h.a.b.b.p.c) r1.a.n);
        r1.h().v(new o0.h.a.b.f.b.m7(r1, r0, r5, r2, android.os.SystemClock.elapsedRealtime()));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C(java.lang.String r15, java.lang.String r16, android.os.Bundle r17, boolean r18, boolean r19, long r20) {
        /*
        // Method dump skipped, instructions count: 497
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.f6.C(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    public final void D(String str, String str2, Object obj) {
        Objects.requireNonNull((c) this.a.n);
        F(str, str2, obj, true, System.currentTimeMillis());
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
        // Method dump skipped, instructions count: 210
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.f6.E(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final void F(String str, String str2, Object obj, boolean z, long j) {
        if (str == null) {
            str = "app";
        }
        int i2 = 6;
        int i3 = 0;
        if (z) {
            i2 = e().n0(str2);
        } else {
            s9 e2 = e();
            if (e2.X("user property", str2)) {
                if (!e2.c0("user property", a6.a, str2)) {
                    i2 = 15;
                } else if (e2.W("user property", 24, str2)) {
                    i2 = 0;
                }
            }
        }
        if (i2 != 0) {
            e();
            String D = s9.D(str2, 24, true);
            if (str2 != null) {
                i3 = str2.length();
            }
            this.a.t().e0(i2, "_ev", D, i3);
        } else if (obj != null) {
            int g0 = e().g0(str2, obj);
            if (g0 != 0) {
                e();
                String D2 = s9.D(str2, 24, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i3 = String.valueOf(obj).length();
                }
                this.a.t().e0(g0, "_ev", D2, i3);
                return;
            }
            Object o02 = e().o0(str2, obj);
            if (o02 != null) {
                A(str, str2, j, o02);
            }
        } else {
            A(str, str2, j, null);
        }
    }

    public final void G() {
        if (this.a.a.getApplicationContext() instanceof Application) {
            ((Application) this.a.a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
        }
    }

    public final void H() {
        b();
        Objects.requireNonNull(this.a);
        u();
        if (this.a.l()) {
            if (this.a.g.o(p.h0)) {
                ha haVar = this.a.g;
                ga gaVar = haVar.a.f;
                Boolean u = haVar.u("google_analytics_deferred_deep_link_enabled");
                if (u != null && u.booleanValue()) {
                    j().m.a("Deferred Deep Link feature enabled.");
                    h().v(new h6(this));
                }
            }
            s7 q = q();
            q.b();
            q.u();
            w9 x = q.x(true);
            q.s().y(3, new byte[0]);
            q.B(new w7(q, x));
            this.i = false;
            j4 l = l();
            l.b();
            String string = l.w().getString("previous_os_version", null);
            l.c().n();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = l.w().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                c().n();
                if (!string.equals(str)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", string);
                    B("auto", "_ou", bundle);
                }
            }
        }
    }

    public final String I() {
        j7 w = this.a.w();
        Objects.requireNonNull(w.a);
        k7 k7Var = w.c;
        if (k7Var != null) {
            return k7Var.a;
        }
        return null;
    }

    public final String J() {
        j7 w = this.a.w();
        Objects.requireNonNull(w.a);
        k7 k7Var = w.c;
        if (k7Var != null) {
            return k7Var.b;
        }
        return null;
    }

    public final String K() {
        a5 a5Var = this.a;
        String str = a5Var.b;
        if (str != null) {
            return str;
        }
        try {
            Context context = a5Var.a;
            Objects.requireNonNull(context, "null reference");
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("google_app_id", "string", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
            if (identifier == 0) {
                return null;
            }
            return resources.getString(identifier);
        } catch (IllegalStateException e2) {
            this.a.j().f.b("getGoogleAppId failed with exception", e2);
            return null;
        }
    }

    public final void L() {
        b();
        String a = l().s.a();
        if (a != null) {
            if ("unset".equals(a)) {
                Objects.requireNonNull((c) this.a.n);
                E("app", "_npa", null, System.currentTimeMillis());
            } else {
                Long valueOf = Long.valueOf("true".equals(a) ? 1 : 0);
                Objects.requireNonNull((c) this.a.n);
                E("app", "_npa", valueOf, System.currentTimeMillis());
            }
        }
        boolean z = true;
        if (!this.a.d() || !this.i) {
            j().m.a("Updating Scion state (FE)");
            s7 q = q();
            q.b();
            q.u();
            q.B(new e8(q, q.x(true)));
            return;
        }
        j().m.a("Recording app launch after enabling measurement for the first time (FE)");
        H();
        if (l9.b() && this.a.g.o(p.f23w0)) {
            t().d.a();
        }
        if (((c9) z8.g.a()).a() && this.a.g.o(p.B0)) {
            if (this.a.w.a.q().k.a() <= 0) {
                z = false;
            }
            if (!z) {
                s4 s4Var = this.a.w;
                Objects.requireNonNull(s4Var.a);
                s4Var.a(s4Var.a.a.getPackageName());
            }
        }
        if (this.a.g.o(p.R0)) {
            h().v(new y6(this));
        }
    }

    public final ArrayList<Bundle> M(String str, String str2, String str3) {
        if (h().x()) {
            j().f.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        } else if (ga.a()) {
            j().f.a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            this.a.h().s(atomicReference, 5000, "get conditional user properties", new t6(this, atomicReference, null, str2, str3));
            List list = (List) atomicReference.get();
            if (list != null) {
                return s9.h0(list);
            }
            j().f.b("Timed out waiting for get conditional user properties", null);
            return new ArrayList<>();
        }
    }

    public final Map<String, Object> N(String str, String str2, String str3, boolean z) {
        String str4;
        y3 y3Var;
        if (h().x()) {
            y3Var = j().f;
            str4 = "Cannot get user properties from analytics worker thread";
        } else if (ga.a()) {
            y3Var = j().f;
            str4 = "Cannot get user properties from main thread";
        } else {
            AtomicReference atomicReference = new AtomicReference();
            this.a.h().s(atomicReference, 5000, "get user properties", new s6(this, atomicReference, null, str2, str3, z));
            List<r9> list = (List) atomicReference.get();
            if (list == null) {
                j().f.b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
                return Collections.emptyMap();
            }
            a aVar = new a(list.size());
            for (r9 r9Var : list) {
                aVar.put(r9Var.g, r9Var.g());
            }
            return aVar;
        }
        y3Var.a(str4);
        return Collections.emptyMap();
    }

    public final void O(Bundle bundle, long j) {
        d.w(bundle, "app_id", String.class, null);
        d.w(bundle, "origin", String.class, null);
        d.w(bundle, "name", String.class, null);
        d.w(bundle, "value", Object.class, null);
        d.w(bundle, "trigger_event_name", String.class, null);
        d.w(bundle, "trigger_timeout", Long.class, 0L);
        d.w(bundle, "timed_out_event_name", String.class, null);
        d.w(bundle, "timed_out_event_params", Bundle.class, null);
        d.w(bundle, "triggered_event_name", String.class, null);
        d.w(bundle, "triggered_event_params", Bundle.class, null);
        d.w(bundle, "time_to_live", Long.class, 0L);
        d.w(bundle, "expired_event_name", String.class, null);
        d.w(bundle, "expired_event_params", Bundle.class, null);
        o0.g.a.a.c.e(bundle.getString("name"));
        o0.g.a.a.c.e(bundle.getString("origin"));
        Objects.requireNonNull(bundle.get("value"), "null reference");
        bundle.putLong("creation_timestamp", j);
        String string = bundle.getString("name");
        Object obj = bundle.get("value");
        if (e().n0(string) != 0) {
            j().f.b("Invalid conditional user property name", d().y(string));
        } else if (e().g0(string, obj) != 0) {
            j().f.c("Invalid conditional user property value", d().y(string), obj);
        } else {
            Object o02 = e().o0(string, obj);
            if (o02 == null) {
                j().f.c("Unable to normalize conditional user property value", d().y(string), obj);
                return;
            }
            d.F(bundle, o02);
            long j2 = bundle.getLong("trigger_timeout");
            if (TextUtils.isEmpty(bundle.getString("trigger_event_name")) || (j2 <= 15552000000L && j2 >= 1)) {
                long j3 = bundle.getLong("time_to_live");
                if (j3 > 15552000000L || j3 < 1) {
                    j().f.c("Invalid conditional user property time to live", d().y(string), Long.valueOf(j3));
                } else {
                    h().v(new o6(this, bundle));
                }
            } else {
                j().f.c("Invalid conditional user property timeout", d().y(string), Long.valueOf(j2));
            }
        }
    }

    public final void P(String str, String str2, String str3, Bundle bundle) {
        Objects.requireNonNull((c) this.a.n);
        long currentTimeMillis = System.currentTimeMillis();
        o0.g.a.a.c.e(str2);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str3 != null) {
            bundle2.putString("expired_event_name", str3);
            bundle2.putBundle("expired_event_params", bundle);
        }
        h().v(new r6(this, bundle2));
    }

    @Override // o0.h.a.b.f.b.c5
    public final boolean w() {
        return false;
    }

    public final void x(Bundle bundle, long j) {
        Objects.requireNonNull(bundle, "null reference");
        Objects.requireNonNull(this.a);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            j().i.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        O(bundle2, j);
    }

    public final void y(String str, String str2, long j, Bundle bundle) {
        Objects.requireNonNull(this.a);
        b();
        z(str, str2, j, bundle, true, this.d == null || s9.s0(str2), false, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:152:0x03eb  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x045d  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x0507  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0517  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(java.lang.String r28, java.lang.String r29, long r30, android.os.Bundle r32, boolean r33, boolean r34, boolean r35, java.lang.String r36) {
        /*
        // Method dump skipped, instructions count: 1523
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.f6.z(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }
}
