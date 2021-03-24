package m0.h.a.b.f.b;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import m0.g.a.a.c;
import m0.h.a.b.b.q.b;
import m0.h.a.b.e.e.b8;
import m0.h.a.b.e.e.na;
import m0.h.a.b.e.e.oa;

public final class ha extends v5 {
    public Boolean b;
    public b c = c.a;
    public Boolean d;

    public ha(a5 a5Var) {
        super(a5Var);
    }

    public static long B() {
        return p.D.a(null).longValue();
    }

    public final Boolean A() {
        Objects.requireNonNull(this.a);
        if (!((na) oa.g.a()).a() || !o(p.C0)) {
            return Boolean.TRUE;
        }
        Boolean u = u("google_analytics_automatic_screen_reporting_enabled");
        return Boolean.valueOf(u == null || u.booleanValue());
    }

    public final boolean C() {
        if (this.b == null) {
            Boolean u = u("app_measurement_lite");
            this.b = u;
            if (u == null) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() || !this.a.e;
    }

    public final Bundle D() {
        try {
            if (this.a.a.getPackageManager() == null) {
                j().f.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a = b.a(this.a.a).a(this.a.a.getPackageName(), 128);
            if (a != null) {
                return a.metaData;
            }
            j().f.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            j().f.b("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    public final String g(String str, String str2) {
        Object e;
        String str3;
        y3 y3Var;
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e2) {
            e = e2;
            y3Var = j().f;
            str3 = "Could not find SystemProperties class";
            y3Var.b(str3, e);
            return str2;
        } catch (NoSuchMethodException e3) {
            e = e3;
            y3Var = j().f;
            str3 = "Could not find SystemProperties.get() method";
            y3Var.b(str3, e);
            return str2;
        } catch (IllegalAccessException e4) {
            e = e4;
            y3Var = j().f;
            str3 = "Could not access SystemProperties.get()";
            y3Var.b(str3, e);
            return str2;
        } catch (InvocationTargetException e5) {
            e = e5;
            y3Var = j().f;
            str3 = "SystemProperties.get() threw an exception";
            y3Var.b(str3, e);
            return str2;
        }
    }

    public final int m(String str) {
        return Math.max(Math.min(q(str, p.I), 100), 25);
    }

    public final long n(String str, p3<Long> p3Var) {
        if (str != null) {
            String g = this.c.g(str, p3Var.a);
            if (!TextUtils.isEmpty(g)) {
                try {
                    return p3Var.a(Long.valueOf(Long.parseLong(g))).longValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return p3Var.a(null).longValue();
    }

    public final boolean o(p3<Boolean> p3Var) {
        return s(null, p3Var);
    }

    public final int p(String str) {
        if (!b8.b() || !s(null, p.K0)) {
            return 500;
        }
        return Math.max(Math.min(q(str, p.H), (int) RecyclerView.MAX_SCROLL_DURATION), 500);
    }

    public final int q(String str, p3<Integer> p3Var) {
        if (str != null) {
            String g = this.c.g(str, p3Var.a);
            if (!TextUtils.isEmpty(g)) {
                try {
                    return p3Var.a(Integer.valueOf(Integer.parseInt(g))).intValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return p3Var.a(null).intValue();
    }

    public final int r(String str) {
        return q(str, p.o);
    }

    public final boolean s(String str, p3<Boolean> p3Var) {
        Boolean a;
        if (str != null) {
            String g = this.c.g(str, p3Var.a);
            if (!TextUtils.isEmpty(g)) {
                a = p3Var.a(Boolean.valueOf(Boolean.parseBoolean(g)));
                return a.booleanValue();
            }
        }
        a = p3Var.a(null);
        return a.booleanValue();
    }

    public final int t() {
        if (!b8.b() || !this.a.g.s(null, p.L0) || e().z0() < 201500) {
            return 25;
        }
        return 100;
    }

    public final Boolean u(String str) {
        c.e(str);
        Bundle D = D();
        if (D == null) {
            j().f.a("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!D.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(D.getBoolean(str));
        }
    }

    public final boolean v(String str, p3<Boolean> p3Var) {
        return s(str, p3Var);
    }

    public final long w() {
        ga gaVar = this.a.f;
        return 29000;
    }

    public final boolean x() {
        ga gaVar = this.a.f;
        Boolean u = u("firebase_analytics_collection_deactivated");
        return u != null && u.booleanValue();
    }

    public final boolean y(String str) {
        return "1".equals(this.c.g(str, "measurement.event_sampling_enabled"));
    }

    public final Boolean z() {
        Objects.requireNonNull(this.a);
        Boolean u = u("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(u == null || u.booleanValue());
    }
}
