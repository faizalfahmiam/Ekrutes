package m0.h.a.b.f.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;
import java.util.Objects;
import m0.h.a.b.b.o.a;
import m0.h.a.b.b.q.b;

public final class s4 {
    public final a5 a;

    public s4(a5 a5Var) {
        this.a = a5Var;
    }

    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            this.a.j().j.a("Install Referrer Reporter was called with invalid app package name");
            return;
        }
        this.a.h().b();
        if (!b()) {
            this.a.j().l.a("Install Referrer Reporter is not available");
            return;
        }
        r4 r4Var = new r4(this, str);
        this.a.h().b();
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        PackageManager packageManager = this.a.a.getPackageManager();
        if (packageManager == null) {
            this.a.j().j.a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
            return;
        }
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            this.a.j().l.a("Play Service for fetching Install Referrer is unavailable on device");
            return;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        if (serviceInfo != null) {
            String str2 = serviceInfo.packageName;
            if (serviceInfo.name == null || !"com.android.vending".equals(str2) || !b()) {
                this.a.j().i.a("Play Store version 8.3.73 or higher required for Install Referrer");
                return;
            }
            Intent intent2 = new Intent(intent);
            try {
                a b = a.b();
                Context context = this.a.a;
                Objects.requireNonNull(b);
                context.getClass().getName();
                this.a.j().n.b("Install Referrer Service is", b.c(context, intent2, r4Var, 1) ? "available" : "not available");
            } catch (Exception e) {
                this.a.j().f.b("Exception occurred while binding to Install Referrer Service", e.getMessage());
            }
        }
    }

    public final boolean b() {
        try {
            m0.h.a.b.b.q.a a2 = b.a(this.a.a);
            if (a2 == null) {
                this.a.j().n.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                return false;
            } else if (a2.a.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            this.a.j().n.b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
